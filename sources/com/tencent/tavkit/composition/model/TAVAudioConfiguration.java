package com.tencent.tavkit.composition.model;

import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tavkit.composition.audio.TAVAudioProcessorNode;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class TAVAudioConfiguration {
    private VolumeEdge endVolumeEdge;
    private final List<TAVAudioProcessorNode> nodes;
    private VolumeEdge startVolumeEdge;
    private float volume;
    private List<VolumeEdge> volumeEdges;

    public static class VolumeEdge {
        private float endVolume;
        private float startVolume;
        private CMTimeRange timeRange;

        public VolumeEdge() {
        }

        public CMTime getDuration() {
            CMTimeRange cMTimeRange = this.timeRange;
            return cMTimeRange != null ? cMTimeRange.getDuration() : CMTime.CMTimeZero;
        }

        public float getEndVolume() {
            return this.endVolume;
        }

        public float getStartVolume() {
            return this.startVolume;
        }

        public CMTimeRange getTimeRange() {
            return this.timeRange;
        }

        public float getVolume(CMTime cMTime) {
            long timeUs = cMTime.getTimeUs();
            float f16 = this.startVolume;
            return f16 + ((this.endVolume - f16) * ((timeUs * 1.0f) / getDuration().getTimeUs()));
        }

        public void setDuration(CMTime cMTime) {
            this.timeRange = new CMTimeRange(CMTime.CMTimeZero, cMTime);
        }

        public void setEndVolume(float f16) {
            this.endVolume = f16;
        }

        public void setStartVolume(float f16) {
            this.startVolume = f16;
        }

        public void setTimeRange(CMTimeRange cMTimeRange) {
            this.timeRange = cMTimeRange;
        }

        public VolumeEdge(CMTime cMTime, float f16, float f17) {
            this.timeRange = new CMTimeRange(CMTime.CMTimeZero, cMTime);
            this.startVolume = f16;
            this.endVolume = f17;
        }

        public VolumeEdge(CMTimeRange cMTimeRange, float f16, float f17) {
            this.timeRange = cMTimeRange;
            this.startVolume = f16;
            this.endVolume = f17;
        }
    }

    public TAVAudioConfiguration() {
        this(1.0f);
    }

    public void addAudioProcessorNode(TAVAudioProcessorNode tAVAudioProcessorNode) {
        this.nodes.add(tAVAudioProcessorNode);
    }

    public void addVolumeEdge(VolumeEdge volumeEdge) {
        if (volumeEdge == null) {
            return;
        }
        if (this.volumeEdges == null) {
            this.volumeEdges = new ArrayList();
        }
        this.volumeEdges.add(0, volumeEdge);
    }

    public VolumeEdge getEndVolumeEdge() {
        return this.endVolumeEdge;
    }

    public List<TAVAudioProcessorNode> getNodes() {
        return this.nodes;
    }

    public VolumeEdge getStartVolumeEdge() {
        return this.startVolumeEdge;
    }

    public float getVolume() {
        return this.volume;
    }

    public void setAudioProcessorNodes(List<TAVAudioProcessorNode> list) {
        this.nodes.clear();
        if (list != null) {
            this.nodes.addAll(list);
        }
    }

    public void setEndVolumeEdge(VolumeEdge volumeEdge) {
        this.endVolumeEdge = volumeEdge;
    }

    public void setStartVolumeEdge(VolumeEdge volumeEdge) {
        this.startVolumeEdge = volumeEdge;
    }

    public void setVolume(float f16) {
        this.volume = f16;
    }

    public String toString() {
        return "TAVAudioConfiguration{volume=" + this.volume + ", startVolumeEdge=" + this.startVolumeEdge + ", endVolumeEdge=" + this.endVolumeEdge + ", nodes=" + this.nodes + '}';
    }

    public TAVAudioConfiguration(float f16) {
        this(f16, null, null);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TAVAudioConfiguration m299clone() {
        return new TAVAudioConfiguration(this.volume, this.nodes);
    }

    public float getVolume(CMTime cMTime) {
        VolumeEdge volumeEdge = this.startVolumeEdge;
        if (volumeEdge != null && volumeEdge.getTimeRange() != null && this.startVolumeEdge.getTimeRange().containsTime(cMTime)) {
            VolumeEdge volumeEdge2 = this.startVolumeEdge;
            return volumeEdge2.getVolume(cMTime.sub(volumeEdge2.getTimeRange().getStart()));
        }
        VolumeEdge volumeEdge3 = this.endVolumeEdge;
        if (volumeEdge3 != null && volumeEdge3.getTimeRange() != null && this.endVolumeEdge.getTimeRange().containsTime(cMTime)) {
            VolumeEdge volumeEdge4 = this.endVolumeEdge;
            return volumeEdge4.getVolume(cMTime.sub(volumeEdge4.getTimeRange().getStart()));
        }
        List<VolumeEdge> list = this.volumeEdges;
        if (list != null && !list.isEmpty()) {
            for (VolumeEdge volumeEdge5 : this.volumeEdges) {
                if (volumeEdge5 != null && volumeEdge5.getTimeRange() != null && volumeEdge5.getTimeRange().containsTime(cMTime)) {
                    return volumeEdge5.getVolume(cMTime.sub(volumeEdge5.getTimeRange().getStart()));
                }
            }
        }
        return this.volume;
    }

    public TAVAudioConfiguration(List<VolumeEdge> list) {
        this(1.0f, null, list);
    }

    public TAVAudioConfiguration(float f16, List<TAVAudioProcessorNode> list) {
        this(f16, list, null);
    }

    public TAVAudioConfiguration(float f16, List<TAVAudioProcessorNode> list, List<VolumeEdge> list2) {
        this.volume = f16;
        ArrayList arrayList = new ArrayList();
        this.nodes = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
        ArrayList arrayList2 = new ArrayList();
        this.volumeEdges = arrayList2;
        if (list2 != null) {
            arrayList2.addAll(list2);
        }
    }
}

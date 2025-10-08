package com.tencent.tav.core;

import com.tencent.tav.asset.AssetTrack;
import com.tencent.tav.codec.IDecoderFactory;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMSampleState;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.AudioInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes13.dex */
public class AssetReaderAudioMixOutput extends AssetReaderOutput {
    public static final String TAG = "AssetReaderAudioMixOutput";
    private AudioCompositionDecoderTrack audioCompositionDecoderTrack;
    private Map<String, Object> audioSettings;
    private ArrayList<AssetTrack> audioTracks;
    private boolean decoderStarted = false;

    public AssetReaderAudioMixOutput(ArrayList<AssetTrack> arrayList, Map<String, Object> map, IDecoderFactory iDecoderFactory) {
        this.audioTracks = arrayList;
        this.audioSettings = map;
        this.audioCompositionDecoderTrack = new AudioCompositionDecoderTrack(arrayList, 2, iDecoderFactory);
    }

    public Map<String, Object> getAudioSettings() {
        return this.audioSettings;
    }

    public ArrayList<AssetTrack> getAudioTracks() {
        return this.audioTracks;
    }

    @Override // com.tencent.tav.core.AssetReaderOutput
    public void markConfigurationAsFinal() {
    }

    @Override // com.tencent.tav.core.AssetReaderOutput
    public CMSampleBuffer nextSampleBuffer(boolean z16) {
        CMSampleBuffer sample = this.audioCompositionDecoderTrack.readSample();
        return sample.getTime().smallThan(this.timeRange.getStart()) ? sample : sample.getTime().smallThan(this.timeRange.getEnd()) ? new CMSampleBuffer(sample.getTime().sub(this.timeRange.getStart()), sample.getSampleByteBuffer(), sample.isNewFrame()) : new CMSampleBuffer(CMSampleState.fromError(-1L));
    }

    @Override // com.tencent.tav.core.AssetReaderOutput
    public void release() {
        AudioCompositionDecoderTrack audioCompositionDecoderTrack = this.audioCompositionDecoderTrack;
        if (audioCompositionDecoderTrack != null) {
            audioCompositionDecoderTrack.release();
        }
    }

    @Override // com.tencent.tav.core.AssetReaderOutput
    public void resetForReadingTimeRanges(List<CMTimeRange> list) {
    }

    public void setAudioInfo(AudioInfo audioInfo) {
        this.audioCompositionDecoderTrack.setAudioInfo(audioInfo);
    }

    public void setAudioMix(AudioMix audioMix) {
        AudioCompositionDecoderTrack audioCompositionDecoderTrack = this.audioCompositionDecoderTrack;
        if (audioCompositionDecoderTrack != null) {
            audioCompositionDecoderTrack.setAudioMix(audioMix);
        }
    }

    @Override // com.tencent.tav.core.AssetReaderOutput
    public void start(IContextCreate iContextCreate, CMTimeRange cMTimeRange) {
        super.start(iContextCreate, cMTimeRange);
        AudioCompositionDecoderTrack audioCompositionDecoderTrack = this.audioCompositionDecoderTrack;
        if (audioCompositionDecoderTrack == null || this.decoderStarted) {
            return;
        }
        audioCompositionDecoderTrack.start(null);
        this.audioCompositionDecoderTrack.seekTo(cMTimeRange.getStart(), false, true);
        this.decoderStarted = true;
    }
}

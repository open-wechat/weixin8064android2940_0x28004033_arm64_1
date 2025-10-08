package com.tencent.tav.core;

import com.tencent.tav.asset.Asset;
import com.tencent.tav.core.AssetReaderOutput;
import com.tencent.tav.coremedia.CMTimeRange;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class AssetParallelReader implements AssetReaderOutput.StatusListener {
    private Asset asset;
    private CMTimeRange audioTimeRange;
    private IContextCreate contextCreate;
    private CMTimeRange videoTimeRange;
    private AVAssetReaderStatus status = AVAssetReaderStatus.AssetReaderStatusUnknown;
    private String errMsg = "";
    private ArrayList<CMTimeRange> videoSegmentTimeRange = new ArrayList<>();
    private List<AssetReaderOutput> outputs = new ArrayList();
    private HashMap<AssetReaderOutput, AVAssetReaderStatus> outputStatusHashMap = new HashMap<>();

    public AssetParallelReader(Asset asset) {
        this.asset = asset;
    }

    private void updateAssetStatus() {
        Iterator<AssetReaderOutput> it = this.outputs.iterator();
        boolean z16 = true;
        while (true) {
            boolean z17 = false;
            if (!it.hasNext()) {
                break;
            }
            if (this.outputStatusHashMap.get(it.next()) == AVAssetReaderStatus.AssetReaderStatusCompleted) {
                z17 = true;
            }
            z16 &= z17;
        }
        if (z16) {
            this.status = AVAssetReaderStatus.AssetReaderStatusCompleted;
            return;
        }
        boolean z18 = true;
        for (AssetReaderOutput assetReaderOutput : this.outputs) {
            z18 &= this.outputStatusHashMap.get(assetReaderOutput) == AVAssetReaderStatus.AssetReaderStatusReading || this.outputStatusHashMap.get(assetReaderOutput) == AVAssetReaderStatus.AssetReaderStatusCompleted;
        }
        if (z18) {
            this.status = AVAssetReaderStatus.AssetReaderStatusReading;
            return;
        }
        Iterator<AssetReaderOutput> it5 = this.outputs.iterator();
        while (it5.hasNext()) {
            AVAssetReaderStatus aVAssetReaderStatus = this.outputStatusHashMap.get(it5.next());
            AVAssetReaderStatus aVAssetReaderStatus2 = AVAssetReaderStatus.AssetReaderStatusFailed;
            if (aVAssetReaderStatus == aVAssetReaderStatus2) {
                this.status = aVAssetReaderStatus2;
                return;
            }
        }
        Iterator<AssetReaderOutput> it6 = this.outputs.iterator();
        while (it6.hasNext()) {
            AVAssetReaderStatus aVAssetReaderStatus3 = this.outputStatusHashMap.get(it6.next());
            AVAssetReaderStatus aVAssetReaderStatus4 = AVAssetReaderStatus.AssetReaderStatusCancelled;
            if (aVAssetReaderStatus3 == aVAssetReaderStatus4) {
                this.status = aVAssetReaderStatus4;
                return;
            }
        }
    }

    public void addOutput(AssetReaderOutput assetReaderOutput) {
        if (canAddOutput(assetReaderOutput)) {
            this.outputs.add(assetReaderOutput);
        }
    }

    public boolean canAddOutput(AssetReaderOutput assetReaderOutput) {
        return (assetReaderOutput == null || this.outputs.contains(assetReaderOutput)) ? false : true;
    }

    public void cancelReading() {
        for (AssetReaderOutput assetReaderOutput : this.outputs) {
            this.outputStatusHashMap.put(assetReaderOutput, AVAssetReaderStatus.AssetReaderStatusCancelled);
            assetReaderOutput.release();
        }
        updateAssetStatus();
    }

    public Asset getAsset() {
        return this.asset;
    }

    public CMTimeRange getAudioTimeRange() {
        return this.audioTimeRange;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public List<AssetReaderOutput> getOutputs() {
        return this.outputs;
    }

    public AVAssetReaderStatus getStatus() {
        return this.status;
    }

    public CMTimeRange getVideoTimeRange() {
        return this.videoTimeRange;
    }

    public void release() {
        Iterator<AssetReaderOutput> it = this.outputs.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
    }

    public void setAudioTimeRange(CMTimeRange cMTimeRange) {
        this.audioTimeRange = cMTimeRange;
    }

    public void setVideoTimeRange(CMTimeRange cMTimeRange) {
        this.videoTimeRange = cMTimeRange;
    }

    public boolean startReading(IContextCreate iContextCreate) {
        this.contextCreate = iContextCreate;
        for (AssetReaderOutput assetReaderOutput : this.outputs) {
            this.outputStatusHashMap.put(assetReaderOutput, AVAssetReaderStatus.AssetReaderStatusReading);
            if (assetReaderOutput.mediaType == 1) {
                CMTimeRange cMTimeRange = this.videoSegmentTimeRange.get(0);
                this.videoSegmentTimeRange.remove(0);
                assetReaderOutput.start(iContextCreate, cMTimeRange);
            } else {
                assetReaderOutput.start(null, getAudioTimeRange());
            }
            assetReaderOutput.addStatusListener(this);
        }
        updateAssetStatus();
        return this.outputs.size() > 0;
    }

    @Override // com.tencent.tav.core.AssetReaderOutput.StatusListener
    public void statusChanged(AssetReaderOutput assetReaderOutput, AVAssetReaderStatus aVAssetReaderStatus) {
        this.outputStatusHashMap.put(assetReaderOutput, aVAssetReaderStatus);
        updateAssetStatus();
    }
}

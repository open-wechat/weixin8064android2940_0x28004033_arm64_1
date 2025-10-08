package com.tencent.thumbplayer.datatransport.resourceloader;

import android.os.Looper;
import com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingRequest;
import com.tencent.thumbplayer.api.resourceloader.TPAssetResourceLoadingContentInformationRequest;

/* loaded from: classes14.dex */
public class TPAssetResourceLoadingRequest implements ITPAssetResourceLoadingRequest {
    private TPAssetResourceLoadingContentInformationRequest mContentInformation;
    private boolean mIsCancelled = false;
    private boolean mIsFinished = false;
    private TPAssetResourceLoadingDataRequest mLoadingDataRequest;
    private int mRequestNum;

    public TPAssetResourceLoadingRequest(long j16, long j17, int i16, boolean z16) {
        this.mRequestNum = i16;
        TPAssetResourceLoadingDataRequest tPAssetResourceLoadingDataRequest = new TPAssetResourceLoadingDataRequest(j16, j17, z16);
        this.mLoadingDataRequest = tPAssetResourceLoadingDataRequest;
        tPAssetResourceLoadingDataRequest.setRequestNum(i16);
    }

    public synchronized void cancelRequest() {
        this.mIsCancelled = true;
        this.mLoadingDataRequest.release();
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingRequest
    public synchronized void finishLoading() {
        this.mIsFinished = true;
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingRequest
    public TPAssetResourceLoadingContentInformationRequest getContentInformation() {
        return this.mContentInformation;
    }

    public int getDataReadyLength(long j16) {
        return this.mLoadingDataRequest.getDataReadyLength(j16);
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingRequest
    public synchronized boolean isCancelled() {
        return this.mIsCancelled;
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingRequest
    public synchronized boolean isFinished() {
        return this.mIsFinished;
    }

    public void setContentInformation(TPAssetResourceLoadingContentInformationRequest tPAssetResourceLoadingContentInformationRequest) {
        this.mContentInformation = tPAssetResourceLoadingContentInformationRequest;
    }

    public void setDataWritePath(String str) {
        this.mLoadingDataRequest.setDataWritePath(str);
    }

    public void setDataWriteThreadLooper(Looper looper) {
        this.mLoadingDataRequest.setDataWriteThreadLooper(looper);
    }

    @Override // com.tencent.thumbplayer.api.resourceloader.ITPAssetResourceLoadingRequest
    public TPAssetResourceLoadingDataRequest getLoadingDataRequest() {
        return this.mLoadingDataRequest;
    }
}

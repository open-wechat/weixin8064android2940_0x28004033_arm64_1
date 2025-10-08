package com.tencent.wechat.aff.status;

import com.tencent.wechat.zidl2.ClientInvoker;
import com.tencent.wechat.zidl2.InvokerCodecDecoder;
import com.tencent.wechat.zidl2.InvokerCodecEncoder;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.d80;
import gf5.fa0;
import gf5.l80;
import gf5.ma0;
import gf5.na0;
import gf5.p80;
import gf5.w80;
import gf5.x80;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class StatusCgiManager extends ClientInvoker {
    private static StatusCgiManager instance = new StatusCgiManager();
    private ConcurrentHashMap<Integer, getSelfHistoryDataCallback> getSelfHistoryDataCallbackMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<Integer, GetCustomIconRecommendDataCallback> getCustomIconRecommendDataCallbackMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<Integer, RequestIconConfigListCallback> requestIconConfigListCallbackMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<Integer, CommitPublishStatusTaskCallback> commitPublishStatusTaskCallbackMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<Integer, DeleteSelfStatusCallback> deleteSelfStatusCallbackMap = new ConcurrentHashMap<>();

    public interface CommitPublishStatusTaskCallback {
        void complete(l80 l80Var);
    }

    public interface DeleteSelfStatusCallback {
        void complete(d80 d80Var);
    }

    /* loaded from: classes3.dex */
    public interface GetCustomIconRecommendDataCallback {
        void complete(d80 d80Var, na0 na0Var);
    }

    public interface RequestIconConfigListCallback {
        void complete(d80 d80Var, x80 x80Var);
    }

    public interface getSelfHistoryDataCallback {
        void complete(StatusCgiError statusCgiError, StatusGetSelfHistoryResp statusGetSelfHistoryResp);
    }

    public StatusCgiManager() {
        createClientInvoker("status.StatusCgiManager@Get", null);
        this.methodInvokeDispatcher.put("OngetSelfHistoryDataComplete", new ClientInvoker.InvokerInterface() { // from class: hf5.a$$a
            @Override // com.tencent.wechat.zidl2.ClientInvoker.InvokerInterface
            public final void invoke(InvokerCodecDecoder invokerCodecDecoder) {
                this.f261286a.__OngetSelfHistoryDataComplete(invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("OnGetCustomIconRecommendDataComplete", new ClientInvoker.InvokerInterface() { // from class: hf5.a$$b
            @Override // com.tencent.wechat.zidl2.ClientInvoker.InvokerInterface
            public final void invoke(InvokerCodecDecoder invokerCodecDecoder) {
                this.f261287a.__OnGetCustomIconRecommendDataComplete(invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("OnRequestIconConfigListComplete", new ClientInvoker.InvokerInterface() { // from class: hf5.a$$c
            @Override // com.tencent.wechat.zidl2.ClientInvoker.InvokerInterface
            public final void invoke(InvokerCodecDecoder invokerCodecDecoder) {
                this.f261288a.__OnRequestIconConfigListComplete(invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("OnCommitPublishStatusTaskComplete", new ClientInvoker.InvokerInterface() { // from class: hf5.a$$d
            @Override // com.tencent.wechat.zidl2.ClientInvoker.InvokerInterface
            public final void invoke(InvokerCodecDecoder invokerCodecDecoder) {
                this.f261289a.__OnCommitPublishStatusTaskComplete(invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("OnDeleteSelfStatusComplete", new ClientInvoker.InvokerInterface() { // from class: hf5.a$$e
            @Override // com.tencent.wechat.zidl2.ClientInvoker.InvokerInterface
            public final void invoke(InvokerCodecDecoder invokerCodecDecoder) {
                this.f261290a.__OnDeleteSelfStatusComplete(invokerCodecDecoder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __OnCommitPublishStatusTaskComplete(InvokerCodecDecoder invokerCodecDecoder) {
        int uInt32 = invokerCodecDecoder.readUInt32();
        CommitPublishStatusTaskCallback commitPublishStatusTaskCallback = this.commitPublishStatusTaskCallbackMap.get(Integer.valueOf(uInt32));
        if (commitPublishStatusTaskCallback != null) {
            commitPublishStatusTaskCallback.complete((l80) ZidlUtil.mmpbUnSerialize(l80.f241923h, invokerCodecDecoder.readBytes()));
            this.commitPublishStatusTaskCallbackMap.remove(Integer.valueOf(uInt32));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __OnDeleteSelfStatusComplete(InvokerCodecDecoder invokerCodecDecoder) {
        int uInt32 = invokerCodecDecoder.readUInt32();
        DeleteSelfStatusCallback deleteSelfStatusCallback = this.deleteSelfStatusCallbackMap.get(Integer.valueOf(uInt32));
        if (deleteSelfStatusCallback != null) {
            deleteSelfStatusCallback.complete((d80) ZidlUtil.mmpbUnSerialize(d80.f239248h, invokerCodecDecoder.readBytes()));
            this.deleteSelfStatusCallbackMap.remove(Integer.valueOf(uInt32));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __OnGetCustomIconRecommendDataComplete(InvokerCodecDecoder invokerCodecDecoder) {
        int uInt32 = invokerCodecDecoder.readUInt32();
        GetCustomIconRecommendDataCallback getCustomIconRecommendDataCallback = this.getCustomIconRecommendDataCallbackMap.get(Integer.valueOf(uInt32));
        if (getCustomIconRecommendDataCallback != null) {
            getCustomIconRecommendDataCallback.complete((d80) ZidlUtil.mmpbUnSerialize(d80.f239248h, invokerCodecDecoder.readBytes()), (na0) ZidlUtil.mmpbUnSerialize(na0.f242712g, invokerCodecDecoder.readBytes()));
            this.getCustomIconRecommendDataCallbackMap.remove(Integer.valueOf(uInt32));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __OnRequestIconConfigListComplete(InvokerCodecDecoder invokerCodecDecoder) {
        int uInt32 = invokerCodecDecoder.readUInt32();
        RequestIconConfigListCallback requestIconConfigListCallback = this.requestIconConfigListCallbackMap.get(Integer.valueOf(uInt32));
        if (requestIconConfigListCallback != null) {
            requestIconConfigListCallback.complete((d80) ZidlUtil.mmpbUnSerialize(d80.f239248h, invokerCodecDecoder.readBytes()), (x80) ZidlUtil.mmpbUnSerialize(x80.f246052i, invokerCodecDecoder.readBytes()));
            this.requestIconConfigListCallbackMap.remove(Integer.valueOf(uInt32));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __OngetSelfHistoryDataComplete(InvokerCodecDecoder invokerCodecDecoder) {
        int uInt32 = invokerCodecDecoder.readUInt32();
        getSelfHistoryDataCallback getselfhistorydatacallback = this.getSelfHistoryDataCallbackMap.get(Integer.valueOf(uInt32));
        if (getselfhistorydatacallback != null) {
            getselfhistorydatacallback.complete((StatusCgiError) ZidlUtil.mmpbUnSerialize(StatusCgiError.getDefaultInstance(), invokerCodecDecoder.readBytes()), (StatusGetSelfHistoryResp) ZidlUtil.mmpbUnSerialize(StatusGetSelfHistoryResp.getDefaultInstance(), invokerCodecDecoder.readBytes()));
            this.getSelfHistoryDataCallbackMap.remove(Integer.valueOf(uInt32));
        }
    }

    public static StatusCgiManager getInstance() {
        return instance;
    }

    public void commitPublishStatusTaskAsync(fa0 fa0Var, CommitPublishStatusTaskCallback commitPublishStatusTaskCallback) {
        try {
            int iGenTaskId = (int) this.taskIdConvertor.GenTaskId();
            if (commitPublishStatusTaskCallback != null) {
                this.commitPublishStatusTaskCallbackMap.put(Integer.valueOf(iGenTaskId), commitPublishStatusTaskCallback);
            }
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("CommitPublishStatusTask");
            invokerCodecEncoder.writeUInt32(iGenTaskId);
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(fa0Var));
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("StatusCgiManager.commitPublishStatusTask failed", e16);
        }
    }

    public void deleteSelfStatusAsync(p80 p80Var, DeleteSelfStatusCallback deleteSelfStatusCallback) {
        try {
            int iGenTaskId = (int) this.taskIdConvertor.GenTaskId();
            if (deleteSelfStatusCallback != null) {
                this.deleteSelfStatusCallbackMap.put(Integer.valueOf(iGenTaskId), deleteSelfStatusCallback);
            }
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("DeleteSelfStatus");
            invokerCodecEncoder.writeUInt32(iGenTaskId);
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(p80Var));
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("StatusCgiManager.deleteSelfStatus failed", e16);
        }
    }

    public void getCustomIconRecommendDataAsync(ma0 ma0Var, GetCustomIconRecommendDataCallback getCustomIconRecommendDataCallback) {
        try {
            int iGenTaskId = (int) this.taskIdConvertor.GenTaskId();
            if (getCustomIconRecommendDataCallback != null) {
                this.getCustomIconRecommendDataCallbackMap.put(Integer.valueOf(iGenTaskId), getCustomIconRecommendDataCallback);
            }
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("GetCustomIconRecommendData");
            invokerCodecEncoder.writeUInt32(iGenTaskId);
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(ma0Var));
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("StatusCgiManager.getCustomIconRecommendData failed", e16);
        }
    }

    public void getSelfHistoryDataAsync(StatusGetSelfHistoryReq statusGetSelfHistoryReq, getSelfHistoryDataCallback getselfhistorydatacallback) {
        try {
            int iGenTaskId = (int) this.taskIdConvertor.GenTaskId();
            if (getselfhistorydatacallback != null) {
                this.getSelfHistoryDataCallbackMap.put(Integer.valueOf(iGenTaskId), getselfhistorydatacallback);
            }
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getSelfHistoryData");
            invokerCodecEncoder.writeUInt32(iGenTaskId);
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(statusGetSelfHistoryReq));
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("StatusCgiManager.getSelfHistoryData failed", e16);
        }
    }

    public void requestIconConfigListAsync(w80 w80Var, RequestIconConfigListCallback requestIconConfigListCallback) {
        try {
            int iGenTaskId = (int) this.taskIdConvertor.GenTaskId();
            if (requestIconConfigListCallback != null) {
                this.requestIconConfigListCallbackMap.put(Integer.valueOf(iGenTaskId), requestIconConfigListCallback);
            }
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("RequestIconConfigList");
            invokerCodecEncoder.writeUInt32(iGenTaskId);
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(w80Var));
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("StatusCgiManager.requestIconConfigList failed", e16);
        }
    }
}

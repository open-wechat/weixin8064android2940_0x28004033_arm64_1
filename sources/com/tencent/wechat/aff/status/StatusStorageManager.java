package com.tencent.wechat.aff.status;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.wechat.zidl2.ClientInvoker;
import com.tencent.wechat.zidl2.InvokerCodecDecoder;
import com.tencent.wechat.zidl2.InvokerCodecEncoder;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.h80;
import gf5.h90;
import gf5.k90;
import gf5.l90;
import gf5.m90;
import gf5.n90;
import gf5.x60;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public class StatusStorageManager extends ClientInvoker {
    private static StatusStorageManager instance = new StatusStorageManager();
    private ConcurrentHashMap<Integer, testCallback> testCallbackMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<Integer, InitIconConfigCallback> initIconConfigCallbackMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<Integer, cleanExpireDBCallback> cleanExpireDBCallbackMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, StatusInfoChangeEvent> statusInfoChangeEventMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, StatusCommentChangeEvent> statusCommentChangeEventMap = new ConcurrentHashMap<>();

    public interface InitIconConfigCallback {
        void complete();
    }

    public interface StatusCommentChangeEvent {
        void event(int i16, int i17, h80 h80Var);
    }

    public interface StatusInfoChangeEvent {
        void event(int i16, int i17, k90 k90Var);
    }

    public interface cleanExpireDBCallback {
        void complete(m90 m90Var);
    }

    public interface testCallback {
        void complete(int i16);
    }

    public StatusStorageManager() {
        createClientInvoker("status.StatusStorageManager@Get", null);
        this.methodInvokeDispatcher.put("OntestComplete", new ClientInvoker.InvokerInterface() { // from class: hf5.b$$a
            @Override // com.tencent.wechat.zidl2.ClientInvoker.InvokerInterface
            public final void invoke(InvokerCodecDecoder invokerCodecDecoder) {
                this.f261291a.__OntestComplete(invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("OnInitIconConfigComplete", new ClientInvoker.InvokerInterface() { // from class: hf5.b$$b
            @Override // com.tencent.wechat.zidl2.ClientInvoker.InvokerInterface
            public final void invoke(InvokerCodecDecoder invokerCodecDecoder) {
                this.f261292a.__OnInitIconConfigComplete(invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("OncleanExpireDBComplete", new ClientInvoker.InvokerInterface() { // from class: hf5.b$$c
            @Override // com.tencent.wechat.zidl2.ClientInvoker.InvokerInterface
            public final void invoke(InvokerCodecDecoder invokerCodecDecoder) {
                this.f261293a.__OncleanExpireDBComplete(invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("OnStatusInfoChangeEvent", new ClientInvoker.InvokerInterface() { // from class: hf5.b$$d
            @Override // com.tencent.wechat.zidl2.ClientInvoker.InvokerInterface
            public final void invoke(InvokerCodecDecoder invokerCodecDecoder) {
                this.f261294a.__OnStatusInfoChangeEvent(invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("OnStatusCommentChangeEvent", new ClientInvoker.InvokerInterface() { // from class: hf5.b$$e
            @Override // com.tencent.wechat.zidl2.ClientInvoker.InvokerInterface
            public final void invoke(InvokerCodecDecoder invokerCodecDecoder) {
                this.f261295a.__OnStatusCommentChangeEvent(invokerCodecDecoder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __OnInitIconConfigComplete(InvokerCodecDecoder invokerCodecDecoder) {
        int uInt32 = invokerCodecDecoder.readUInt32();
        InitIconConfigCallback initIconConfigCallback = this.initIconConfigCallbackMap.get(Integer.valueOf(uInt32));
        if (initIconConfigCallback != null) {
            initIconConfigCallback.complete();
            this.initIconConfigCallbackMap.remove(Integer.valueOf(uInt32));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __OnStatusCommentChangeEvent(InvokerCodecDecoder invokerCodecDecoder) {
        this.statusCommentChangeEventMap.size();
        int uInt32 = invokerCodecDecoder.readUInt32();
        int uInt322 = invokerCodecDecoder.readUInt32();
        h80 h80Var = (h80) ZidlUtil.mmpbUnSerialize(h80.f240603w, invokerCodecDecoder.readBytes());
        for (Map.Entry<String, StatusCommentChangeEvent> entry : this.statusCommentChangeEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event(uInt32, uInt322, h80Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __OnStatusInfoChangeEvent(InvokerCodecDecoder invokerCodecDecoder) {
        this.statusInfoChangeEventMap.size();
        int uInt32 = invokerCodecDecoder.readUInt32();
        int uInt322 = invokerCodecDecoder.readUInt32();
        k90 k90Var = (k90) ZidlUtil.mmpbUnSerialize(k90.f241571u, invokerCodecDecoder.readBytes());
        for (Map.Entry<String, StatusInfoChangeEvent> entry : this.statusInfoChangeEventMap.entrySet()) {
            entry.getKey();
            entry.getValue().event(uInt32, uInt322, k90Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __OncleanExpireDBComplete(InvokerCodecDecoder invokerCodecDecoder) {
        int uInt32 = invokerCodecDecoder.readUInt32();
        cleanExpireDBCallback cleanexpiredbcallback = this.cleanExpireDBCallbackMap.get(Integer.valueOf(uInt32));
        if (cleanexpiredbcallback != null) {
            cleanexpiredbcallback.complete((m90) ZidlUtil.mmpbUnSerialize(m90.f242258i, invokerCodecDecoder.readBytes()));
            this.cleanExpireDBCallbackMap.remove(Integer.valueOf(uInt32));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __OntestComplete(InvokerCodecDecoder invokerCodecDecoder) {
        int uInt32 = invokerCodecDecoder.readUInt32();
        testCallback testcallback = this.testCallbackMap.get(Integer.valueOf(uInt32));
        if (testcallback != null) {
            testcallback.complete(invokerCodecDecoder.readInt32());
            this.testCallbackMap.remove(Integer.valueOf(uInt32));
        }
    }

    public static StatusStorageManager getInstance() {
        return instance;
    }

    public void cleanExpireDBAsync(long j16, boolean z16, boolean z17, cleanExpireDBCallback cleanexpiredbcallback) {
        try {
            int iGenTaskId = (int) this.taskIdConvertor.GenTaskId();
            if (cleanexpiredbcallback != null) {
                this.cleanExpireDBCallbackMap.put(Integer.valueOf(iGenTaskId), cleanexpiredbcallback);
            }
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("cleanExpireDB");
            invokerCodecEncoder.writeUInt32(iGenTaskId);
            invokerCodecEncoder.writeInt64(j16);
            invokerCodecEncoder.writeBoolean(z16);
            invokerCodecEncoder.writeBoolean(z17);
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.cleanExpireDB failed", e16);
        }
    }

    public void constructStatusInfoCache() {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("constructStatusInfoCache");
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.constructStatusInfoCache failed", e16);
        }
    }

    public m90 deleteLocalPublishStatusInfo(k90 k90Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("DeleteLocalPublishStatusInfo");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(k90Var));
            return (m90) ZidlUtil.mmpbUnSerialize(m90.f242258i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.deleteLocalPublishStatusInfo failed", e16);
        }
    }

    public m90 deleteStatusInfoWithId(String str, int i16) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("deleteStatusInfoWithId");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeUInt32(i16);
            return (m90) ZidlUtil.mmpbUnSerialize(m90.f242258i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.deleteStatusInfoWithId failed", e16);
        }
    }

    public m90 deleteStatusInfoWithUsername(String str, int i16) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("deleteStatusInfoWithUsername");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeUInt32(i16);
            return (m90) ZidlUtil.mmpbUnSerialize(m90.f242258i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.deleteStatusInfoWithUsername failed", e16);
        }
    }

    public m90 deleteTempStatusInfo(String str, long j16, int i16) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("deleteTempStatusInfo");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeInt64(j16);
            invokerCodecEncoder.writeUInt32(i16);
            return (m90) ZidlUtil.mmpbUnSerialize(m90.f242258i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.deleteTempStatusInfo failed", e16);
        }
    }

    public m90 getAllCacheStatsInfo() {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getAllCacheStatsInfo");
            return (m90) ZidlUtil.mmpbUnSerialize(m90.f242258i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.getAllCacheStatsInfo failed", e16);
        }
    }

    public int getKV(String str, int i16) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getKV");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeInt32(i16);
            return new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readInt32();
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.getKV failed", e16);
        }
    }

    public void init(String str, String str2, int i16, boolean z16, String str3) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString(APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeString(str2);
            invokerCodecEncoder.writeUInt32(i16);
            invokerCodecEncoder.writeBoolean(z16);
            invokerCodecEncoder.writeString(str3);
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.init failed", e16);
        }
    }

    public void initIconConfigAsync(h90 h90Var, InitIconConfigCallback initIconConfigCallback) {
        try {
            int iGenTaskId = (int) this.taskIdConvertor.GenTaskId();
            if (initIconConfigCallback != null) {
                this.initIconConfigCallbackMap.put(Integer.valueOf(iGenTaskId), initIconConfigCallback);
            }
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("InitIconConfig");
            invokerCodecEncoder.writeUInt32(iGenTaskId);
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(h90Var));
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.initIconConfig failed", e16);
        }
    }

    public m90 insertOrReplaceInfo(k90 k90Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("insertOrReplaceInfo");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(k90Var));
            return (m90) ZidlUtil.mmpbUnSerialize(m90.f242258i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.insertOrReplaceInfo failed", e16);
        }
    }

    public boolean markReadUserLatestStatus(String str) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("MarkReadUserLatestStatus");
            invokerCodecEncoder.writeString(str);
            return new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBoolean();
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.markReadUserLatestStatus failed", e16);
        }
    }

    public m90 selectStatusInfo(l90 l90Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("selectStatusInfo");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(l90Var));
            return (m90) ZidlUtil.mmpbUnSerialize(m90.f242258i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.selectStatusInfo failed", e16);
        }
    }

    public m90 selectStatusInfoWithId(String str) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("selectStatusInfoWithId");
            invokerCodecEncoder.writeString(str);
            return (m90) ZidlUtil.mmpbUnSerialize(m90.f242258i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.selectStatusInfoWithId failed", e16);
        }
    }

    public m90 selectStatusInfoWithUsername(String str, int i16, int i17, long j16) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("selectStatusInfoWithUsername");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeInt32(i16);
            invokerCodecEncoder.writeInt32(i17);
            invokerCodecEncoder.writeInt64(j16);
            return (m90) ZidlUtil.mmpbUnSerialize(m90.f242258i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.selectStatusInfoWithUsername failed", e16);
        }
    }

    public boolean setKV(String str, int i16) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("setKV");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeInt32(i16);
            return new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBoolean();
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.setKV failed", e16);
        }
    }

    public void subscribeStatusCommentChangeEvent(String str, StatusCommentChangeEvent statusCommentChangeEvent) {
        this.statusCommentChangeEventMap.put(str, statusCommentChangeEvent);
    }

    public void subscribeStatusInfoChangeEvent(String str, StatusInfoChangeEvent statusInfoChangeEvent) {
        this.statusInfoChangeEventMap.put(str, statusInfoChangeEvent);
    }

    public void testAsync(String str, testCallback testcallback) {
        try {
            int iGenTaskId = (int) this.taskIdConvertor.GenTaskId();
            if (testcallback != null) {
                this.testCallbackMap.put(Integer.valueOf(iGenTaskId), testcallback);
            }
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("test");
            invokerCodecEncoder.writeUInt32(iGenTaskId);
            invokerCodecEncoder.writeString(str);
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.test failed", e16);
        }
    }

    public void unSubscribeStatusCommentChangeEvent(String str) {
        this.statusCommentChangeEventMap.remove(str);
    }

    public void unSubscribeStatusInfoChangeEvent(String str) {
        this.statusInfoChangeEventMap.remove(str);
    }

    public void updateConfig(String str) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("updateConfig");
            invokerCodecEncoder.writeString(str);
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.updateConfig failed", e16);
        }
    }

    public m90 updateStatusInteractData(String str, n90 n90Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("updateStatusInteractData");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(n90Var));
            return (m90) ZidlUtil.mmpbUnSerialize(m90.f242258i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.updateStatusInteractData failed", e16);
        }
    }

    public m90 updateStatusPrivateData(String str, x60 x60Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("updateStatusPrivateData");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(x60Var));
            return (m90) ZidlUtil.mmpbUnSerialize(m90.f242258i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusStorageManager.updateStatusPrivateData failed", e16);
        }
    }
}

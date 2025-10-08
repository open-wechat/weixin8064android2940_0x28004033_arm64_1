package com.tencent.wechat.aff.newlife;

import com.tencent.wechat.zidl2.InvokerCodecDecoder;
import com.tencent.wechat.zidl2.InvokerCodecEncoder;
import com.tencent.wechat.zidl2.ServerInvoker;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class AffSyncCppToNativeManagerInvoker extends ServerInvoker {
    private AffSyncCppToNativeManagerBase stub;

    public AffSyncCppToNativeManagerInvoker() {
        this.methodInvokeDispatcher.put("debugInfo", new ServerInvoker.InvokerInterface() { // from class: ff5.g$$a
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f228757a.__debugInfo(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("debugSwitchInfo", new ServerInvoker.InvokerInterface() { // from class: ff5.g$$d
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f228760a.__debugSwitchInfo(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("handleCmd", new ServerInvoker.InvokerInterface() { // from class: ff5.g$$e
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f228761a.__handleCmd(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("enableSync", new ServerInvoker.InvokerInterface() { // from class: ff5.g$$f
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f228762a.__enableSync(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("getConfigSyncKeyPathList", new ServerInvoker.InvokerInterface() { // from class: ff5.g$$g
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f228763a.__getConfigSyncKeyPathList(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("getNewLifeRequestSyncResult", new ServerInvoker.InvokerInterface() { // from class: ff5.g$$h
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f228764a.__getNewLifeRequestSyncResult(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("getWebSearchRequestSyncConfig", new ServerInvoker.InvokerInterface() { // from class: ff5.g$$i
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f228765a.__getWebSearchRequestSyncConfig(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("isShowLookOneLookEntry", new ServerInvoker.InvokerInterface() { // from class: ff5.g$$j
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f228766a.__isShowLookOneLookEntry(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("isShowWebSearchEntry", new ServerInvoker.InvokerInterface() { // from class: ff5.g$$k
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f228767a.__isShowWebSearchEntry(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("mergeSyncKey", new ServerInvoker.InvokerInterface() { // from class: ff5.g$$b
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f228758a.__mergeSyncKey(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("getLiteAppVersionInfo", new ServerInvoker.InvokerInterface() { // from class: ff5.g$$c
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f228759a.__getLiteAppVersionInfo(str, invokerCodecDecoder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __debugInfo(String str, InvokerCodecDecoder invokerCodecDecoder) {
        String strDebugInfo = this.stub.debugInfo((NewLifeSyncRequest) ZidlUtil.mmpbUnSerialize(NewLifeSyncRequest.getDefaultInstance(), invokerCodecDecoder.readBytes()));
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeString(strDebugInfo);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __debugSwitchInfo(String str, InvokerCodecDecoder invokerCodecDecoder) {
        String strDebugSwitchInfo = this.stub.debugSwitchInfo((EntranceReportSwitch) ZidlUtil.mmpbUnSerialize(EntranceReportSwitch.getDefaultInstance(), invokerCodecDecoder.readBytes()));
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeString(strDebugSwitchInfo);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __enableSync(String str, InvokerCodecDecoder invokerCodecDecoder) {
        boolean zEnableSync = this.stub.enableSync(invokerCodecDecoder.readUInt32(), invokerCodecDecoder.readUInt32());
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBoolean(zEnableSync);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __getConfigSyncKeyPathList(String str, InvokerCodecDecoder invokerCodecDecoder) {
        ArrayList<String> configSyncKeyPathList = this.stub.getConfigSyncKeyPathList(invokerCodecDecoder.readUInt32());
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeStringList(configSyncKeyPathList);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __getLiteAppVersionInfo(String str, InvokerCodecDecoder invokerCodecDecoder) {
        SearchSyncClientCustomInfo liteAppVersionInfo = this.stub.getLiteAppVersionInfo();
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(liteAppVersionInfo));
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __getNewLifeRequestSyncResult(String str, InvokerCodecDecoder invokerCodecDecoder) {
        NewLifeRequestSyncActionResult newLifeRequestSyncResult = this.stub.getNewLifeRequestSyncResult();
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(newLifeRequestSyncResult));
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __getWebSearchRequestSyncConfig(String str, InvokerCodecDecoder invokerCodecDecoder) {
        WebSearchRequestSyncConfig webSearchRequestSyncConfig = this.stub.getWebSearchRequestSyncConfig();
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(webSearchRequestSyncConfig));
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __handleCmd(String str, InvokerCodecDecoder invokerCodecDecoder) {
        this.stub.handleCmd(invokerCodecDecoder.readUInt32(), (FinderCmdItem) ZidlUtil.mmpbUnSerialize(FinderCmdItem.getDefaultInstance(), invokerCodecDecoder.readBytes()), invokerCodecDecoder.readUInt32(), invokerCodecDecoder.readBoolean());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __isShowLookOneLookEntry(String str, InvokerCodecDecoder invokerCodecDecoder) {
        boolean zIsShowLookOneLookEntry = this.stub.isShowLookOneLookEntry();
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBoolean(zIsShowLookOneLookEntry);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __isShowWebSearchEntry(String str, InvokerCodecDecoder invokerCodecDecoder) {
        boolean zIsShowWebSearchEntry = this.stub.isShowWebSearchEntry();
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBoolean(zIsShowWebSearchEntry);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __mergeSyncKey(String str, InvokerCodecDecoder invokerCodecDecoder) {
        String strMergeSyncKey = this.stub.mergeSyncKey(invokerCodecDecoder.readString(), invokerCodecDecoder.readString());
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeString(strMergeSyncKey);
        return invokerCodecEncoder.getByteBuffer();
    }

    @Override // com.tencent.wechat.zidl2.ServerInvoker
    public void attachStub(Object obj) {
        this.stub = (AffSyncCppToNativeManagerBase) obj;
    }
}

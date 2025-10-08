package com.tencent.wechat.aff.finder;

import com.tencent.wechat.aff.finder.AffFinderProviderBase;
import com.tencent.wechat.zidl2.InvokerCodecDecoder;
import com.tencent.wechat.zidl2.InvokerCodecEncoder;
import com.tencent.wechat.zidl2.ServerInvoker;
import com.tencent.wechat.zidl2.TaskIdConvertor;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.a8;
import gf5.be;
import gf5.f9;
import gf5.md0;
import gf5.o;
import gf5.sl;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public class AffFinderProviderInvoker extends ServerInvoker implements AffFinderProviderBase.Callback {
    private AffFinderProviderBase stub;

    public AffFinderProviderInvoker() {
        this.methodInvokeDispatcher.put("finderGetCurrentUsername", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$a
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221151a.__finderGetCurrentUsername(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("curTabSessionID", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$c
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221153a.__curTabSessionID(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("curContextID", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$h
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221158a.__curContextID(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("finderGetCGIBaseRequest", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$i
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221159a.__finderGetCGIBaseRequest(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("finderRedDotWillAddAction", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$j
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221160a.__finderRedDotWillAddAction(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("finderRedDotHasAddAction", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$k
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221161a.__finderRedDotHasAddActionAsync(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("finderRedDotWillDisposeAction", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$m
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221163a.__finderRedDotWillDisposeAction(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("finderRedDotHasDisposeAction", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$n
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221164a.__finderRedDotHasDisposeActionAsync(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("finderRedDotEnableUseCtrlInfoInNMStrategy", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$o
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221165a.__finderRedDotEnableUseCtrlInfoInNMStrategy(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("finderRedDotDataReceiveWithPathKey", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$p
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221166a.__finderRedDotDataReceiveWithPathKey(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("finderRedDotDataChangedWithPathKey", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$l
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221162a.__finderRedDotDataChangedWithPathKey(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("finderRedDotDataRevokedWithPathKey", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$q
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221167a.__finderRedDotDataRevokedWithPathKey(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("finderRedDotDataReceiveRedDotBindObjectPathKey", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$r
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221168a.__finderRedDotDataReceiveRedDotBindObjectPathKey(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("finderRedDotDataChangedAction", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$s
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221169a.__finderRedDotDataChangedActionAsync(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("reddotPersonalExposeClearSwitch", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$t
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221170a.__reddotPersonalExposeClearSwitch(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("getPrivateMsgTotalUnreadCountByUsername", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$u
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221171a.__getPrivateMsgTotalUnreadCountByUsername(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("getCurFinderUnreadCountByUsername", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$v
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221172a.__getCurFinderUnreadCountByUsername(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("reddotWillRevokeTipsUuidArray", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$w
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221173a.__reddotWillRevokeTipsUuidArray(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("isRedDotMeetWithCondition", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$x
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221174a.__isRedDotMeetWithCondition(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("getContact", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$b
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221152a.__getContact(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("getLocalFinderObject", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$d
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221154a.__getLocalFinderObject(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("getFeedSessionBuffer", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$e
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221155a.__getFeedSessionBuffer(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("saveFinderObject", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$f
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221156a.__saveFinderObject(str, invokerCodecDecoder);
            }
        });
        this.methodInvokeDispatcher.put("getCacheLocation", new ServerInvoker.InvokerInterface() { // from class: ef5.a$$g
            @Override // com.tencent.wechat.zidl2.ServerInvoker.InvokerInterface
            public final ByteBuffer invoke(String str, InvokerCodecDecoder invokerCodecDecoder) {
                return this.f221157a.__getCacheLocation(str, invokerCodecDecoder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __curContextID(String str, InvokerCodecDecoder invokerCodecDecoder) {
        String strCurContextID = this.stub.curContextID();
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeString(strCurContextID);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __curTabSessionID(String str, InvokerCodecDecoder invokerCodecDecoder) {
        String strCurTabSessionID = this.stub.curTabSessionID();
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeString(strCurTabSessionID);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __finderGetCGIBaseRequest(String str, InvokerCodecDecoder invokerCodecDecoder) {
        a8 a8VarFinderGetCGIBaseRequest = this.stub.finderGetCGIBaseRequest(invokerCodecDecoder.readInt32(), invokerCodecDecoder.readInt32());
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(a8VarFinderGetCGIBaseRequest));
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __finderGetCurrentUsername(String str, InvokerCodecDecoder invokerCodecDecoder) {
        String strFinderGetCurrentUsername = this.stub.finderGetCurrentUsername();
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeString(strFinderGetCurrentUsername);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __finderRedDotDataChangedActionAsync(String str, InvokerCodecDecoder invokerCodecDecoder) {
        long serverId = this.taskIdConvertor.toServerId(str, invokerCodecDecoder.readUInt64());
        AffFinderProviderBase affFinderProviderBase = this.stub;
        int uInt32 = invokerCodecDecoder.readUInt32();
        int uInt322 = invokerCodecDecoder.readUInt32();
        o oVar = o.f242859g;
        affFinderProviderBase.finderRedDotDataChangedActionAsync(serverId, uInt32, uInt322, (o) ZidlUtil.mmpbUnSerialize(oVar, invokerCodecDecoder.readBytes()), (o) ZidlUtil.mmpbUnSerialize(oVar, invokerCodecDecoder.readBytes()), invokerCodecDecoder.readString());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __finderRedDotDataChangedWithPathKey(String str, InvokerCodecDecoder invokerCodecDecoder) {
        this.stub.finderRedDotDataChangedWithPathKey(invokerCodecDecoder.readString());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __finderRedDotDataReceiveRedDotBindObjectPathKey(String str, InvokerCodecDecoder invokerCodecDecoder) {
        this.stub.finderRedDotDataReceiveRedDotBindObjectPathKey(invokerCodecDecoder.readString());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __finderRedDotDataReceiveWithPathKey(String str, InvokerCodecDecoder invokerCodecDecoder) {
        this.stub.finderRedDotDataReceiveWithPathKey(invokerCodecDecoder.readString(), invokerCodecDecoder.readBoolean());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __finderRedDotDataRevokedWithPathKey(String str, InvokerCodecDecoder invokerCodecDecoder) {
        this.stub.finderRedDotDataRevokedWithPathKey(invokerCodecDecoder.readString());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __finderRedDotEnableUseCtrlInfoInNMStrategy(String str, InvokerCodecDecoder invokerCodecDecoder) {
        boolean zFinderRedDotEnableUseCtrlInfoInNMStrategy = this.stub.finderRedDotEnableUseCtrlInfoInNMStrategy(invokerCodecDecoder.readString(), invokerCodecDecoder.readBoolean(), (o) ZidlUtil.mmpbUnSerialize(o.f242859g, invokerCodecDecoder.readBytes()));
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBoolean(zFinderRedDotEnableUseCtrlInfoInNMStrategy);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __finderRedDotHasAddActionAsync(String str, InvokerCodecDecoder invokerCodecDecoder) {
        this.stub.finderRedDotHasAddActionAsync(this.taskIdConvertor.toServerId(str, invokerCodecDecoder.readUInt64()), (o) ZidlUtil.mmpbUnSerialize(o.f242859g, invokerCodecDecoder.readBytes()));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __finderRedDotHasDisposeActionAsync(String str, InvokerCodecDecoder invokerCodecDecoder) {
        this.stub.finderRedDotHasDisposeActionAsync(this.taskIdConvertor.toServerId(str, invokerCodecDecoder.readUInt64()), invokerCodecDecoder.readString(), (o) ZidlUtil.mmpbUnSerialize(o.f242859g, invokerCodecDecoder.readBytes()));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __finderRedDotWillAddAction(String str, InvokerCodecDecoder invokerCodecDecoder) {
        boolean zFinderRedDotWillAddAction = this.stub.finderRedDotWillAddAction((o) ZidlUtil.mmpbUnSerialize(o.f242859g, invokerCodecDecoder.readBytes()));
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBoolean(zFinderRedDotWillAddAction);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __finderRedDotWillDisposeAction(String str, InvokerCodecDecoder invokerCodecDecoder) {
        boolean zFinderRedDotWillDisposeAction = this.stub.finderRedDotWillDisposeAction(invokerCodecDecoder.readString());
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBoolean(zFinderRedDotWillDisposeAction);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __getCacheLocation(String str, InvokerCodecDecoder invokerCodecDecoder) {
        be cacheLocation = this.stub.getCacheLocation();
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(cacheLocation));
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __getContact(String str, InvokerCodecDecoder invokerCodecDecoder) {
        ArrayList<f9> contact = this.stub.getContact(invokerCodecDecoder.readString());
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBytesList(ZidlUtil.mmpbSerialize(contact));
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __getCurFinderUnreadCountByUsername(String str, InvokerCodecDecoder invokerCodecDecoder) {
        int curFinderUnreadCountByUsername = this.stub.getCurFinderUnreadCountByUsername(invokerCodecDecoder.readString(), invokerCodecDecoder.readBoolean(), invokerCodecDecoder.readUInt32(), invokerCodecDecoder.readUInt32());
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeUInt32(curFinderUnreadCountByUsername);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __getFeedSessionBuffer(String str, InvokerCodecDecoder invokerCodecDecoder) {
        String feedSessionBuffer = this.stub.getFeedSessionBuffer(invokerCodecDecoder.readString(), md0.i(invokerCodecDecoder.readInt32()), invokerCodecDecoder.readString());
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeString(feedSessionBuffer);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __getLocalFinderObject(String str, InvokerCodecDecoder invokerCodecDecoder) {
        ArrayList<sl> localFinderObject = this.stub.getLocalFinderObject(invokerCodecDecoder.readStringList());
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBytesList(ZidlUtil.mmpbSerialize(localFinderObject));
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __getPrivateMsgTotalUnreadCountByUsername(String str, InvokerCodecDecoder invokerCodecDecoder) {
        int privateMsgTotalUnreadCountByUsername = this.stub.getPrivateMsgTotalUnreadCountByUsername(invokerCodecDecoder.readString());
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeUInt32(privateMsgTotalUnreadCountByUsername);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __isRedDotMeetWithCondition(String str, InvokerCodecDecoder invokerCodecDecoder) {
        boolean zIsRedDotMeetWithCondition = this.stub.isRedDotMeetWithCondition(invokerCodecDecoder.readString(), (o) ZidlUtil.mmpbUnSerialize(o.f242859g, invokerCodecDecoder.readBytes()));
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBoolean(zIsRedDotMeetWithCondition);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __reddotPersonalExposeClearSwitch(String str, InvokerCodecDecoder invokerCodecDecoder) {
        boolean zReddotPersonalExposeClearSwitch = this.stub.reddotPersonalExposeClearSwitch();
        InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
        invokerCodecEncoder.writeBoolean(zReddotPersonalExposeClearSwitch);
        return invokerCodecEncoder.getByteBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __reddotWillRevokeTipsUuidArray(String str, InvokerCodecDecoder invokerCodecDecoder) {
        this.stub.reddotWillRevokeTipsUuidArray(invokerCodecDecoder.readStringList());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer __saveFinderObject(String str, InvokerCodecDecoder invokerCodecDecoder) {
        this.stub.saveFinderObject(ZidlUtil.mmpbUnSerialize(sl.f244307l2, invokerCodecDecoder.readBytesList()), md0.i(invokerCodecDecoder.readInt32()), invokerCodecDecoder.readString());
        return null;
    }

    @Override // com.tencent.wechat.zidl2.ServerInvoker
    public void attachStub(Object obj) {
        AffFinderProviderBase affFinderProviderBase = (AffFinderProviderBase) obj;
        affFinderProviderBase.setCallback(this);
        this.stub = affFinderProviderBase;
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase.Callback
    public void onfinderRedDotDataChangedActionComplete(long j16) {
        try {
            TaskIdConvertor.ClientIdContext clientId = this.taskIdConvertor.toClientId(j16);
            if (clientId == null) {
                String.format("onfinderRedDotDataChangedActionComplete taskid:%dnot found!", Long.valueOf(j16));
                return;
            }
            this.taskIdConvertor.removeServerId(j16);
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString("OnfinderRedDotDataChangedActionComplete");
            invokerCodecEncoder.writeUInt64(clientId.getTaskId());
            invoke(clientId.getClientId(), invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("AffFinderProviderInvoker.onfinderRedDotDataChangedActionComplete failed", e16);
        }
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase.Callback
    public void onfinderRedDotHasAddActionComplete(long j16) {
        try {
            TaskIdConvertor.ClientIdContext clientId = this.taskIdConvertor.toClientId(j16);
            if (clientId == null) {
                String.format("onfinderRedDotHasAddActionComplete taskid:%dnot found!", Long.valueOf(j16));
                return;
            }
            this.taskIdConvertor.removeServerId(j16);
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString("OnfinderRedDotHasAddActionComplete");
            invokerCodecEncoder.writeUInt64(clientId.getTaskId());
            invoke(clientId.getClientId(), invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("AffFinderProviderInvoker.onfinderRedDotHasAddActionComplete failed", e16);
        }
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase.Callback
    public void onfinderRedDotHasDisposeActionComplete(long j16) {
        try {
            TaskIdConvertor.ClientIdContext clientId = this.taskIdConvertor.toClientId(j16);
            if (clientId == null) {
                String.format("onfinderRedDotHasDisposeActionComplete taskid:%dnot found!", Long.valueOf(j16));
                return;
            }
            this.taskIdConvertor.removeServerId(j16);
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString("OnfinderRedDotHasDisposeActionComplete");
            invokerCodecEncoder.writeUInt64(clientId.getTaskId());
            invoke(clientId.getClientId(), invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("AffFinderProviderInvoker.onfinderRedDotHasDisposeActionComplete failed", e16);
        }
    }
}

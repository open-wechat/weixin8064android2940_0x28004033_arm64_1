package com.tencent.wechat.aff.status;

import com.tencent.wechat.zidl2.ClientInvoker;
import com.tencent.wechat.zidl2.InvokerCodecDecoder;
import com.tencent.wechat.zidl2.InvokerCodecEncoder;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.ca0;
import gf5.d90;
import gf5.da0;
import gf5.f90;
import gf5.i90;
import gf5.ja0;
import gf5.k90;
import gf5.ka0;
import gf5.q90;
import gf5.r90;
import gf5.s80;
import gf5.t80;

/* loaded from: classes9.dex */
public class StatusLogicManager extends ClientInvoker {
    private static StatusLogicManager instance = new StatusLogicManager();

    public StatusLogicManager() {
        createClientInvoker("status.StatusLogicManager@Get", null);
    }

    public static StatusLogicManager getInstance() {
        return instance;
    }

    public d90 findValidStatusIconAction(String str) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("findValidStatusIconAction");
            invokerCodecEncoder.writeString(str);
            return (d90) ZidlUtil.mmpbUnSerialize(d90.f239262i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicManager.findValidStatusIconAction failed", e16);
        }
    }

    public t80 genStatusFeedMediaLocalFilePath(s80 s80Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("GenStatusFeedMediaLocalFilePath");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(s80Var));
            return (t80) ZidlUtil.mmpbUnSerialize(t80.f244572h, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicManager.genStatusFeedMediaLocalFilePath failed", e16);
        }
    }

    public i90 getIcon(String str) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getIcon");
            invokerCodecEncoder.writeString(str);
            return (i90) ZidlUtil.mmpbUnSerialize(i90.f240938i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicManager.getIcon failed", e16);
        }
    }

    public r90 getStatusItemIconDescDataWithReq(q90 q90Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("GetStatusItemIconDescDataWithReq");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(q90Var));
            return (r90) ZidlUtil.mmpbUnSerialize(r90.f243958i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicManager.getStatusItemIconDescDataWithReq failed", e16);
        }
    }

    public String getStatusName(k90 k90Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getStatusName");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(k90Var));
            return new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readString();
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicManager.getStatusName failed", e16);
        }
    }

    public da0 getStatusPublishIconGroupWithReq(ca0 ca0Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("GetStatusPublishIconGroupWithReq");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(ca0Var));
            return (da0) ZidlUtil.mmpbUnSerialize(da0.f239271i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicManager.getStatusPublishIconGroupWithReq failed", e16);
        }
    }

    public ka0 getTopicGroupListData(ja0 ja0Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getTopicGroupListData");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(ja0Var));
            return (ka0) ZidlUtil.mmpbUnSerialize(ka0.f241590i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicManager.getTopicGroupListData failed", e16);
        }
    }

    public void updateClusterPresentType(String str) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("updateClusterPresentType");
            invokerCodecEncoder.writeString(str);
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicManager.updateClusterPresentType failed", e16);
        }
    }

    public void updateIconConfigList(f90 f90Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("updateIconConfigList");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(f90Var));
            invoke(invokerCodecEncoder.getByteBuffer());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicManager.updateIconConfigList failed", e16);
        }
    }
}

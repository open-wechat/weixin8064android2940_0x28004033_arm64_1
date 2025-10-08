package com.tencent.wechat.aff.status;

import com.tencent.wechat.zidl2.ClientInvoker;
import com.tencent.wechat.zidl2.InvokerCodecDecoder;
import com.tencent.wechat.zidl2.InvokerCodecEncoder;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.e80;
import gf5.k90;
import gf5.o90;
import gf5.y80;
import gf5.y90;

/* loaded from: classes9.dex */
public class StatusXmlParseManager extends ClientInvoker {
    private static StatusXmlParseManager instance = new StatusXmlParseManager();

    public StatusXmlParseManager() {
        createClientInvoker("status.StatusXmlParseManager@Get", null);
    }

    public static StatusXmlParseManager getInstance() {
        return instance;
    }

    public k90 createStatusInfoByHistory(y80 y80Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("createStatusInfoByHistory");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(y80Var));
            return (k90) ZidlUtil.mmpbUnSerialize(k90.f241571u, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusXmlParseManager.createStatusInfoByHistory failed", e16);
        }
    }

    public e80 dealCgiStatusModelData(String str, String str2) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("dealCgiStatusModelData");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeString(str2);
            return (e80) ZidlUtil.mmpbUnSerialize(e80.f239571h, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusXmlParseManager.dealCgiStatusModelData failed", e16);
        }
    }

    public y90 dealModTextXml(String str) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("dealModTextXml");
            invokerCodecEncoder.writeString(str);
            return (y90) ZidlUtil.mmpbUnSerialize(y90.f246341m, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusXmlParseManager.dealModTextXml failed", e16);
        }
    }

    public y90 dealNewModifyStatusXml(String str) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("dealNewModifyStatusXml");
            invokerCodecEncoder.writeString(str);
            return (y90) ZidlUtil.mmpbUnSerialize(y90.f246341m, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusXmlParseManager.dealNewModifyStatusXml failed", e16);
        }
    }

    public o90 dealStatusCommentMsgXml(String str) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("dealStatusCommentMsgXml");
            invokerCodecEncoder.writeString(str);
            return (o90) ZidlUtil.mmpbUnSerialize(o90.f242964m, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusXmlParseManager.dealStatusCommentMsgXml failed", e16);
        }
    }

    public o90 dealStatusLikeMsgXml(String str, String str2) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("dealStatusLikeMsgXml");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeString(str2);
            return (o90) ZidlUtil.mmpbUnSerialize(o90.f242964m, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusXmlParseManager.dealStatusLikeMsgXml failed", e16);
        }
    }

    public String getHashUserNameByParseLikeMsgXml(String str) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getHashUserNameByParseLikeMsgXml");
            invokerCodecEncoder.writeString(str);
            return new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readString();
        } catch (Exception e16) {
            throw new RuntimeException("StatusXmlParseManager.getHashUserNameByParseLikeMsgXml failed", e16);
        }
    }
}

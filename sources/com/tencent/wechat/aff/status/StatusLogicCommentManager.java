package com.tencent.wechat.aff.status;

import com.tencent.wechat.zidl2.ClientInvoker;
import com.tencent.wechat.zidl2.InvokerCodecDecoder;
import com.tencent.wechat.zidl2.InvokerCodecEncoder;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.h80;
import gf5.j80;
import gf5.k80;

/* loaded from: classes10.dex */
public class StatusLogicCommentManager extends ClientInvoker {
    private static StatusLogicCommentManager instance = new StatusLogicCommentManager();

    public StatusLogicCommentManager() {
        createClientInvoker("status.StatusLogicCommentManager@Get", null);
    }

    public static StatusLogicCommentManager getInstance() {
        return instance;
    }

    public k80 clearAllMessage() {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("clearAllMessage");
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.clearAllMessage failed", e16);
        }
    }

    public k80 deleteComment(String str, long j16) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("deleteComment");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeInt64(j16);
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.deleteComment failed", e16);
        }
    }

    public k80 deleteLikeData(String str, long j16) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("deleteLikeData");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeInt64(j16);
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.deleteLikeData failed", e16);
        }
    }

    public k80 deleteMessage(String str) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("deleteMessage");
            invokerCodecEncoder.writeString(str);
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.deleteMessage failed", e16);
        }
    }

    public k80 getAllMessage(j80 j80Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getAllMessage");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(j80Var));
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.getAllMessage failed", e16);
        }
    }

    public k80 getAllTextStatusLike(String str, int i16) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getAllTextStatusLike");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeInt32(i16);
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.getAllTextStatusLike failed", e16);
        }
    }

    public k80 getCommentMessage(j80 j80Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getCommentMessage");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(j80Var));
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.getCommentMessage failed", e16);
        }
    }

    public k80 getCommentNoSendSuccess(String str) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getCommentNoSendSuccess");
            invokerCodecEncoder.writeString(str);
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.getCommentNoSendSuccess failed", e16);
        }
    }

    public k80 getLikeDataByUserNameAndId(String str, String str2) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getLikeDataByUserNameAndId");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeString(str2);
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.getLikeDataByUserNameAndId failed", e16);
        }
    }

    public k80 getLikeMessage(j80 j80Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getLikeMessage");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(j80Var));
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.getLikeMessage failed", e16);
        }
    }

    public k80 getMessageByCondition(int i16, boolean z16, long j16) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getMessageByCondition");
            invokerCodecEncoder.writeInt32(i16);
            invokerCodecEncoder.writeBoolean(z16);
            invokerCodecEncoder.writeInt64(j16);
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.getMessageByCondition failed", e16);
        }
    }

    public int getMessageCount(j80 j80Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getMessageCount");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(j80Var));
            return new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readInt32();
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.getMessageCount failed", e16);
        }
    }

    public int getNotReadNotifyCount() {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("getNotReadNotifyCount");
            return new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readInt32();
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.getNotReadNotifyCount failed", e16);
        }
    }

    public k80 insertOrReplaceComment(h80 h80Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("insertOrReplaceComment");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(h80Var));
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.insertOrReplaceComment failed", e16);
        }
    }

    public k80 insertOrReplaceLikeData(h80 h80Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("insertOrReplaceLikeData");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(h80Var));
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.insertOrReplaceLikeData failed", e16);
        }
    }

    public k80 isLikeTextStatus(String str) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("isLikeTextStatus");
            invokerCodecEncoder.writeString(str);
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.isLikeTextStatus failed", e16);
        }
    }

    public k80 markAllMessageRead() {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("markAllMessageRead");
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.markAllMessageRead failed", e16);
        }
    }

    public k80 markAllNotifyRead() {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("markAllNotifyRead");
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.markAllNotifyRead failed", e16);
        }
    }

    public k80 performSelfDoLike(String str, boolean z16) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("performSelfDoLike");
            invokerCodecEncoder.writeString(str);
            invokerCodecEncoder.writeBoolean(z16);
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.performSelfDoLike failed", e16);
        }
    }

    public k80 updateCommentSendState(h80 h80Var) {
        try {
            InvokerCodecEncoder invokerCodecEncoder = new InvokerCodecEncoder();
            invokerCodecEncoder.writeString(getClientId());
            invokerCodecEncoder.writeString("updateCommentSendState");
            invokerCodecEncoder.writeBytes(ZidlUtil.mmpbSerialize(h80Var));
            return (k80) ZidlUtil.mmpbUnSerialize(k80.f241562i, new InvokerCodecDecoder(invoke(invokerCodecEncoder.getByteBuffer())).readBytes());
        } catch (Exception e16) {
            throw new RuntimeException("StatusLogicCommentManager.updateCommentSendState failed", e16);
        }
    }
}

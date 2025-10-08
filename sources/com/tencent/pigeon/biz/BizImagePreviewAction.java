package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u00c6\u0003JQ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00c6\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010&J\t\u0010'\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006)"}, d2 = {"Lcom/tencent/pigeon/biz/BizImagePreviewAction;", "", "action", "", "resp", "identity", "Lcom/tencent/pigeon/biz/BizImagePreviewActionIdentity;", "srcCommentInfo", "Lcom/tencent/pigeon/biz/BizImagePreviewActionSrcCommentInfo;", "praiseInfo", "Lcom/tencent/pigeon/biz/BizImagePreviewActionPraiseInfo;", "replyInfo", "Lcom/tencent/pigeon/biz/BizImagePreviewActionReplyInfo;", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/pigeon/biz/BizImagePreviewActionIdentity;Lcom/tencent/pigeon/biz/BizImagePreviewActionSrcCommentInfo;Lcom/tencent/pigeon/biz/BizImagePreviewActionPraiseInfo;Lcom/tencent/pigeon/biz/BizImagePreviewActionReplyInfo;)V", "getAction", "()Ljava/lang/String;", "getIdentity", "()Lcom/tencent/pigeon/biz/BizImagePreviewActionIdentity;", "getPraiseInfo", "()Lcom/tencent/pigeon/biz/BizImagePreviewActionPraiseInfo;", "getReplyInfo", "()Lcom/tencent/pigeon/biz/BizImagePreviewActionReplyInfo;", "getResp", "getSrcCommentInfo", "()Lcom/tencent/pigeon/biz/BizImagePreviewActionSrcCommentInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizImagePreviewAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String action;
    private final BizImagePreviewActionIdentity identity;
    private final BizImagePreviewActionPraiseInfo praiseInfo;
    private final BizImagePreviewActionReplyInfo replyInfo;
    private final String resp;
    private final BizImagePreviewActionSrcCommentInfo srcCommentInfo;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizImagePreviewAction$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizImagePreviewAction;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizImagePreviewAction fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            List<? extends Object> list2 = (List) list.get(2);
            BizImagePreviewActionIdentity bizImagePreviewActionIdentityFromList = list2 != null ? BizImagePreviewActionIdentity.INSTANCE.fromList(list2) : null;
            List<? extends Object> list3 = (List) list.get(3);
            BizImagePreviewActionSrcCommentInfo bizImagePreviewActionSrcCommentInfoFromList = list3 != null ? BizImagePreviewActionSrcCommentInfo.INSTANCE.fromList(list3) : null;
            List<? extends Object> list4 = (List) list.get(4);
            BizImagePreviewActionPraiseInfo bizImagePreviewActionPraiseInfoFromList = list4 != null ? BizImagePreviewActionPraiseInfo.INSTANCE.fromList(list4) : null;
            List<? extends Object> list5 = (List) list.get(5);
            return new BizImagePreviewAction(str, str2, bizImagePreviewActionIdentityFromList, bizImagePreviewActionSrcCommentInfoFromList, bizImagePreviewActionPraiseInfoFromList, list5 != null ? BizImagePreviewActionReplyInfo.INSTANCE.fromList(list5) : null);
        }
    }

    public BizImagePreviewAction() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ BizImagePreviewAction copy$default(BizImagePreviewAction bizImagePreviewAction, String str, String str2, BizImagePreviewActionIdentity bizImagePreviewActionIdentity, BizImagePreviewActionSrcCommentInfo bizImagePreviewActionSrcCommentInfo, BizImagePreviewActionPraiseInfo bizImagePreviewActionPraiseInfo, BizImagePreviewActionReplyInfo bizImagePreviewActionReplyInfo, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = bizImagePreviewAction.action;
        }
        if ((i16 & 2) != 0) {
            str2 = bizImagePreviewAction.resp;
        }
        String str3 = str2;
        if ((i16 & 4) != 0) {
            bizImagePreviewActionIdentity = bizImagePreviewAction.identity;
        }
        BizImagePreviewActionIdentity bizImagePreviewActionIdentity2 = bizImagePreviewActionIdentity;
        if ((i16 & 8) != 0) {
            bizImagePreviewActionSrcCommentInfo = bizImagePreviewAction.srcCommentInfo;
        }
        BizImagePreviewActionSrcCommentInfo bizImagePreviewActionSrcCommentInfo2 = bizImagePreviewActionSrcCommentInfo;
        if ((i16 & 16) != 0) {
            bizImagePreviewActionPraiseInfo = bizImagePreviewAction.praiseInfo;
        }
        BizImagePreviewActionPraiseInfo bizImagePreviewActionPraiseInfo2 = bizImagePreviewActionPraiseInfo;
        if ((i16 & 32) != 0) {
            bizImagePreviewActionReplyInfo = bizImagePreviewAction.replyInfo;
        }
        return bizImagePreviewAction.copy(str, str3, bizImagePreviewActionIdentity2, bizImagePreviewActionSrcCommentInfo2, bizImagePreviewActionPraiseInfo2, bizImagePreviewActionReplyInfo);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* renamed from: component2, reason: from getter */
    public final String getResp() {
        return this.resp;
    }

    /* renamed from: component3, reason: from getter */
    public final BizImagePreviewActionIdentity getIdentity() {
        return this.identity;
    }

    /* renamed from: component4, reason: from getter */
    public final BizImagePreviewActionSrcCommentInfo getSrcCommentInfo() {
        return this.srcCommentInfo;
    }

    /* renamed from: component5, reason: from getter */
    public final BizImagePreviewActionPraiseInfo getPraiseInfo() {
        return this.praiseInfo;
    }

    /* renamed from: component6, reason: from getter */
    public final BizImagePreviewActionReplyInfo getReplyInfo() {
        return this.replyInfo;
    }

    public final BizImagePreviewAction copy(String action, String resp, BizImagePreviewActionIdentity identity, BizImagePreviewActionSrcCommentInfo srcCommentInfo, BizImagePreviewActionPraiseInfo praiseInfo, BizImagePreviewActionReplyInfo replyInfo) {
        return new BizImagePreviewAction(action, resp, identity, srcCommentInfo, praiseInfo, replyInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizImagePreviewAction)) {
            return false;
        }
        BizImagePreviewAction bizImagePreviewAction = (BizImagePreviewAction) other;
        return o.b(this.action, bizImagePreviewAction.action) && o.b(this.resp, bizImagePreviewAction.resp) && o.b(this.identity, bizImagePreviewAction.identity) && o.b(this.srcCommentInfo, bizImagePreviewAction.srcCommentInfo) && o.b(this.praiseInfo, bizImagePreviewAction.praiseInfo) && o.b(this.replyInfo, bizImagePreviewAction.replyInfo);
    }

    public final String getAction() {
        return this.action;
    }

    public final BizImagePreviewActionIdentity getIdentity() {
        return this.identity;
    }

    public final BizImagePreviewActionPraiseInfo getPraiseInfo() {
        return this.praiseInfo;
    }

    public final BizImagePreviewActionReplyInfo getReplyInfo() {
        return this.replyInfo;
    }

    public final String getResp() {
        return this.resp;
    }

    public final BizImagePreviewActionSrcCommentInfo getSrcCommentInfo() {
        return this.srcCommentInfo;
    }

    public int hashCode() {
        String str = this.action;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resp;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        BizImagePreviewActionIdentity bizImagePreviewActionIdentity = this.identity;
        int iHashCode3 = (iHashCode2 + (bizImagePreviewActionIdentity == null ? 0 : bizImagePreviewActionIdentity.hashCode())) * 31;
        BizImagePreviewActionSrcCommentInfo bizImagePreviewActionSrcCommentInfo = this.srcCommentInfo;
        int iHashCode4 = (iHashCode3 + (bizImagePreviewActionSrcCommentInfo == null ? 0 : bizImagePreviewActionSrcCommentInfo.hashCode())) * 31;
        BizImagePreviewActionPraiseInfo bizImagePreviewActionPraiseInfo = this.praiseInfo;
        int iHashCode5 = (iHashCode4 + (bizImagePreviewActionPraiseInfo == null ? 0 : bizImagePreviewActionPraiseInfo.hashCode())) * 31;
        BizImagePreviewActionReplyInfo bizImagePreviewActionReplyInfo = this.replyInfo;
        return iHashCode5 + (bizImagePreviewActionReplyInfo != null ? bizImagePreviewActionReplyInfo.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[6];
        objArr[0] = this.action;
        objArr[1] = this.resp;
        BizImagePreviewActionIdentity bizImagePreviewActionIdentity = this.identity;
        objArr[2] = bizImagePreviewActionIdentity != null ? bizImagePreviewActionIdentity.toList() : null;
        BizImagePreviewActionSrcCommentInfo bizImagePreviewActionSrcCommentInfo = this.srcCommentInfo;
        objArr[3] = bizImagePreviewActionSrcCommentInfo != null ? bizImagePreviewActionSrcCommentInfo.toList() : null;
        BizImagePreviewActionPraiseInfo bizImagePreviewActionPraiseInfo = this.praiseInfo;
        objArr[4] = bizImagePreviewActionPraiseInfo != null ? bizImagePreviewActionPraiseInfo.toList() : null;
        BizImagePreviewActionReplyInfo bizImagePreviewActionReplyInfo = this.replyInfo;
        objArr[5] = bizImagePreviewActionReplyInfo != null ? bizImagePreviewActionReplyInfo.toList() : null;
        return c0.i(objArr);
    }

    public String toString() {
        return "BizImagePreviewAction(action=" + this.action + ", resp=" + this.resp + ", identity=" + this.identity + ", srcCommentInfo=" + this.srcCommentInfo + ", praiseInfo=" + this.praiseInfo + ", replyInfo=" + this.replyInfo + ')';
    }

    public BizImagePreviewAction(String str, String str2, BizImagePreviewActionIdentity bizImagePreviewActionIdentity, BizImagePreviewActionSrcCommentInfo bizImagePreviewActionSrcCommentInfo, BizImagePreviewActionPraiseInfo bizImagePreviewActionPraiseInfo, BizImagePreviewActionReplyInfo bizImagePreviewActionReplyInfo) {
        this.action = str;
        this.resp = str2;
        this.identity = bizImagePreviewActionIdentity;
        this.srcCommentInfo = bizImagePreviewActionSrcCommentInfo;
        this.praiseInfo = bizImagePreviewActionPraiseInfo;
        this.replyInfo = bizImagePreviewActionReplyInfo;
    }

    public /* synthetic */ BizImagePreviewAction(String str, String str2, BizImagePreviewActionIdentity bizImagePreviewActionIdentity, BizImagePreviewActionSrcCommentInfo bizImagePreviewActionSrcCommentInfo, BizImagePreviewActionPraiseInfo bizImagePreviewActionPraiseInfo, BizImagePreviewActionReplyInfo bizImagePreviewActionReplyInfo, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : bizImagePreviewActionIdentity, (i16 & 8) != 0 ? null : bizImagePreviewActionSrcCommentInfo, (i16 & 16) != 0 ? null : bizImagePreviewActionPraiseInfo, (i16 & 32) != 0 ? null : bizImagePreviewActionReplyInfo);
    }
}

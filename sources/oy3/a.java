package oy3;

import com.tencent.mm.plugin.sns.model.i4;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f323144d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323145e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z16, int i16) {
        super(0);
        this.f323144d = z16;
        this.f323145e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr$customSnsUploadCallback$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr$customSnsUploadCallback$1$1");
        m2.j("MicroMsg.SnsCmtImageUploadMgr", "customSnsUploadCallback >> result: " + this.f323144d + " localId: " + this.f323145e, null);
        i4 i4VarHb = l4.Hb();
        int i16 = this.f323145e;
        SnsMethodCalculate.markStartTimeMs("wrapMediaId", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr$Companion");
        String str = "sns_cmt_local_" + i16;
        SnsMethodCalculate.markEndTimeMs("wrapMediaId", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr$Companion");
        synchronized (i4VarHb) {
            SnsMethodCalculate.markStartTimeMs("notifyCommentWhenImageUploaded", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
            i4VarHb.f(str);
            SnsMethodCalculate.markEndTimeMs("notifyCommentWhenImageUploaded", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr$customSnsUploadCallback$1$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.comment.emoticon.upload.SnsCmtImageUploadMgr$customSnsUploadCallback$1$1");
        return f0Var;
    }
}

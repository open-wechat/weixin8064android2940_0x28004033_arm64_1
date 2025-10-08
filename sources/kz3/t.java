package kz3;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsReplyEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.e3;
import com.tencent.mm.sdk.platformtools.x8;
import dl.pw;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class t extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v f294756d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar) {
        super(2);
        this.f294756d = vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$register$1");
        View view = (View) obj;
        mv5 comment = (mv5) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$register$1");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(comment, "comment");
        String str = comment.f405208h;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        boolean zB = kotlin.jvm.internal.o.b(comment.f405204d, fz3.d.f234378a.k());
        v vVar = this.f294756d;
        if (zB) {
            SnsMethodCalculate.markStartTimeMs("access$clickSelfComment", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
            vVar.getClass();
            SnsMethodCalculate.markStartTimeMs("clickSelfComment", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
            nz3.p pVarC = vVar.c();
            if (pVarC == null) {
                SnsMethodCalculate.markEndTimeMs("clickSelfComment", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
            } else {
                o55.r rVar = new o55.r(vVar.b());
                kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                h0Var.f292782d = str;
                r rVar2 = new r(comment, vVar);
                q qVar = new q(h0Var, vVar, pVarC, comment, view);
                int[] iArr = new int[2];
                if (view.getTag(R.id.ohu) instanceof int[]) {
                    Object tag = view.getTag(R.id.ohu);
                    kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.IntArray");
                    iArr = (int[]) tag;
                }
                rVar.h(view, rVar2, qVar, iArr[0], iArr[1]);
                SnsMethodCalculate.markEndTimeMs("clickSelfComment", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
            }
            SnsMethodCalculate.markEndTimeMs("access$clickSelfComment", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
        } else {
            SnsMethodCalculate.markStartTimeMs("access$clickOtherComment", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
            vVar.getClass();
            SnsMethodCalculate.markStartTimeMs("clickOtherComment", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
            nz3.p pVarC2 = vVar.c();
            if (pVarC2 == null) {
                SnsMethodCalculate.markEndTimeMs("clickOtherComment", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
            } else {
                SnsReplyEvent snsReplyEvent = new SnsReplyEvent();
                pw pwVar = snsReplyEvent.f52175g;
                pwVar.f213878a = pVarC2;
                pwVar.f213879b = comment;
                pwVar.f213880c = view;
                snsReplyEvent.e();
                SnsMethodCalculate.markEndTimeMs("clickOtherComment", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
            }
            SnsMethodCalculate.markEndTimeMs("access$clickOtherComment", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
        }
        nz3.p pVarC3 = vVar.c();
        if (pVarC3 != null) {
            e3.f161263a.c(pVarC3.f1(), comment);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$register$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$register$1");
        return f0Var;
    }
}

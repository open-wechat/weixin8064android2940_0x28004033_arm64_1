package kz3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.m7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class l1 extends g {

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f294733f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f294734g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f294733f = oh5.h.a(new k1(this));
        this.f294734g = oh5.h.a(new i1(context, this));
    }

    @Override // kz3.g
    public void a(View view) throws Resources.NotFoundException {
        m7 m7Var;
        SnsMethodCalculate.markStartTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick");
        nz3.p pVarC = c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick");
            return;
        }
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick");
            return;
        }
        view.setTag(new pw3.m(view, pVarC.c1()));
        m7 m7VarN = n();
        m7VarN.getClass();
        SnsMethodCalculate.markStartTimeMs("setIsFullScreen", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        m7VarN.f159910h = true;
        SnsMethodCalculate.markEndTimeMs("setIsFullScreen", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        n().b(view, false, false);
        m7 m7VarN2 = n();
        SnsMethodCalculate.markStartTimeMs("setOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveGlobalInstance");
        if (!kotlin.jvm.internal.o.b(fz3.a.f234375a, m7VarN2) && (m7Var = fz3.a.f234375a) != null) {
            m7Var.c();
        }
        fz3.a.f234375a = m7VarN2;
        SnsMethodCalculate.markEndTimeMs("setOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveGlobalInstance");
        SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick");
    }

    public final m7 n() {
        SnsMethodCalculate.markStartTimeMs("getOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick");
        m7 m7Var = (m7) ((oh5.n) this.f294734g).getValue();
        SnsMethodCalculate.markEndTimeMs("getOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick");
        return m7Var;
    }
}

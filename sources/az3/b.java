package az3;

import android.content.DialogInterface;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI$$f;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;
import pz3.f;
import pz3.g;
import rg0.j1;
import ug0.h;
import ug0.k;

/* loaded from: classes4.dex */
public final class b implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f10469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f10470e;

    public b(SnsInfo snsInfo, d dVar) {
        this.f10469d = snsInfo;
        this.f10470e = dVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper$showRetryPostAlert$1$1");
        c cVar = c.f10471a;
        String localid = this.f10469d.getLocalid();
        o.f(localid, "getLocalid(...)");
        c.a(cVar, localid);
        d dVar = this.f10470e;
        if (dVar != null) {
            SnsCommentDetailUI$$f snsCommentDetailUI$$f = (SnsCommentDetailUI$$f) dVar;
            int i17 = SnsCommentDetailUI.C2;
            SnsCommentDetailUI snsCommentDetailUI = snsCommentDetailUI$$f.f157179a;
            snsCommentDetailUI.getClass();
            SnsMethodCalculate.markStartTimeMs("lambda$refreshSnsSecurityErrorView$4", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            snsCommentDetailUI.E7(snsCommentDetailUI$$f.f157180b);
            SnsMethodCalculate.markEndTimeMs("lambda$refreshSnsSecurityErrorView$4", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        }
        synchronized (k.f372755i) {
            j1.b().c();
            if (!k.class.isAssignableFrom(g.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new h()).a(g.class);
        }
        f fVar = (f) ((g) c1VarA).C3(f.class);
        long j16 = this.f10469d.localid;
        kt4.b bVar = kt4.b.f294019b;
        fVar.V3(j16, kt4.b.f294021d);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper$showRetryPostAlert$1$1");
    }
}

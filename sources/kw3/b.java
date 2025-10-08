package kw3;

import android.view.View;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.SnsCoverActionStruct;
import com.tencent.mm.autogen.mmdata.rpt.SnsCoverPostStruct;
import com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import mz.m;
import nz.r;

/* loaded from: classes4.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsCoverFinderPreviewUI f294388d;

    /* renamed from: e */
    public final /* synthetic */ FinderObject f294389e;

    /* renamed from: f */
    public final /* synthetic */ int f294390f;

    /* renamed from: g */
    public final /* synthetic */ int f294391g;

    /* renamed from: h */
    public final /* synthetic */ int f294392h;

    public b(SnsCoverFinderPreviewUI snsCoverFinderPreviewUI, FinderObject finderObject, int i16, int i17, int i18) {
        this.f294388d = snsCoverFinderPreviewUI;
        this.f294389e = finderObject;
        this.f294390f = i16;
        this.f294391g = i17;
        this.f294392h = i18;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI$onCreate$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/cover/edit/SnsCoverFinderPreviewUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsCoverFinderPreviewUI snsCoverFinderPreviewUI = this.f294388d;
        snsCoverFinderPreviewUI.setResult(-1, snsCoverFinderPreviewUI.getIntent());
        l0 l0Var = l0.f155111l0;
        SnsCoverPostStruct snsCoverPostStructD = l0Var.D();
        r rVar = (r) n0.c(r.class);
        FinderObject finderObject = this.f294389e;
        long id6 = finderObject.getId();
        ((m) rVar).getClass();
        snsCoverPostStructD.f57598g = snsCoverPostStructD.b("FinderFeedID", fx1.b.s(id6), true);
        SnsCoverPostStruct snsCoverPostStructD2 = l0Var.D();
        int i16 = this.f294390f;
        snsCoverPostStructD2.f57596e = i16;
        int i17 = this.f294391g;
        if (i17 != 0) {
            l0Var.D().f57595d = i17;
        } else {
            SnsMethodCalculate.markStartTimeMs("setSnsCoverPostSelectTabType", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            int i18 = this.f294392h;
            if (i18 == 1) {
                l0Var.W.f57595d = 7;
            } else if (i18 == 2) {
                l0Var.W.f57595d = 6;
            } else if (i18 == 3) {
                l0Var.W.f57595d = 4;
            } else if (i18 == 4) {
                l0Var.W.f57595d = 5;
            } else if (i18 == 5) {
                l0Var.W.f57595d = 3;
            }
            SnsMethodCalculate.markEndTimeMs("setSnsCoverPostSelectTabType", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        }
        SnsCoverActionStruct snsCoverActionStructC = l0Var.C();
        r rVar2 = (r) n0.c(r.class);
        long id7 = finderObject.getId();
        ((m) rVar2).getClass();
        snsCoverActionStructC.f57594h = snsCoverActionStructC.b("FinderFeedID", fx1.b.s(id7), true);
        l0Var.C().f57591e = i16;
        snsCoverFinderPreviewUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/cover/edit/SnsCoverFinderPreviewUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI$onCreate$2");
    }
}

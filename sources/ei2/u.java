package ei2;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.q6;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import pp2.h4;
import pp2.w9;
import q90.z4;
import r90.s4;
import tw4.t4;
import wq4.al2;
import wq4.er2;
import wq4.m52;

/* loaded from: classes9.dex */
public final class u implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f221587d;

    public u(x xVar) {
        this.f221587d = xVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        x xVar = this.f221587d;
        er2 er2Var = xVar.f221601o;
        if (er2Var == null) {
            m2.j(d05.o.TAG, "setOnMenuSelectedListener: share info is null", null);
            return;
        }
        int itemId = menuItem.getItemId();
        if (itemId == 20002) {
            bv4.m mVarC = n0.c(w9.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            w9 w9Var = (w9) mVarC;
            AppCompatActivity activity = xVar.getActivity();
            Activity context = xVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            ((f12.m2) w9Var).da(activity, er2Var, jzVar != null ? jzVar.J3() : null, "");
            return;
        }
        if (itemId != 20003) {
            return;
        }
        w9 w9Var2 = (w9) n0.c(w9.class);
        AppCompatActivity context2 = xVar.getActivity();
        Activity context3 = xVar.getContext();
        kotlin.jvm.internal.o.g(context3, "context");
        jz jzVar2 = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context3).a(jz.class) : null;
        al2 al2VarJ3 = jzVar2 != null ? jzVar2.J3() : null;
        ((f12.m2) w9Var2).getClass();
        kotlin.jvm.internal.o.g(context2, "context");
        m2.j("Finder.FinderShareManager", "shareFinderLiveThemeToSnsTimeLine: themeId=" + er2Var.f398438g + ", main_title=" + er2Var.f398435d, null);
        ((z4) ((s4) n0.c(s4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("createSnsFinderShareLiveTheme", "com.tencent.mm.feature.sns.SnsShareObjectService");
        new m52();
        SnsMethodCalculate.markEndTimeMs("createSnsFinderShareLiveTheme", "com.tencent.mm.feature.sns.SnsShareObjectService");
        m52 m52Var = new m52();
        m52Var.set(0, er2Var.f398435d);
        m52Var.set(1, er2Var.f398436e);
        m52Var.set(3, er2Var.f398438g);
        m52Var.set(2, er2Var.f398437f);
        SnsMethodCalculate.markStartTimeMs("setShareObject", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
        SnsMethodCalculate.markEndTimeMs("setShareObject", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
        Intent intent = new Intent();
        SnsMethodCalculate.markStartTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
        SnsMethodCalculate.markStartTimeMs("getShareObject", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
        SnsMethodCalculate.markEndTimeMs("getShareObject", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
        String strJ = h4.j(m52Var);
        kotlin.jvm.internal.o.f(strJ, "makeLiveThemeContent(...)");
        SnsMethodCalculate.markEndTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
        intent.putExtra("ksnsupload_finder_live_theme_xml", strJ);
        intent.putExtra("Ksnsupload_type", 40);
        intent.putExtra("need_result", true);
        if (context2 instanceof MMFragmentActivity) {
            oq4.l.x((MMFragmentActivity) context2, ".plugin.sns.ui.SnsUploadUI", intent, 1002, new q6(context2, er2Var, al2VarJ3));
        } else {
            oq4.l.u(context2, ".plugin.sns.ui.SnsUploadUI", intent, null);
        }
    }
}

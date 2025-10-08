package n35;

import android.view.View;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.pref.MoreTabFinderPreference;
import dz0.a8;
import dz0.w6;
import kotlin.jvm.internal.o;
import pp2.f5;
import pp2.i9;
import pp2.z8;
import s65.n0;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class a extends n0 {

    /* renamed from: a */
    public final /* synthetic */ MoreTabFinderPreference f308601a;

    public a(MoreTabFinderPreference moreTabFinderPreference) {
        this.f308601a = moreTabFinderPreference;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        o.g(view, "view");
        m2.j("MoreTabFinderPreference", "onViewExposed: isExposed:" + z16, null);
        if (z16) {
            MoreTabFinderPreference moreTabFinderPreference = this.f308601a;
            moreTabFinderPreference.p0(view, "view_exp");
            moreTabFinderPreference.getClass();
            z8 z8VarKe = ((w6) ((f5) bv4.n0.c(f5.class))).ke();
            kr2 kr2VarG0 = z8VarKe.G0("FinderMyTab");
            ra raVarI0 = z8VarKe.I0("FinderMyTab");
            if (kr2VarG0 == null || raVarI0 == null) {
                return;
            }
            ((a8) ((i9) bv4.n0.c(i9.class))).sa("12", raVarI0, kr2VarG0, 1, "", 0, 0, 0);
        }
    }
}

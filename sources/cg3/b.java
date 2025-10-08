package cg3;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.jvm.internal.c0;
import oh5.f0;
import tw4.u7;

/* loaded from: classes.dex */
public final class b implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ c0 f23661a;

    /* renamed from: b */
    public final /* synthetic */ o f23662b;

    /* renamed from: c */
    public final /* synthetic */ Preference f23663c;

    /* renamed from: d */
    public final /* synthetic */ boolean f23664d;

    public b(c0 c0Var, o oVar, Preference preference, boolean z16) {
        this.f23661a = c0Var;
        this.f23662b = oVar;
        this.f23663c = preference;
        this.f23664d = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f23661a.f292771d = true;
        o oVar = this.f23662b;
        r3 r3Var = oVar.f23693i;
        if (r3Var != null) {
            r3Var.dismiss();
            oVar.f23693i = null;
        }
        if (oVar.getActivity().isFinishing()) {
            m2.j("NewBizInfoSettingJsApiUIC", "activity.isFinishing", null);
        } else {
            m2.j("NewBizInfoSettingJsApiUIC", "mode: cgi result: " + fVar.f66520a + ", " + fVar.f66521b, null);
            if (fVar.f66521b != 0 || fVar.f66520a != 0) {
                u7.g(oVar.getContext(), oVar.getContext().getResources().getString(R.string.bc_));
                ((CheckBoxPreference) this.f23663c).Z(!this.f23664d);
            }
        }
        return f0.f319900a;
    }
}

package tp3;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.g0;
import com.tencent.mm.ui.base.preference.h0;
import java.util.Map;
import ph5.c1;

/* loaded from: classes9.dex */
public final class p extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f366483d;

    /* renamed from: e, reason: collision with root package name */
    public final g0 f366484e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f366485f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f366483d = oh5.h.a(new m(this, activity));
        oh5.h.a(n.f366481d);
        this.f366484e = new l(this);
        this.f366485f = oh5.h.a(new o(this));
    }

    public final String I3() {
        return (String) ((oh5.n) this.f366483d).getValue();
    }

    public final Map J3(Preference preference) {
        return c1.k(new oh5.l("page_name_kv", I3()), new oh5.l("view_name_kv", preference.f186190q), new oh5.l("switch_button_type", Integer.valueOf(preference.x())), new oh5.l("switch_status_current", preference.w()));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
        I3();
        kq1.a aVar = (kq1.a) vVar;
        if (aVar.Ca(getActivity()) <= 0) {
            aVar.Ld(getActivity(), qq1.c.SettingsUIX);
        }
        if (aVar.Fa(getActivity()) == null) {
            aVar.Rd(getActivity(), I3());
        }
        aVar.ae(getActivity(), 4, 33328);
        aVar.da(getActivity(), new j(this));
        AppCompatActivity activity = getActivity();
        MMPreference mMPreference = activity instanceof MMPreference ? (MMPreference) activity : null;
        if (mMPreference != null) {
            com.tencent.mm.ui.base.preference.r preferenceScreen = mMPreference.getPreferenceScreen();
            h0 h0Var = preferenceScreen instanceof h0 ? (h0) preferenceScreen : null;
            if (h0Var != null) {
                h0Var.a(this.f366484e);
            }
        }
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new k(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }
}

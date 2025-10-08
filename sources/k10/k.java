package k10;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.z2;
import d05.z;
import kotlin.jvm.internal.o;
import lq1.v;
import n10.j0;
import n10.k0;
import nt0.kc;
import rg0.j1;

/* loaded from: classes3.dex */
public final class k extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public int f285556d;

    /* renamed from: e, reason: collision with root package name */
    public final String f285557e;

    /* renamed from: f, reason: collision with root package name */
    public final String f285558f;

    /* renamed from: g, reason: collision with root package name */
    public final int f285559g;

    /* renamed from: h, reason: collision with root package name */
    public final int f285560h;

    /* renamed from: i, reason: collision with root package name */
    public int f285561i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f285562m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        String stringExtra = getIntent().getStringExtra("ForwardParams_ReportSessionId");
        stringExtra = stringExtra == null ? String.valueOf(hashCode()) : stringExtra;
        o.d(stringExtra);
        this.f285557e = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("ForwardParams_ReportForwardObjList");
        this.f285558f = stringExtra2 == null ? "" : stringExtra2;
        this.f285559g = getIntent().getIntExtra("ForwardParams_ReportConfirmScreenFrom", 0);
        this.f285560h = getIntent().getIntExtra("ForwardParams_ReportFromScene", 0);
        this.f285561i = 1;
        this.f285562m = oh5.h.a(new j(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        this.f285556d = 4;
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        this.f285556d = 3;
        return super.onClickDialogSpaceOnHalfScreenMode();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        if (!o.b(this.f285557e, com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196124b)) {
            com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196124b = z2.a(j1.b().j()) + kc.c();
        }
        com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196126d = this.f285559g;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter.r(getActivity(), new h(this));
        }
        kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
        aVar.Wc(getActivity());
        ((kq1.a) ((kq1.a) aVar.Ld(getActivity(), qq1.c.ForwardConfirmHalfScreen)).ae(getActivity(), 12, 32337)).da(getActivity(), new i(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        AppCompatActivity activity = getActivity();
        o.g(activity, "activity");
        if (z.f207384a.a(activity).e(j0.class) != null) {
            this.f285561i = 3;
            return;
        }
        AppCompatActivity activity2 = getActivity();
        o.g(activity2, "activity");
        if (z.f207384a.a(activity2).e(k0.class) != null) {
            this.f285561i = 2;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }
}

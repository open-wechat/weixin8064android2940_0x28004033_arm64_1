package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public final class na0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.megavideo.multitask.n f127182d;

    /* renamed from: e, reason: collision with root package name */
    public final gf5.qj f127183e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f127184f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127183e = new gf5.qj();
        oh5.h.a(ja0.f126755d);
        oh5.h.a(ka0.f126892d);
        new ConcurrentHashMap();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        if (this.f127184f) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            if (!((mr2.u) d05.z.f207384a.a(activity).a(mr2.u.class)).f306354h) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MegaVideoAddHistoryUIC", "onBackPressed: update ret=false", null);
                bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                com.tencent.mm.plugin.multitask.l0.ec((com.tencent.mm.plugin.multitask.l0) mVarC, 2, null, 0, null, 14, null);
            }
        }
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_FLOAT_BALL_INFO");
        String strJe = ((fk2.f3) bv4.n0.c(fk2.f3.class)).je();
        if (byteArrayExtra != null) {
            this.f127184f = true;
            try {
                this.f127183e.parseFrom(byteArrayExtra);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MegaVideoAddHistoryUIC", "onCreateAfter", th6);
            }
        }
        Activity context = getContext();
        Activity context2 = getContext();
        View decorView = getContext().getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        com.tencent.mm.plugin.finder.megavideo.multitask.n nVar = new com.tencent.mm.plugin.finder.megavideo.multitask.n(context, new com.tencent.mm.plugin.finder.megavideo.multitask.o(context2, null, decorView));
        this.f127182d = nVar;
        nVar.y(25, strJe);
        com.tencent.mm.plugin.finder.megavideo.multitask.n nVar2 = this.f127182d;
        if (nVar2 == null) {
            kotlin.jvm.internal.o.o("multiTaskHelper");
            throw null;
        }
        nVar2.f13446s = false;
        if (this.f127184f) {
            if (nVar2 != null) {
                nVar2.f113949y = new la0(this);
                return;
            } else {
                kotlin.jvm.internal.o.o("multiTaskHelper");
                throw null;
            }
        }
        if (nVar2 != null) {
            nVar2.f113950z = new ma0(this);
        } else {
            kotlin.jvm.internal.o.o("multiTaskHelper");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        com.tencent.mm.plugin.finder.megavideo.multitask.n nVar = this.f127182d;
        if (nVar != null) {
            nVar.A();
        } else {
            kotlin.jvm.internal.o.o("multiTaskHelper");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        com.tencent.mm.plugin.finder.megavideo.multitask.n nVar = this.f127182d;
        if (nVar != null) {
            nVar.z();
        } else {
            kotlin.jvm.internal.o.o("multiTaskHelper");
            throw null;
        }
    }
}

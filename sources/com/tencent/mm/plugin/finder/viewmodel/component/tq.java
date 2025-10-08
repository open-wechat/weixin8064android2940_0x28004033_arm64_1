package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class tq extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public boolean f127938d;

    /* renamed from: e, reason: collision with root package name */
    public final to2.c0 f127939e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f127939e = (to2.c0) c1VarA;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LocationUIC", "[onActivityResult] requestCode=" + i16 + " resultCode=" + i17, null);
        to2.c0 c0Var = this.f127939e;
        if (i16 == 563) {
            b32.i1.Y2(c0Var, false, null, 2, null);
        } else {
            if (i16 != 564) {
                return;
            }
            this.f127938d = c0Var.A3();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        to2.c0 c0Var = this.f127939e;
        boolean zA3 = c0Var.A3();
        this.f127938d = zA3;
        if (zA3) {
            b32.i1.Y2(c0Var, false, null, 2, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f127938d) {
            return;
        }
        to2.c0 c0Var = this.f127939e;
        boolean zA3 = c0Var.A3();
        this.f127938d = zA3;
        if (zA3) {
            b32.i1.Y2(c0Var, false, null, 2, null);
        }
    }
}

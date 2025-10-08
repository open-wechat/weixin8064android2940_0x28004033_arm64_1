package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

/* loaded from: classes2.dex */
public final class l extends com.tencent.mm.plugin.finder.profile.uic.a6 {

    /* renamed from: e, reason: collision with root package name */
    public final String f126952e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f126953f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f126954g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126952e = "FinderAccountLogOutUIC";
        this.f126953f = oh5.h.a(new k(this));
        this.f126954g = oh5.h.a(new i(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f126952e, "FinderAccountLogOutUIC [onCreate]", null);
        ((TextView) ((oh5.n) this.f126954g).getValue()).setOnClickListener(new j(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126952e = "FinderAccountLogOutUIC";
        this.f126953f = oh5.h.a(new k(this));
        this.f126954g = oh5.h.a(new i(this));
    }
}

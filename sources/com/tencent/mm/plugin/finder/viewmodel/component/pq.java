package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes3.dex */
public final class pq extends UIComponent {

    /* renamed from: d */
    public final AppCompatActivity f127441d;

    /* renamed from: e */
    public final oq f127442e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq(AppCompatActivity act) {
        super(act);
        kotlin.jvm.internal.o.g(act, "act");
        this.f127441d = act;
        this.f127442e = new oq(this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNotificationUIC", "onCreate: ", null);
        com.tencent.mm.app.x.INSTANCE.a(this.f127442e);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNotificationUIC", "onDestroy: ", null);
        com.tencent.mm.app.x.INSTANCE.p(this.f127442e);
    }
}

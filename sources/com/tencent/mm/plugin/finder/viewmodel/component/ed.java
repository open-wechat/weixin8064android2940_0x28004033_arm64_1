package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class ed extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f126227d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f126228e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126227d = oh5.h.a(new dd(activity));
        this.f126228e = oh5.h.a(new cd(activity));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        oh5.g gVar = this.f126227d;
        if (((FinderLikeDrawer) ((oh5.n) gVar).getValue()) == null) {
            return false;
        }
        FinderLikeDrawer finderLikeDrawer = (FinderLikeDrawer) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.d(finderLikeDrawer);
        if (!finderLikeDrawer.q()) {
            return false;
        }
        FinderLikeDrawer finderLikeDrawer2 = (FinderLikeDrawer) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.d(finderLikeDrawer2);
        finderLikeDrawer2.u();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }
}

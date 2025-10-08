package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class m6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHomeAffinityUI f121812d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f121813e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(FinderHomeAffinityUI finderHomeAffinityUI, int i16) {
        super(0);
        this.f121812d = finderHomeAffinityUI;
        this.f121813e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = FinderHomeAnimUI.f120902f;
        int i16 = FinderHomeAffinityUI.A;
        FinderHomeAffinityUI finderHomeAffinityUI = this.f121812d;
        View contentView = finderHomeAffinityUI.getContentView();
        kotlin.jvm.internal.o.f(contentView, "access$getContentView(...)");
        FinderHomeAnimUI.f120902f = com.tencent.mm.sdk.platformtools.x.W(contentView);
        FinderHomeAffinityUI finderHomeAffinityUI2 = this.f121812d;
        Intent intent = new Intent(finderHomeAffinityUI, (Class<?>) FinderHomeAnimUI.class);
        intent.addFlags(268435456);
        intent.putExtra("KEY_ROUTER_LAUNCHER", this.f121813e);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(finderHomeAffinityUI2, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderHomeAffinityUI$routeToSnapshotUI$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finderHomeAffinityUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(finderHomeAffinityUI2, "com/tencent/mm/plugin/finder/ui/FinderHomeAffinityUI$routeToSnapshotUI$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finderHomeAffinityUI.overridePendingTransition(0, 0);
        return oh5.f0.f319900a;
    }
}

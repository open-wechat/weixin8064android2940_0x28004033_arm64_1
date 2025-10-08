package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.UUID;

/* loaded from: classes2.dex */
public final class dh implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedDetailUI f121392d;

    public dh(FinderShareFeedDetailUI finderShareFeedDetailUI) {
        this.f121392d = finderShareFeedDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderShareFeedDetailUI$onResume$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fk2.p1.f230543a.d();
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "reset timeline auto refresh time", null);
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Fd(string, "Enter");
        Intent intent = new Intent();
        intent.putExtra("key_context_id", string);
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.na.s1((dz0.na) mVarC, this.f121392d, intent, 1, false, 8, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderShareFeedDetailUI$onResume$1$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

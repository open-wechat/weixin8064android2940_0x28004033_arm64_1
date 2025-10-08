package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class dk implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f116710d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f116711e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ il f116712f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f116713g;

    public dk(View view, RecyclerView recyclerView, il ilVar, int i16) {
        this.f116710d = view;
        this.f116711e = recyclerView;
        this.f116712f = ilVar;
        this.f116713g = i16;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f116710d.getViewTreeObserver().removeOnPreDrawListener(this);
        RecyclerView recyclerView = this.f116711e;
        il ilVar = this.f116712f;
        int size = (ilVar.B3().size() - this.f116713g) + 1 + 6;
        int size2 = ilVar.B3().size();
        if (size > size2) {
            size = size2;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(size));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUnlimitedFlowUIC$actionCallback$1$onItemRangeChanged$lambda$1$$inlined$doOnPreDraw$1", "onPreDraw", "()Z", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUnlimitedFlowUIC$actionCallback$1$onItemRangeChanged$lambda$1$$inlined$doOnPreDraw$1", "onPreDraw", "()Z", "Undefined", "scrollToPosition", "(I)V");
        return true;
    }
}

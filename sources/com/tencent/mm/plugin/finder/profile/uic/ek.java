package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class ek implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f116739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f116740e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ il f116741f;

    public ek(View view, RecyclerView recyclerView, il ilVar) {
        this.f116739d = view;
        this.f116740e = recyclerView;
        this.f116741f = ilVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f116739d.getViewTreeObserver().removeOnPreDrawListener(this);
        RecyclerView recyclerView = this.f116740e;
        il ilVar = this.f116741f;
        Iterator it = ilVar.B3().iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((sf2.j5) it.next()).getItemId() == ilVar.f116952v) {
                break;
            }
            i16++;
        }
        int size = ilVar.B3().size();
        if (i16 > size) {
            i16 = size;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUnlimitedFlowUIC$actionCallback$1$onItemRangeChanged$lambda$5$$inlined$doOnPreDraw$1", "onPreDraw", "()Z", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileUnlimitedFlowUIC$actionCallback$1$onItemRangeChanged$lambda$5$$inlined$doOnPreDraw$1", "onPreDraw", "()Z", "Undefined", "scrollToPosition", "(I)V");
        return true;
    }
}

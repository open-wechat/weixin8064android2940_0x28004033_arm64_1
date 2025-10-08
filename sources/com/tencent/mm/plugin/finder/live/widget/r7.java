package com.tencent.mm.plugin.finder.live.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class r7 extends androidx.recyclerview.widget.z0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u7 f113012c;

    public r7(u7 u7Var) {
        this.f113012c = u7Var;
    }

    @Override // androidx.recyclerview.widget.z0
    public void a(RecyclerView recyclerView, androidx.recyclerview.widget.h3 viewHolder) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        super.a(recyclerView, viewHolder);
        md2.k4.f304092a.M2(this.f113012c.f113292J, "clearView pos:" + viewHolder.getAdapterPosition());
    }

    @Override // androidx.recyclerview.widget.z0
    public int c(RecyclerView p06, androidx.recyclerview.widget.h3 p16) {
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        if (this.f113012c.Q()) {
            return 0;
        }
        return androidx.recyclerview.widget.z0.g(3, 0);
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean e() {
        return false;
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean i(RecyclerView recyclerView, androidx.recyclerview.widget.h3 source, androidx.recyclerview.widget.h3 target) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(target, "target");
        u7 u7Var = this.f113012c;
        if (!u7Var.Q()) {
            int adapterPosition = source.getAdapterPosition();
            int adapterPosition2 = target.getAdapterPosition();
            md2.k4.f304092a.M2(u7Var.f113292J, "onMove from:" + adapterPosition + " - to:" + adapterPosition2);
            od2.j1 j1Var = u7Var.S;
            ArrayList arrayList = j1Var.f318284f;
            qb2.ee eeVar = (qb2.ee) ph5.n0.Y(arrayList, adapterPosition);
            boolean z16 = false;
            if (eeVar != null && eeVar.a()) {
                qb2.ee eeVar2 = (qb2.ee) ph5.n0.Y(arrayList, adapterPosition2);
                if (eeVar2 != null && eeVar2.a()) {
                    try {
                        Collections.swap(arrayList, adapterPosition, adapterPosition2);
                    } catch (Exception e16) {
                        j42.c.a(e16, j1Var.f318283e + ",movesongItem:");
                    }
                    z16 = true;
                }
            }
            if (z16) {
                u7Var.S.notifyItemMoved(adapterPosition, adapterPosition2);
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.z0
    public void l(androidx.recyclerview.widget.h3 p06, int i16) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }
}

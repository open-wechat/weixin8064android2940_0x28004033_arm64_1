package com.tencent.mm.plugin.mv.ui.shake;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import da3.h1;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f142107a;

    /* renamed from: b, reason: collision with root package name */
    public final View f142108b;

    /* renamed from: c, reason: collision with root package name */
    public final int f142109c;

    /* renamed from: d, reason: collision with root package name */
    public final int f142110d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f142111e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f142112f;

    /* renamed from: g, reason: collision with root package name */
    public h1 f142113g;

    /* renamed from: h, reason: collision with root package name */
    public int f142114h;

    /* renamed from: i, reason: collision with root package name */
    public final v f142115i;

    /* renamed from: j, reason: collision with root package name */
    public final z f142116j;

    public a0(Context context, View rootView, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f142107a = context;
        this.f142108b = rootView;
        this.f142109c = i16;
        this.f142110d = i17;
        this.f142111e = oh5.h.a(new w(this));
        this.f142112f = new ArrayList();
        this.f142114h = -1;
        this.f142115i = new v();
        this.f142116j = new z(this);
    }

    public static final void a(a0 a0Var, int i16) {
        LinearLayoutManager linearLayoutManager;
        int iA = a0Var.f142114h;
        h1 h1Var = a0Var.f142113g;
        if (h1Var != null) {
            iA = h1Var.a(i16);
        }
        if (iA != a0Var.f142114h && iA >= 0 && (linearLayoutManager = (LinearLayoutManager) a0Var.b().getLayoutManager()) != null) {
            int iW = linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            a0Var.b().e1();
            if (a0Var.b().getLayoutManager() instanceof MusicBlackLyricLayoutManager) {
                c2 adapter = a0Var.b().getAdapter();
                t tVar = adapter instanceof t ? (t) adapter : null;
                if (tVar != null && tVar.f142148e == 1) {
                    tVar.f142150g = iA;
                    tVar.notifyItemChanged(iA);
                    tVar.notifyItemChanged(iA - 1);
                }
            }
            if (iA <= iY + 1 && iW - 1 <= iA) {
                RecyclerView recyclerViewB = a0Var.b();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iA));
                Collections.reverse(arrayList);
                ie0.a.d(recyclerViewB, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/shake/MusicShakeLyricManager", "setCurrentTime", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
                recyclerViewB.b1(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(recyclerViewB, "com/tencent/mm/plugin/mv/ui/shake/MusicShakeLyricManager", "setCurrentTime", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            } else {
                RecyclerView recyclerViewB2 = a0Var.b();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(iA));
                Collections.reverse(arrayList2);
                ie0.a.d(recyclerViewB2, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/shake/MusicShakeLyricManager", "setCurrentTime", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                recyclerViewB2.Z0(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(recyclerViewB2, "com/tencent/mm/plugin/mv/ui/shake/MusicShakeLyricManager", "setCurrentTime", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
        a0Var.f142114h = iA;
    }

    public final RecyclerView b() {
        return (RecyclerView) ((oh5.n) this.f142111e).getValue();
    }
}

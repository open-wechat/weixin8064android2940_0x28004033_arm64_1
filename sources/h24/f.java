package h24;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.GregorianCalendar;

/* loaded from: classes4.dex */
public final class f extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final String f258541d = "loadingMore";

    /* renamed from: e, reason: collision with root package name */
    public final String f258542e = "favorite";

    /* renamed from: f, reason: collision with root package name */
    public final int f258543f = 1;

    /* renamed from: g, reason: collision with root package name */
    public final int f258544g = 2;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f258545h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final int f258546i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f258547m;

    /* renamed from: n, reason: collision with root package name */
    public int f258548n;

    /* renamed from: o, reason: collision with root package name */
    public di5.l f258549o;

    /* renamed from: p, reason: collision with root package name */
    public di5.a f258550p;

    public f() {
        new ArrayList();
        u14.a aVar = u14.b.f368961a;
        this.f258546i = new GregorianCalendar().get(1);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f258545h.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        ArrayList arrayList = this.f258545h;
        if (x8.D0(((h) arrayList.get(i16)).f258551a, this.f258541d)) {
            return this.f258543f;
        }
        if (x8.D0(((h) arrayList.get(i16)).f258551a, this.f258542e)) {
            return this.f258544g;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        e holder = (e) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.h(i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        h3 dVar;
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == this.f258543f) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f45537cw3, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            dVar = new c(this, viewInflate);
        } else if (i16 == this.f258544g) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.f45535cw1, parent, false);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            dVar = new b(this, viewInflate2);
        } else {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.f45536cw2, parent, false);
            kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
            dVar = new d(this, viewInflate3);
        }
        if (dVar instanceof d) {
            ((d) dVar).f258537f.N(new g());
        }
        return dVar;
    }
}

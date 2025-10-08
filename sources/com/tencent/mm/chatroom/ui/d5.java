package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.List;

/* loaded from: classes7.dex */
public final class d5 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f61192d;

    /* renamed from: e, reason: collision with root package name */
    public final List f61193e;

    /* renamed from: f, reason: collision with root package name */
    public Float f61194f;

    /* renamed from: g, reason: collision with root package name */
    public Float f61195g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f61196h;

    /* renamed from: i, reason: collision with root package name */
    public final View.OnTouchListener f61197i;

    /* renamed from: m, reason: collision with root package name */
    public final View.OnLongClickListener f61198m;

    /* renamed from: n, reason: collision with root package name */
    public final x4 f61199n;

    public d5(RecyclerView recyclerView, List items) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(items, "items");
        this.f61192d = recyclerView;
        this.f61193e = items;
        Float fValueOf = Float.valueOf(0.0f);
        this.f61194f = fValueOf;
        this.f61195g = fValueOf;
        this.f61196h = oh5.h.a(new y4(this));
        this.f61197i = new c5(this);
        this.f61198m = new b5(this);
        this.f61199n = new x4(this);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f61193e.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0335  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r39, int r40) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.chatroom.ui.d5.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.f44498s6, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new q5(viewInflate, this.f61199n, this.f61198m, this.f61197i);
    }
}

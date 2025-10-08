package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.widget.BaseAdapter;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public abstract class d extends BaseAdapter {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f132911i = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Context f132912d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f132913e;

    /* renamed from: f, reason: collision with root package name */
    public rj.j f132914f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f132915g = new com.tencent.mm.sdk.platformtools.e4(new b(this), false);

    /* renamed from: h, reason: collision with root package name */
    public final ht4.o0 f132916h;

    public d(Context context) {
        c cVar = new c(this);
        this.f132916h = cVar;
        this.f132912d = context;
        this.f132913e = new LinkedList();
        this.f132914f = new mn0.h(20, getClass());
        ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).getClass();
        qd3.p.sa().add(cVar);
    }

    public void a(LinkedList linkedList) {
        if (linkedList == null) {
            return;
        }
        this.f132913e.addAll(linkedList);
        super.notifyDataSetChanged();
    }

    public void c(LinkedList linkedList) {
        if (linkedList == null) {
            return;
        }
        this.f132913e = linkedList;
        super.notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f132913e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f132913e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }
}

package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class f6 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public List f138259d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final Context f138260e;

    /* renamed from: f, reason: collision with root package name */
    public final LayoutInflater f138261f;

    public f6(Context context) {
        this.f138260e = context;
        this.f138261f = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.tencent.mm.plugin.luckymoney.model.b4 getItem(int i16) {
        return (com.tencent.mm.plugin.luckymoney.model.b4) this.f138259d.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f138259d.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }
}

package com.tencent.mm.plugin.fav.ui.adapter;

import android.widget.AdapterView;
import android.widget.BaseAdapter;
import java.util.Set;
import vz1.p3;

/* loaded from: classes13.dex */
public abstract class b extends BaseAdapter implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public long f94908d;

    /* renamed from: e, reason: collision with root package name */
    public int f94909e;

    /* renamed from: f, reason: collision with root package name */
    public Set f94910f;

    /* renamed from: g, reason: collision with root package name */
    public p3 f94911g;

    /* renamed from: h, reason: collision with root package name */
    public a f94912h;

    public abstract void a();

    public abstract void c();

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public abstract boolean isEmpty();
}

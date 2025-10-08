package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.List;
import wq4.gx0;

/* loaded from: classes.dex */
public final class e extends BaseAdapter {

    /* renamed from: d */
    public final String f121397d;

    /* renamed from: e */
    public final Activity f121398e;

    /* renamed from: f */
    public final ArrayList f121399f;

    /* renamed from: g */
    public di5.p f121400g;

    /* renamed from: h */
    public di5.p f121401h;

    public e(Activity context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f121397d = "Finder.FansListAdapter";
        this.f121398e = context;
        this.f121399f = new ArrayList();
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public gx0 getItem(int i16) {
        Object obj = this.f121399f.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (gx0) obj;
    }

    public final void c(List contacts) {
        kotlin.jvm.internal.o.g(contacts, "contacts");
        ArrayList arrayList = this.f121399f;
        arrayList.clear();
        arrayList.addAll(contacts);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f121399f.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x01ec  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r27, android.view.View r28, android.view.ViewGroup r29) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.e.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}

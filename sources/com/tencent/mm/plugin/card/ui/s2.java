package com.tencent.mm.plugin.card.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.mm.plugin.card.model.CardInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class s2 extends BaseAdapter implements r4 {

    /* renamed from: d, reason: collision with root package name */
    public cm1.k f89776d;

    /* renamed from: e, reason: collision with root package name */
    public final List f89777e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final List f89778f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public Context f89779g;

    public s2(Context context) {
        this.f89776d = new l4(context, this);
        this.f89779g = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f89777e).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (CardInfo) ((ArrayList) this.f89777e).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        CardInfo cardInfo = (CardInfo) ((ArrayList) this.f89777e).get(i16);
        cardInfo.getClass();
        View viewA = ((l4) this.f89776d).a(i16, view, viewGroup, cardInfo);
        ((l4) this.f89776d).b(viewA, 8);
        return viewA;
    }
}

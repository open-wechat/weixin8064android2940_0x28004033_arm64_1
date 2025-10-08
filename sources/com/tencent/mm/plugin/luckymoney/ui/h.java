package com.tencent.mm.plugin.luckymoney.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class h extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyAutoScrollItem f138337d;

    public h(LuckyMoneyAutoScrollItem luckyMoneyAutoScrollItem, f fVar) {
        this.f138337d = luckyMoneyAutoScrollItem;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return 2147483646;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return Integer.valueOf(i16 % 10);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        g gVar;
        if (view == null || view.getTag() == null) {
            view = LayoutInflater.from(this.f138337d.f137259d).inflate(R.layout.bty, (ViewGroup) null);
            gVar = new g(this);
            gVar.f138294a = (ImageView) view.findViewById(R.id.o4m);
            view.setTag(gVar);
        } else {
            gVar = (g) view.getTag();
        }
        gVar.f138294a.setImageResource(((Integer) LuckyMoneyAutoScrollItem.f137258m.get(i16 % 10)).intValue());
        return view;
    }
}

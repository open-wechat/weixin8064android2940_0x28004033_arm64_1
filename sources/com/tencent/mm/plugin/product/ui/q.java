package com.tencent.mm.plugin.product.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes6.dex */
public class q extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f144526d;

    /* renamed from: e, reason: collision with root package name */
    public final int f144527e;

    /* renamed from: f, reason: collision with root package name */
    public List f144528f;

    /* renamed from: g, reason: collision with root package name */
    public int f144529g = -1;

    public q(Context context, int i16) {
        this.f144526d = context;
        this.f144527e = i16;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f144528f;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = View.inflate(this.f144526d, R.layout.f45314c05, null);
            r rVar = new r();
            rVar.f144533a = (TextView) view.findViewById(R.id.o3b);
            rVar.f144534b = (CheckBox) view.findViewById(R.id.bs7);
            rVar.f144535c = (RadioButton) view.findViewById(R.id.lhs);
            view.setTag(rVar);
        }
        r rVar2 = (r) view.getTag();
        rVar2.f144533a.setText((CharSequence) this.f144528f.get(i16));
        int i17 = this.f144527e;
        if (i17 == 1) {
            rVar2.f144534b.setVisibility(8);
            rVar2.f144535c.setVisibility(0);
            rVar2.f144535c.setChecked(i16 == this.f144529g);
        } else if (i17 != 2) {
            rVar2.f144534b.setVisibility(8);
            rVar2.f144535c.setVisibility(8);
        } else {
            rVar2.f144534b.setVisibility(0);
            rVar2.f144535c.setVisibility(8);
            rVar2.f144534b.setChecked(i16 == this.f144529g);
        }
        return view;
    }
}

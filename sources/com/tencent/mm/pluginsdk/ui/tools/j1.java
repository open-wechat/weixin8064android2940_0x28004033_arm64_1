package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class j1 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f181276d;

    public j1(Context context) {
        this.f181276d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return 2;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return Integer.valueOf(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        k1 k1Var;
        if (view == null || view.getTag() == null) {
            view = LayoutInflater.from(this.f181276d).inflate(R.layout.bav, (ViewGroup) null);
            k1Var = new k1(view);
            view.setTag(k1Var);
        } else {
            k1Var = (k1) view.getTag();
        }
        if (i16 == 0) {
            k1Var.f181292a.setText(R.string.ceq);
        } else if (i16 != 1) {
            k1Var.f181292a.setText(R.string.f46357tj);
        } else {
            k1Var.f181292a.setText(R.string.cer);
        }
        return view;
    }
}

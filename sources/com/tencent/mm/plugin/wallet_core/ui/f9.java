package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class f9 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f170243d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f170244e;

    /* renamed from: f, reason: collision with root package name */
    public rf4.j1 f170245f = null;

    public f9(Context context, ArrayList arrayList) {
        this.f170244e = context;
        this.f170243d = arrayList;
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public rf4.j1 getItem(int i16) {
        if (this.f170243d == null || getCount() <= i16) {
            return null;
        }
        return (rf4.j1) this.f170243d.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList = this.f170243d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        e9 e9Var;
        if (view == null) {
            view = View.inflate(this.f170244e, R.layout.d8k, null);
            e9Var = new e9(this, null);
            e9Var.f170224a = (TextView) view.findViewById(R.id.obc);
            e9Var.f170225b = (ImageView) view.findViewById(R.id.mki);
            view.setTag(e9Var);
        } else {
            e9Var = (e9) view.getTag();
        }
        rf4.j1 item = getItem(i16);
        if (item != null) {
            e9Var.f170224a.setText(item.field_wallet_name);
            if (item.field_wallet_selected == 1) {
                this.f170245f = item;
                e9Var.f170225b.setImageResource(R.raw.radio_on);
            } else {
                e9Var.f170225b.setImageResource(R.raw.radio_off);
            }
        }
        return view;
    }
}

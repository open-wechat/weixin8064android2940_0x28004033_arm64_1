package com.tencent.mm.ui.widget.picker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashMap;
import tw4.h4;

/* loaded from: classes10.dex */
public class m0 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f198889d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f198890e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f198891f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o0 f198892g;

    public m0(o0 o0Var, Context context) {
        this.f198892g = o0Var;
        this.f198889d = context;
    }

    public ArrayList a() {
        if (this.f198890e == null) {
            return null;
        }
        this.f198891f = new ArrayList();
        for (int i16 = 0; i16 < getCount(); i16++) {
            if (((Boolean) this.f198890e.get(Integer.valueOf(i16))).booleanValue()) {
                this.f198891f.add(Integer.valueOf(i16));
            }
        }
        return this.f198891f;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f198892g.f198913l.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return ((ArrayList) this.f198892g.f198913l.f367632d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        l0 l0Var;
        o0 o0Var = this.f198892g;
        h4 h4Var = (h4) ((ArrayList) o0Var.f198913l.f367632d).get(i16);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f198889d);
        if (view == null) {
            view = layoutInflaterFrom.inflate(R.layout.byr, (ViewGroup) null);
            l0Var = new l0(this);
            l0Var.f198887d = (LinearLayout) view.findViewById(R.id.hic);
            l0Var.f198886c = (CheckBox) view.findViewById(R.id.hha);
            l0Var.f198884a = (TextView) view.findViewById(R.id.hjn);
            l0Var.f198885b = (TextView) view.findViewById(R.id.hhg);
            view.setTag(l0Var);
        } else {
            l0Var = (l0) view.getTag();
        }
        l0Var.f198884a.setText(h4Var.getTitle());
        l0Var.f198887d.setOnClickListener(new k0(this, i16, h4Var));
        if (l0Var.f198885b != null) {
            CharSequence charSequence = h4Var.f367660p;
            if (charSequence == null || charSequence.length() <= 0) {
                l0Var.f198885b.setVisibility(8);
            } else {
                l0Var.f198885b.setVisibility(0);
                l0Var.f198885b.setText(h4Var.f367660p);
            }
        }
        if (h4Var.f367662r) {
            l0Var.f198884a.setTextColor(o0Var.f198904c.getResources().getColor(R.color.f35566fj));
            l0Var.f198885b.setTextColor(o0Var.f198904c.getResources().getColor(R.color.f35566fj));
            l0Var.f198886c.setChecked(((Boolean) this.f198890e.get(Integer.valueOf(i16))).booleanValue());
            l0Var.f198886c.setEnabled(false);
        } else {
            l0Var.f198884a.setTextColor(o0Var.f198904c.getResources().getColor(R.color.f35565fi));
            l0Var.f198885b.setTextColor(o0Var.f198904c.getResources().getColor(R.color.f35567fk));
            l0Var.f198886c.setChecked(((Boolean) this.f198890e.get(Integer.valueOf(i16))).booleanValue());
            l0Var.f198886c.setEnabled(true);
        }
        return view;
    }
}

package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class i extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f186235d;

    /* renamed from: e, reason: collision with root package name */
    public final int f186236e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence[] f186237f;

    /* renamed from: g, reason: collision with root package name */
    public CharSequence[] f186238g;

    /* renamed from: h, reason: collision with root package name */
    public String f186239h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f186240i = new HashMap();

    public i(Context context, int i16) {
        this.f186235d = context;
        this.f186236e = i16;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f186238g.length;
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
            view = ad.b(this.f186235d).inflate(R.layout.f45314c05, (ViewGroup) null);
            h hVar = new h();
            hVar.f186212a = (TextView) view.findViewById(R.id.o3b);
            hVar.f186213b = (CheckBox) view.findViewById(R.id.bs7);
            hVar.f186214c = (RadioButton) view.findViewById(R.id.lhs);
            view.setTag(hVar);
        }
        h hVar2 = (h) view.getTag();
        hVar2.f186212a.setText(this.f186237f[i16]);
        int i17 = this.f186236e;
        if (i17 == 1) {
            hVar2.f186213b.setVisibility(8);
            hVar2.f186214c.setVisibility(0);
            hVar2.f186214c.setChecked(this.f186238g[i16].equals(this.f186239h));
        } else if (i17 != 2) {
            hVar2.f186213b.setVisibility(8);
            hVar2.f186214c.setVisibility(8);
        } else {
            hVar2.f186213b.setVisibility(0);
            hVar2.f186214c.setVisibility(8);
            hVar2.f186213b.setChecked(this.f186238g[i16].equals(this.f186239h));
        }
        return view;
    }
}

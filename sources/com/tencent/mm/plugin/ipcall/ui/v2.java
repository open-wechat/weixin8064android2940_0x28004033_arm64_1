package com.tencent.mm.plugin.ipcall.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import wq4.ks6;

/* loaded from: classes7.dex */
public class v2 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public List f134566d = null;

    /* renamed from: e, reason: collision with root package name */
    public final IPCallMyGiftCardUI f134567e;

    public v2(IPCallMyGiftCardUI iPCallMyGiftCardUI) {
        this.f134567e = null;
        nh5.a.g(null, iPCallMyGiftCardUI != null);
        this.f134567e = iPCallMyGiftCardUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f134566d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        List list = this.f134566d;
        if (list != null) {
            return list.get(i16);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        u2 u2Var;
        if (view == null) {
            view = ((LayoutInflater) this.f134567e.getSystemService("layout_inflater")).inflate(R.layout.f45232bm2, viewGroup, false);
            u2Var = new u2(this, null);
            u2Var.f134544a = (TextView) view.findViewById(R.id.ckd);
            u2Var.f134545b = (TextView) view.findViewById(R.id.cqh);
            u2Var.f134546c = (TextView) view.findViewById(R.id.dki);
            u2Var.f134547d = (CdnImageView) view.findViewById(R.id.gyk);
            u2Var.f134548e = (ImageView) view.findViewById(R.id.cro);
            view.setTag(u2Var);
        } else {
            u2Var = (u2) view.getTag();
        }
        ks6 ks6Var = (ks6) getItem(i16);
        if (ks6Var == null) {
            return view;
        }
        if (x8.K0(ks6Var.f403427h)) {
            u2Var.f134544a.setVisibility(0);
            u2Var.f134545b.setVisibility(0);
            u2Var.f134546c.setVisibility(8);
            u2Var.f134544a.setText(ks6Var.f403423d);
            u2Var.f134545b.setText(ks6Var.f403424e);
        } else {
            u2Var.f134544a.setVisibility(8);
            u2Var.f134545b.setVisibility(8);
            u2Var.f134546c.setVisibility(0);
            u2Var.f134546c.setText(ks6Var.f403427h);
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(u2Var.f134548e, "", 0.5f);
        if (x8.K0(ks6Var.f403426g)) {
            u2Var.f134548e.setVisibility(0);
            u2Var.f134547d.setVisibility(4);
        } else {
            u2Var.f134547d.setVisibility(0);
            u2Var.f134547d.setUrl(ks6Var.f403426g);
            u2Var.f134548e.setVisibility(4);
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }
}

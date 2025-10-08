package com.tencent.mm.plugin.ipcall.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import java.util.List;
import wq4.ms6;

/* loaded from: classes7.dex */
public class f3 extends BaseAdapter {

    /* renamed from: d */
    public List f134350d = null;

    /* renamed from: e */
    public final IPCallPackageUI f134351e;

    public f3(IPCallPackageUI iPCallPackageUI) {
        this.f134351e = null;
        this.f134351e = iPCallPackageUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f134350d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        List list = this.f134350d;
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
        e3 e3Var;
        if (view == null) {
            view = ((LayoutInflater) this.f134351e.getSystemService("layout_inflater")).inflate(R.layout.bm4, viewGroup, false);
            e3Var = new e3(this, null);
            e3Var.f134318a = (CdnImageView) view.findViewById(R.id.knp);
            e3Var.f134319b = (TextView) view.findViewById(R.id.knt);
            e3Var.f134320c = (TextView) view.findViewById(R.id.knu);
            e3Var.f134321d = (TextView) view.findViewById(R.id.knk);
            e3Var.f134322e = (TextView) view.findViewById(R.id.knl);
            e3Var.f134323f = (Button) view.findViewById(R.id.knj);
            view.setTag(e3Var);
        } else {
            e3Var = (e3) view.getTag();
        }
        ms6 ms6Var = (ms6) getItem(i16);
        if (ms6Var == null) {
            return view;
        }
        e3Var.f134319b.setText(ms6Var.f405128d);
        e3Var.f134320c.setText(ms6Var.f405129e);
        e3Var.f134322e.setText(ms6Var.f405131g);
        e3Var.f134321d.setText(ms6Var.f405130f);
        e3Var.f134318a.setVisibility(0);
        e3Var.f134318a.setUrl(ms6Var.f405132h);
        if (ms6Var.f405133i == 0) {
            e3Var.f134323f.setEnabled(true);
        } else {
            e3Var.f134323f.setEnabled(false);
        }
        e3Var.f134323f.setTag(Integer.valueOf(i16));
        e3Var.f134323f.setOnClickListener(new d3(this));
        return view;
    }
}

package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import java.util.List;
import wq4.ne6;

/* loaded from: classes8.dex */
public class o3 extends BaseAdapter {

    /* renamed from: d */
    public final Context f169030d;

    /* renamed from: e */
    public List f169031e;

    public o3(Context context) {
        this.f169030d = context;
    }

    public void a(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "swipe: %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f169031e.add(i17, (ne6) this.f169031e.remove(i16));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f169031e;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        List list = this.f169031e;
        if (list == null) {
            return null;
        }
        return (ne6) list.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Throwable {
        if (view == null) {
            view = LayoutInflater.from(this.f169030d).inflate(R.layout.d6a, viewGroup, false);
            view.setTag(new p3(view));
        }
        List list = this.f169031e;
        ne6 ne6Var = list == null ? null : (ne6) list.get(i16);
        p3 p3Var = (p3) view.getTag();
        CdnImageView cdnImageView = p3Var.f169041b;
        cdnImageView.setImageBitmap(null);
        cdnImageView.b(ne6Var.f405617e, 0, 0, R.drawable.b84);
        p3Var.f169042c.setText(ne6Var.f405618f);
        return view;
    }
}

package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class q2 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f133272d;

    /* renamed from: e, reason: collision with root package name */
    public final List f133273e = new LinkedList();

    public q2(Context context) {
        this.f133272d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((LinkedList) this.f133273e).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (vv2.x5) ((LinkedList) this.f133273e).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        p2 p2Var;
        Context context = this.f133272d;
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.bfk, viewGroup, false);
            p2Var = new p2(null);
            p2Var.f133255a = (ImageView) view.findViewById(R.id.gkk);
            p2Var.f133256b = (TextView) view.findViewById(R.id.gkl);
            p2Var.f133257c = (TextView) view.findViewById(R.id.gkm);
            view.setTag(p2Var);
        } else {
            p2Var = (p2) view.getTag();
        }
        vv2.x5 x5Var = (vv2.x5) ((LinkedList) this.f133273e).get(i16);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(p2Var.f133255a, x5Var.f386891d, 0.5f);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(x5Var.f386891d, true);
        if (d3VarN != null) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String strL2 = d3VarN.l2();
            float textSize = p2Var.f133256b.getTextSize();
            ((w90.e) xVar).getClass();
            p2Var.f133256b.setText(new SpannableString(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strL2, textSize)));
        } else {
            p2Var.f133256b.setText("");
        }
        p2Var.f133257c.setText(x5Var.f386892e);
        return view;
    }
}

package com.tencent.mm.plugin.product.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes13.dex */
public class v0 extends BaseAdapter {

    /* renamed from: d */
    public final Context f144557d;

    /* renamed from: e */
    public List f144558e;

    public v0(Context context) {
        this.f144557d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f144558e;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (nf3.u) this.f144558e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        x0 x0Var;
        nf3.u uVar = (nf3.u) this.f144558e.get(i16);
        if (view == null || view.getTag() == null) {
            x0Var = new x0();
            view = View.inflate(this.f144557d, R.layout.cak, null);
            x0Var.f144569e = (TextView) view.findViewById(R.id.ja7);
            x0Var.f144568d = (ImageView) view.findViewById(R.id.ja6);
            view.setTag(x0Var);
        } else {
            x0Var = (x0) view.getTag();
        }
        x0Var.f144570f = uVar;
        x0Var.f144569e.setText(uVar.f310956a);
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        o oVar = new o(uVar.f310957b);
        ((r20.e) fVar).getClass();
        x0Var.f144568d.setImageBitmap(yy0.w0.d(oVar));
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(x0Var);
        return view;
    }
}

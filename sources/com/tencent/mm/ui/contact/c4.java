package com.tencent.mm.ui.contact;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes4.dex */
public class c4 extends BaseAdapter {

    /* renamed from: d */
    public final Context f193702d;

    /* renamed from: e */
    public final List f193703e;

    /* renamed from: f */
    public final List f193704f;

    /* renamed from: g */
    public final boolean f193705g;

    public c4(Context context, List list, List list2, boolean z16) {
        this.f193703e = list;
        this.f193702d = context;
        this.f193705g = z16;
        this.f193704f = list2;
    }

    public int a() {
        return R.layout.bim;
    }

    public int c(com.tencent.mm.storage.d3 d3Var) {
        return ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(d3Var.h1());
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f193703e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f193703e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        View viewInflate;
        j4 j4Var;
        com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) this.f193703e.get(i16);
        Context context = this.f193702d;
        if (view == null) {
            j4Var = new j4();
            viewInflate = View.inflate(context, a(), null);
            j4Var.f194037b = (TextView) viewInflate.findViewById(R.id.gtx);
            j4Var.f194036a = (TextView) viewInflate.findViewById(R.id.gtz);
            j4Var.f194038c = (ImageView) viewInflate.findViewById(R.id.gtw);
            j4Var.f194039d = (CheckBox) viewInflate.findViewById(R.id.mie);
            j4Var.f194040e = (WeImageView) viewInflate.findViewById(R.id.gty);
            viewInflate.setTag(j4Var);
        } else {
            viewInflate = view;
            j4Var = (j4) view.getTag();
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(j4Var.f194038c, d3Var.h1());
        TextView textView = j4Var.f194036a;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String strH1 = d3Var.h1();
        ((o53.a) u0Var).getClass();
        textView.setText(((w90.e) xVar).Ia(context, nt0.x1.c(strH1), is4.a.h(context, R.dimen.ia)));
        j4Var.f194037b.setText("(" + c(d3Var) + ")");
        if (nt0.b2.P(d3Var.h1())) {
            Drawable drawable = context.getResources().getDrawable(R.raw.open_im_main_logo);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            j4Var.f194036a.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        } else {
            j4Var.f194036a.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if (this.f193705g) {
            j4Var.f194039d.setVisibility(0);
            if (this.f193704f.contains(d3Var.h1())) {
                j4Var.f194039d.setChecked(true);
            } else {
                j4Var.f194039d.setChecked(false);
            }
        }
        return viewInflate;
    }
}

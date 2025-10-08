package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class p2 extends com.tencent.mm.ui.r9 {

    /* renamed from: o */
    public String f69753o;

    /* renamed from: p */
    public boolean[] f69754p;

    public p2(Context context, com.tencent.mm.ui.q9 q9Var) {
        super(context, new rz0.d0());
        this.f196428h = q9Var;
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        rz0.d0 d0Var = (rz0.d0) obj;
        if (d0Var == null) {
            d0Var = new rz0.d0();
        }
        d0Var.a(cursor);
        return d0Var;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        o2 o2Var;
        rz0.d0 d0Var = (rz0.d0) getItem(i16);
        if (view == null) {
            o2Var = new o2();
            viewInflate = View.inflate(this.f196425e, R.layout.aan, null);
            o2Var.f69729b = (ImageView) viewInflate.findViewById(R.id.cfv);
            o2Var.f69728a = (TextView) viewInflate.findViewById(R.id.ldg);
            o2Var.f69730c = (TextView) viewInflate.findViewById(R.id.hf0);
            o2Var.f69731d = (CheckBox) viewInflate.findViewById(R.id.hfe);
            viewInflate.setTag(o2Var);
        } else {
            viewInflate = view;
            o2Var = (o2) view.getTag();
        }
        TextView textView = o2Var.f69728a;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = this.f196425e;
        String str = d0Var.f350895b;
        if (str == null) {
            str = "";
        }
        float textSize = o2Var.f69728a.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
        String str2 = "" + d0Var.f350894a;
        ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str2 + "@fb");
        if (bitmapA == null) {
            o2Var.f69729b.setImageDrawable(is4.a.i(this.f196425e, R.raw.default_avatar));
        } else {
            o2Var.f69729b.setImageBitmap(bitmapA);
        }
        o2Var.f69731d.setChecked(this.f69754p[i16]);
        if (nz0.k.ma().e0(Long.toString(d0Var.f350894a))) {
            o2Var.f69730c.setVisibility(0);
        } else {
            o2Var.f69730c.setVisibility(8);
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        rz0.e0 e0VarFa = nz0.k.fa();
        String str = this.f69753o;
        e0VarFa.getClass();
        StringBuilder sb6 = new StringBuilder(" where facebookfriend.status = 102 ");
        if (str != null && str.length() > 0) {
            sb6.append(" and ( ");
            sb6.append("facebookfriend.fbname like '%" + str + "%' or ");
            sb6.append("facebookfriend.nickname like '%" + str + "%' or ");
            sb6.append("facebookfriend.username like '%" + str + "%' ) ");
        }
        s(e0VarFa.f350921d.a("select facebookfriend.fbid,facebookfriend.fbname,facebookfriend.fbimgkey,facebookfriend.status,facebookfriend.username,facebookfriend.nickname,facebookfriend.nicknamepyinitial,facebookfriend.nicknamequanpin,facebookfriend.sex,facebookfriend.personalcard,facebookfriend.province,facebookfriend.city,facebookfriend.signature,facebookfriend.alias,facebookfriend.type,facebookfriend.email from facebookfriend  " + sb6.toString() + " order by  case when status = 100 then 0  when status = 102 then 3  when status = 101 then 1 else 2 end  , nicknamepyinitial", null, 0));
        int[] iArr = new int[getCount()];
        this.f69754p = new boolean[getCount()];
        notifyDataSetChanged();
    }

    public long[] t() {
        int i16 = 0;
        for (boolean z16 : this.f69754p) {
            if (z16) {
                i16++;
            }
        }
        long[] jArr = new long[i16];
        int i17 = 0;
        for (int i18 = 0; i18 < getCount(); i18++) {
            if (this.f69754p[i18]) {
                jArr[i17] = ((rz0.d0) getItem(i18)).f350894a;
                i17++;
            }
        }
        return jArr;
    }
}

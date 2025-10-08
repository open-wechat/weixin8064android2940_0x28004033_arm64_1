package com.tencent.mm.ui.contact;

import android.content.Context;
import android.database.Cursor;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.EllipsizeTextView;
import com.tencent.mm.ui.base.MMSlideDelView;
import com.tencent.mm.ui.base.MaskLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class r0 extends com.tencent.mm.ui.r9 {

    /* renamed from: o */
    public final String f194199o;

    /* renamed from: p */
    public final MMActivity f194200p;

    /* renamed from: q */
    public rw4.g f194201q;

    /* renamed from: r */
    public rw4.e f194202r;

    /* renamed from: s */
    public com.tencent.mm.pluginsdk.ui.b0 f194203s;

    public r0(Context context, String str) {
        super(context, new com.tencent.mm.storage.d3());
        this.f194199o = null;
        MMSlideDelView.getItemStatusCallBack();
        this.f194201q = null;
        this.f194202r = null;
        this.f194200p = (MMActivity) context;
        this.f194199o = str;
        this.f194201q = new rw4.g(15, new o0(this));
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        com.tencent.mm.storage.h7 h7VarR = nt0.n8.b().r();
        com.tencent.mm.sdk.platformtools.u2 u2Var = com.tencent.mm.storage.d3.F2;
        com.tencent.mm.storage.d3 d3VarL = ((com.tencent.mm.storage.o3) h7VarR).L(cursor.getString(cursor.getColumnIndex(gl.d4.COL_USERNAME)));
        if (d3VarL != null) {
            return d3VarL;
        }
        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
        d3Var.convertFrom(cursor);
        ((com.tencent.mm.storage.o3) nt0.n8.b().r()).r0(d3Var, false);
        return d3Var;
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public int getCount() {
        return j().getCount();
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        q0 q0Var;
        View viewInflate;
        if (this.f194202r == null) {
            this.f194202r = new p0(this);
        }
        rw4.g gVar = this.f194201q;
        if (gVar != null) {
            gVar.b(i16, this.f194202r);
        }
        MMActivity mMActivity = this.f194200p;
        if (view == null) {
            viewInflate = View.inflate(mMActivity, R.layout.s9, null);
            q0Var = new q0();
            q0Var.f194184b = (TextView) viewInflate.findViewById(R.id.cfx);
            q0Var.f194183a = (MaskLayout) viewInflate.findViewById(R.id.cfu);
            q0Var.f194185c = (TextView) viewInflate.findViewById(R.id.cg1);
            ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.cg0);
            q0Var.f194186d = viewGroup2;
            ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
            layoutParams.height = (int) (is4.a.f(mMActivity, R.dimen.ao) * is4.a.A(mMActivity));
            q0Var.f194186d.setLayoutParams(layoutParams);
            viewInflate.setTag(q0Var);
        } else {
            q0Var = (q0) view.getTag();
            viewInflate = view;
        }
        com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) getItem(i16 - 1);
        int iC1 = d3Var == null ? -1 : d3Var.c1();
        com.tencent.mm.storage.d3 d3Var2 = (com.tencent.mm.storage.d3) getItem(i16);
        if (i16 == 0) {
            String strT = t(d3Var2, i16);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strT)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatroomContactAdapter", "get display show head return null, user[%s] pos[%d]", d3Var2.h1(), Integer.valueOf(i16));
                q0Var.f194184b.setVisibility(8);
            } else {
                q0Var.f194184b.setVisibility(0);
                q0Var.f194184b.setText(strT);
                q0Var.f194184b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
            if (getItem(i16 + 1) == null) {
                q0Var.f194186d.setBackgroundResource(0);
            }
        } else if (i16 <= 0 || d3Var2.c1() == iC1) {
            q0Var.f194184b.setVisibility(8);
            u(q0Var, i16, iC1);
        } else {
            String strT2 = t(d3Var2, i16);
            q0Var.f194186d.setBackgroundResource(R.drawable.q2);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strT2)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatroomContactAdapter", "get display show head return null, user[%s] pos[%d]", d3Var2.h1(), Integer.valueOf(i16));
                q0Var.f194184b.setVisibility(8);
            } else {
                q0Var.f194184b.setVisibility(0);
                q0Var.f194184b.setText(strT2);
                if (d3Var2.c1() == 32) {
                    q0Var.f194184b.setCompoundDrawablesWithIntrinsicBounds(R.drawable.bk6, 0, 0, 0);
                    q0Var.f194184b.setCompoundDrawablePadding(2);
                } else {
                    q0Var.f194184b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                }
            }
            u(q0Var, i16, iC1);
        }
        q0Var.f194185c.setTextColor(is4.a.e(mMActivity, !nt0.b2.B(d3Var2.h1()) ? R.color.yk : R.color.yl));
        ImageView imageView = (ImageView) q0Var.f194183a.getContentView();
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, d3Var2.h1());
        if (imageView.getDrawable() instanceof com.tencent.mm.pluginsdk.ui.a0) {
            com.tencent.mm.pluginsdk.ui.a0 a0Var = (com.tencent.mm.pluginsdk.ui.a0) imageView.getDrawable();
            com.tencent.mm.pluginsdk.ui.b0 b0Var = this.f194203s;
            if (b0Var != null) {
                b0Var.f179614e.add(new WeakReference(a0Var));
            }
        }
        q0Var.f194183a.setMaskDrawable(null);
        try {
            if (nt0.b2.P(d3Var2.h1())) {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                String strH1 = d3Var2.h1();
                ((o53.a) u0Var).getClass();
                SpannableString spannableStringIa = ((w90.e) xVar).Ia(mMActivity, nt0.x1.c(strH1), (int) q0Var.f194185c.getTextSize());
                mx0.b0 b0Var2 = (mx0.b0) bv4.n0.c(mx0.b0.class);
                TextView textView = q0Var.f194185c;
                ox0.i2 i2Var = (ox0.i2) b0Var2;
                i2Var.getClass();
                if (textView instanceof EllipsizeTextView) {
                    EllipsizeTextView ellipsizeTextView = (EllipsizeTextView) textView;
                    ellipsizeTextView.setLayoutCallback(i2Var.f322899f);
                    ellipsizeTextView.a(spannableStringIa, " ", -1, (int) textView.getTextSize());
                } else {
                    textView.setText(((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Fa(mMActivity, spannableStringIa));
                }
            } else {
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
                String strH12 = d3Var2.h1();
                ((o53.a) u0Var2).getClass();
                q0Var.f194185c.setText(((w90.e) xVar2).Ia(mMActivity, nt0.x1.c(strH12), (int) q0Var.f194185c.getTextSize()));
            }
        } catch (Exception unused) {
            q0Var.f194185c.setText("");
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public synchronized void q() {
        Cursor cursorY = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).y(this.f194199o, "", null, null, false, false);
        c();
        s(cursorY);
        notifyDataSetChanged();
    }

    public String t(com.tencent.mm.storage.d3 d3Var, int i16) {
        return d3Var.c1() == 31 ? "" : d3Var.c1() == 43 ? this.f194200p.getString(R.string.i4y) : String.valueOf((char) d3Var.c1());
    }

    public final void u(q0 q0Var, int i16, int i17) {
        int i18 = i16 + 1;
        com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) getItem(i18);
        if (d3Var == null || !(d3Var.c1() == i17 || com.tencent.mm.sdk.platformtools.x8.K0(t(d3Var, i18)))) {
            q0Var.f194186d.setBackgroundResource(0);
        }
    }
}

package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import nt0.w1;

/* loaded from: classes7.dex */
public class t implements c {

    /* renamed from: a */
    public final d90.y0 f194010a;

    public t(u uVar) {
        ((c90.f) ((d90.x0) bv4.n0.c(d90.x0.class))).getClass();
        this.f194010a = new z(uVar);
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        u uVar = ((z) this.f194010a).f194025a;
        View viewInflate = (uVar == null || !uVar.f193920k) ? is4.a.D(context) ? LayoutInflater.from(context).inflate(R.layout.ck7, viewGroup, false) : LayoutInflater.from(context).inflate(R.layout.ck6, viewGroup, false) : LayoutInflater.from(context).inflate(R.layout.ad, viewGroup, false);
        s sVar = uVar.I;
        sVar.f194001b = (ImageView) viewInflate.findViewById(R.id.a_4);
        sVar.f194002c = (TextView) viewInflate.findViewById(R.id.odf);
        sVar.f194003d = (TextView) viewInflate.findViewById(R.id.cut);
        sVar.f194000a = viewInflate.findViewById(R.id.mjc);
        if (uVar.f193920k) {
            sVar.f194008i = viewInflate.findViewById(R.id.mjb);
        }
        sVar.f194004e = (CheckBox) viewInflate.findViewById(R.id.mie);
        sVar.f194005f = (ImageView) viewInflate.findViewById(R.id.mk7);
        sVar.f194006g = (TextView) viewInflate.findViewById(R.id.kjo);
        sVar.f194007h = (WeImageView) viewInflate.findViewById(R.id.cd3);
        viewInflate.setTag(sVar);
        if (uVar.f193912c) {
            Resources resources = sVar.f194002c.getContext().getResources();
            sVar.f194000a.setBackgroundResource(R.drawable.q4);
            sVar.f194002c.setTextColor(resources.getColor(R.color.BW_100_Alpha_0_8));
            sVar.f194003d.setTextColor(resources.getColor(R.color.BW_100_Alpha_0_5));
            sVar.f194004e.setBackgroundResource(R.drawable.awt);
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, d dVar) {
        z zVar = (z) this.f194010a;
        zVar.getClass();
        if (dVar.f193920k && zVar.a(dVar)) {
            return false;
        }
        u uVar = zVar.f194025a;
        if (uVar.B == null) {
            return false;
        }
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Jb(uVar.f193925p, uVar.B, 1);
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, b bVar, d dVar, boolean z16, boolean z17) {
        z zVar = (z) this.f194010a;
        zVar.getClass();
        s sVar = (s) bVar;
        u uVar = (u) dVar;
        String str = uVar.f193896y;
        if (str == null || str.length() <= 0) {
            sVar.f194001b.setImageResource(R.drawable.bhm);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(sVar.f194001b, uVar.f193896y, 0.1f);
        }
        if (dVar.f193920k && w1.s().equals(uVar.f193896y)) {
            uVar.f193895x = ((Object) uVar.f193895x) + context.getString(R.string.ieq);
        }
        u uVar2 = zVar.f194025a;
        uVar2.getClass();
        if (!d3.d4(uVar.f193896y) || x8.K0(uVar.D)) {
            e3.a(uVar.f193895x, sVar.f194002c);
        }
        e3.a(uVar.C, sVar.f194003d);
        if (uVar2.f193914e) {
            if (uVar2.f193912c) {
                sVar.f194004e.setBackgroundResource(R.drawable.aoh);
            } else {
                sVar.f194004e.setBackgroundResource(R.drawable.aoe);
            }
            if (z16) {
                sVar.f194004e.setChecked(true);
                sVar.f194004e.setEnabled(false);
            } else if (dVar.f193920k && zVar.a(uVar)) {
                sVar.f194004e.setChecked(false);
                sVar.f194004e.setEnabled(false);
            } else {
                sVar.f194004e.setChecked(z17);
                sVar.f194004e.setEnabled(true);
            }
            sVar.f194004e.setVisibility(0);
        } else if (uVar2.f193916g) {
            sVar.f194004e.setBackgroundResource(R.drawable.axu);
            if (z16) {
                sVar.f194004e.setChecked(true);
                sVar.f194004e.setEnabled(false);
            } else {
                sVar.f194004e.setChecked(z17);
                sVar.f194004e.setEnabled(true);
            }
            sVar.f194004e.setVisibility(0);
        } else if (uVar2.f193917h) {
            sVar.f194004e.setVisibility(8);
            ImageView imageView = sVar.f194005f;
            if (imageView != null) {
                if (z17) {
                    imageView.setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                }
            }
        } else {
            sVar.f194004e.setVisibility(8);
        }
        if (uVar2.E) {
            sVar.f194004e.setVisibility(8);
            ImageView imageView2 = sVar.f194005f;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        if (uVar2.f193918i) {
            if (dVar.f193920k) {
                sVar.f194008i.setBackgroundResource(R.drawable.t);
            } else {
                sVar.f194000a.setBackgroundResource(R.drawable.q6);
            }
        } else if (dVar.f193920k) {
            sVar.f194008i.setBackgroundResource(R.drawable.t);
        } else {
            sVar.f194000a.setBackgroundResource(R.drawable.q2);
        }
        if (uVar.A.L0() == 1) {
            sVar.f194003d.setVisibility(0);
            sVar.f194003d.setText(context.getString(R.string.ieo));
        }
        if (dVar.f193920k) {
            sVar.f194003d.post(new w(zVar, sVar, context));
            String str2 = dVar.f193915f;
            if (uVar.A.L0() == 1) {
                sVar.f194003d.setVisibility(0);
                sVar.f194003d.setText(context.getString(R.string.ieo));
            } else if (x8.K0(str2)) {
                sVar.f194003d.setVisibility(8);
            } else {
                sVar.f194003d.setVisibility(0);
                sVar.f194003d.setText(str2);
            }
        }
        TextView textView = sVar.f194006g;
        if (textView != null) {
            textView.setVisibility(8);
            if (d3.d4(uVar.f193896y) && !x8.K0(uVar.D)) {
                sVar.f194002c.post(new x(zVar, sVar, uVar, context));
            }
            if (sVar.f194007h != null) {
                if (!uVar2.F || x8.K0(uVar.f193896y)) {
                    sVar.f194007h.setVisibility(8);
                } else {
                    sVar.f194007h.setVisibility(0);
                    sVar.f194007h.setOnClickListener(new y(zVar, uVar, context));
                }
            }
        }
        if (dVar.f193920k && zVar.a(uVar)) {
            sVar.f194001b.setAlpha(0.3f);
            sVar.f194002c.setAlpha(0.3f);
            sVar.f194003d.setAlpha(0.3f);
            sVar.f194004e.setAlpha(0.3f);
            ImageView imageView3 = sVar.f194007h;
            if (imageView3 != null) {
                imageView3.setAlpha(0.3f);
            }
            TextView textView2 = sVar.f194006g;
            if (textView2 != null) {
                textView2.setAlpha(0.3f);
                return;
            }
            return;
        }
        sVar.f194001b.setAlpha(1.0f);
        sVar.f194002c.setAlpha(1.0f);
        sVar.f194003d.setAlpha(1.0f);
        sVar.f194004e.setAlpha(1.0f);
        ImageView imageView4 = sVar.f194007h;
        if (imageView4 != null) {
            imageView4.setAlpha(1.0f);
        }
        TextView textView3 = sVar.f194006g;
        if (textView3 != null) {
            textView3.setAlpha(1.0f);
        }
    }
}

package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes.dex */
public final class hk extends com.tencent.mm.plugin.finder.extension.reddot.za {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f126572d;

    public hk(fl flVar) {
        this.f126572d = flVar;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.za
    public void a(com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var) {
        lk2 lk2Var;
        StringBuilder sb6 = new StringBuilder("[MENU_ID_PROFILE] red=");
        sb6.append(j9Var != null ? j9Var.f99559c : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionBarUIC", sb6.toString(), null);
        fl flVar = this.f126572d;
        ImageView imageView = (ImageView) flVar.findViewById(R.id.ktu);
        TextView textView = (TextView) flVar.findViewById(R.id.ktt);
        if (!(j9Var != null && j9Var.f99557a)) {
            fl.a4(this.f126572d, false, null, false, 6, null);
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            if (textView == null) {
                return;
            }
            textView.setVisibility(4);
            return;
        }
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar = j9Var.f99559c;
        Integer numValueOf = (raVar == null || (lk2Var = raVar.field_ctrInfo) == null) ? null : Integer.valueOf(lk2Var.f404135e);
        if ((numValueOf == null || numValueOf.intValue() != 2) && ((numValueOf == null || numValueOf.intValue() != 1) && (numValueOf == null || numValueOf.intValue() != 1028))) {
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (textView != null) {
                textView.setVisibility(4);
            }
            flVar.E3(1);
            return;
        }
        kr2 kr2Var = j9Var.f99558b;
        int i16 = kr2Var != null ? kr2Var.f403373e : 0;
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("TLPersonalCenter");
        int i17 = kr2VarG0 != null ? kr2VarG0.f403373e : i16;
        if (!(kr2Var != null && kr2Var.f403372d == 2) || i17 <= 0) {
            if (kr2Var != null && kr2Var.f403372d == 1) {
                if (!(imageView != null && imageView.getVisibility() == 0)) {
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    flVar.E3(1);
                }
                if (textView != null) {
                    textView.setVisibility(4);
                }
            } else {
                if (imageView != null) {
                    imageView.setVisibility(4);
                }
                if (textView != null) {
                    textView.setVisibility(4);
                }
            }
        } else {
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            if (textView != null) {
                com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
                textView.setTextSize(1, 10.0f);
                textView.setVisibility(0);
                textView.setText(com.tencent.mm.plugin.finder.assist.w2.a(i17));
                flVar.getClass();
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (i17 < 10) {
                    layoutParams2.setMarginStart(0);
                    layoutParams2.setMarginEnd((int) flVar.getContext().getResources().getDimension(R.dimen.f36462bl));
                    layoutParams2.gravity = 8388613;
                } else {
                    layoutParams2.gravity = 8388611;
                    layoutParams2.setMarginStart((int) flVar.getContext().getResources().getDimension(R.dimen.f36506cn));
                    layoutParams2.setMarginEnd(0);
                }
                textView.setLayoutParams(layoutParams2);
                Activity context = flVar.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                textView.setBackgroundResource(Float.compare(is4.a.q(context), is4.a.z(context)) > 0 ? i17 < 10 ? R.drawable.b5b : R.drawable.b5e : i17 < 10 ? R.drawable.b5c : R.drawable.b5d);
            }
            flVar.E3(1);
        }
        StringBuilder sb7 = new StringBuilder("resultCount:");
        sb7.append(i16);
        sb7.append(" count:");
        sb7.append(i17);
        sb7.append(" show_type:");
        sb7.append(kr2Var != null ? Integer.valueOf(kr2Var.f403372d) : null);
        sb7.append(" redDotCountView=");
        sb7.append(textView != null ? Integer.valueOf(textView.getVisibility()) : null);
        sb7.append(" redDotNormalView=");
        sb7.append(imageView != null ? Integer.valueOf(imageView.getVisibility()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionBarUIC", sb7.toString(), null);
    }
}

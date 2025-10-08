package rg2;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.j9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.extension.reddot.za;
import com.tencent.mm.ui.oj;
import dz0.w6;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes.dex */
public final class s extends za {

    /* renamed from: d */
    public final /* synthetic */ v f345810d;

    public s(v vVar) {
        this.f345810d = vVar;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.za
    public void a(j9 j9Var) {
        lk2 lk2Var;
        StringBuilder sb6 = new StringBuilder("[MENU_ID_PROFILE] red=");
        sb6.append(j9Var != null ? j9Var.f99559c : null);
        com.tencent.mm.sdk.platformtools.m2.j("LiveEntranceFragmentUICMoreIcon", sb6.toString(), null);
        v vVar = this.f345810d;
        ImageView imageView = (ImageView) vVar.findViewById(R.id.tdt);
        TextView textView = (TextView) vVar.findViewById(R.id.tds);
        if (!(j9Var != null && j9Var.f99557a)) {
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            if (textView == null) {
                return;
            }
            textView.setVisibility(4);
            return;
        }
        ra raVar = j9Var.f99559c;
        Integer numValueOf = (raVar == null || (lk2Var = raVar.field_ctrInfo) == null) ? null : Integer.valueOf(lk2Var.f404135e);
        if (numValueOf == null || numValueOf.intValue() != 44) {
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (textView == null) {
                return;
            }
            textView.setVisibility(4);
            return;
        }
        kr2 kr2Var = j9Var.f99558b;
        int i16 = kr2Var != null ? kr2Var.f403373e : 0;
        kr2 kr2VarG0 = ((w6) bv4.n0.c(w6.class)).ke().G0("LivePersonalCenter");
        int i17 = kr2VarG0 != null ? kr2VarG0.f403373e : i16;
        if (!(kr2Var != null && kr2Var.f403372d == 2) || i17 <= 0) {
            if (kr2Var != null && kr2Var.f403372d == 1) {
                if (!(imageView != null && imageView.getVisibility() == 0) && imageView != null) {
                    imageView.setVisibility(0);
                }
                if (textView != null) {
                    textView.setVisibility(4);
                }
                xc2.e eVar = xc2.e.f422337a;
                xc2.b[] bVarArr = xc2.b.f422332d;
                String strValueOf = String.valueOf(13);
                xc2.a[] aVarArr = xc2.a.f422331d;
                eVar.n(strValueOf, "LivePersonalCenter", 1);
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
                oj.o0(textView.getPaint(), 0.8f);
                textView.setTextSize(1, 10.0f);
                textView.setVisibility(0);
                textView.setText(com.tencent.mm.plugin.finder.assist.w2.a(i17));
                vVar.getClass();
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (i17 < 10) {
                    layoutParams2.setMarginStart(0);
                    layoutParams2.setMarginEnd((int) vVar.getContext().getResources().getDimension(R.dimen.bl));
                    layoutParams2.gravity = 8388613;
                } else {
                    layoutParams2.gravity = 8388611;
                    layoutParams2.setMarginStart((int) vVar.getContext().getResources().getDimension(R.dimen.cn));
                    layoutParams2.setMarginEnd(0);
                }
                textView.setLayoutParams(layoutParams2);
                Activity context = vVar.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                textView.setBackgroundResource(Float.compare(is4.a.q(context), is4.a.z(context)) > 0 ? i17 < 10 ? R.drawable.b5b : R.drawable.b5e : i17 < 10 ? R.drawable.b5c : R.drawable.b5d);
            }
            xc2.e eVar2 = xc2.e.f422337a;
            xc2.b[] bVarArr2 = xc2.b.f422332d;
            String strValueOf2 = String.valueOf(13);
            xc2.a[] aVarArr2 = xc2.a.f422331d;
            eVar2.n(strValueOf2, "LivePersonalCenter", 1);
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
        com.tencent.mm.sdk.platformtools.m2.j("LiveEntranceFragmentUICMoreIcon", sb7.toString(), null);
    }
}

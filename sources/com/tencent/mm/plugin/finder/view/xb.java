package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.List;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class xb {

    /* renamed from: a */
    public static final xb f125306a = new xb();

    public final void a(Context ctx, rv1 rv1Var, String str, long j16, List couponInfo, String anchorFinderUsername, boolean z16, di5.a aVar, di5.l lVar) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(couponInfo, "couponInfo");
        kotlin.jvm.internal.o.g(anchorFinderUsername, "anchorFinderUsername");
        if (couponInfo.isEmpty()) {
            return;
        }
        dc dcVar = z16 ? new dc(ctx) : new ec(ctx);
        dcVar.f124034h = aVar;
        dcVar.f124042s = lVar;
        dcVar.f124040q = anchorFinderUsername;
        ArrayList arrayList = (ArrayList) dcVar.f124041r;
        arrayList.clear();
        arrayList.addAll(couponInfo);
        Context context = dcVar.f111732d;
        if (j16 > 0) {
            if (rv1Var != null) {
                TextView textView = dcVar.f124036m;
                if (textView != null) {
                    textView.setText(md2.j4.t(md2.j4.f304079a, rv1Var, R.string.csf, false, false, false, 28, null));
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                String strR = md2.j4.r(md2.j4.f304079a, j16, null, false, false, 14, null);
                TextView textView2 = dcVar.f124036m;
                if (textView2 != null) {
                    textView2.setText(context.getResources().getString(R.string.csf, strR));
                }
            }
        } else {
            TextView textView3 = dcVar.f124036m;
            if (textView3 != null) {
                textView3.setText(context.getResources().getString(R.string.lhx));
            }
            TextView textView4 = dcVar.f124035i;
            if (textView4 != null) {
                textView4.setText(context.getResources().getString(R.string.lhw));
            }
        }
        WeImageView weImageView = dcVar.f124037n;
        if (weImageView != null) {
            weImageView.setOnClickListener(new cc(dcVar));
        }
        dcVar.u();
    }
}

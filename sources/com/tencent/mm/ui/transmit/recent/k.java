package com.tencent.mm.ui.transmit.recent;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.i1;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f197694a = new k();

    public final void a(Context context, i1 sheet, int i16) {
        o.g(context, "context");
        o.g(sheet, "sheet");
        if (3 == i16) {
            if (sheet.f198478u1 == null) {
                sheet.g();
            }
            if (sheet.f198480v1 == null) {
                sheet.f198480v1 = (TextView) sheet.Q.findViewById(R.id.ptd);
            }
            TextView textView = sheet.f198480v1;
            if (textView != null) {
                textView.setVisibility(0);
                sheet.f198480v1.setText(R.string.ifg);
                if (sheet.V1) {
                    sheet.f198480v1.setTextColor(sheet.f198460h.getResources().getColor(R.color.BW_100_Alpha_0_8));
                    return;
                } else {
                    sheet.f198480v1.setTextColor(sheet.f198460h.getResources().getColor(R.color.FG_0));
                    return;
                }
            }
            return;
        }
        View viewInflate = ad.b(context).inflate(R.layout.cch, (ViewGroup) null);
        if (viewInflate != null) {
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.ave);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.avf);
            oj.o0(textView3.getPaint(), 0.8f);
            context.getResources().getDimension(R.dimen.f36535df);
            sheet.J1 = true;
            ImageView imageView = sheet.D1;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            LinearLayout linearLayout = sheet.S;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
                sheet.S.removeAllViews();
                sheet.S.setGravity(17);
                sheet.S.addView(viewInflate, -1, -2);
            }
            if (i16 == 1) {
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                textView3.setTextColor(context.getResources().getColor(R.color.FG_0));
                textView3.setVisibility(0);
                return;
            }
            if (i16 == 2) {
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                textView3.setTextColor(context.getResources().getColor(R.color.FG_0));
                textView3.setVisibility(0);
                return;
            }
            if (i16 == 5) {
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                textView3.setVisibility(0);
                return;
            }
            if (i16 != 6) {
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                textView3.setVisibility(0);
                m2.s("MircoMsg.RecentForwardUtils", "invalid type:" + i16, null);
                return;
            }
            textView3.setVisibility(8);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = 0;
            textView2.setLayoutParams(marginLayoutParams);
        }
    }
}

package com.tencent.mm.plugin.finder.ui.fav;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.sj;

/* loaded from: classes2.dex */
public final class h0 extends po2.k {

    /* renamed from: k, reason: collision with root package name */
    public final String f121494k;

    /* renamed from: l, reason: collision with root package name */
    public TextView f121495l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(String title) {
        super("");
        kotlin.jvm.internal.o.g(title, "title");
        this.f121494k = title;
    }

    @Override // po2.k, po2.i
    public int a() {
        return R.layout.f45094b33;
    }

    @Override // po2.k, po2.i
    public void c(ViewGroup viewGroup) {
        super.c(viewGroup);
        if (viewGroup != null) {
            String str = this.f121494k;
            viewGroup.setContentDescription(str);
            View viewFindViewById = viewGroup.findViewById(R.id.qqf);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            this.f121495l = (TextView) viewFindViewById;
            if (str.length() == 0) {
                TextView textView = this.f121495l;
                if (textView != null) {
                    textView.setVisibility(8);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("titleTipsTv");
                    throw null;
                }
            }
            TextView textView2 = this.f121495l;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            textView2.setText(str);
            TextView textView3 = this.f121495l;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            textView3.setVisibility(0);
            TextView textView4 = this.f121495l;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            textView4.setTextColor(a3.f181960a.getResources().getColor(R.color.FG_1));
            TextView textView5 = this.f121495l;
            if (textView5 != null) {
                sj.c(textView5);
            } else {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
        }
    }

    @Override // po2.k, po2.i
    public void d(boolean z16, ViewGroup tabView) {
        kotlin.jvm.internal.o.g(tabView, "tabView");
        super.d(z16, tabView);
        if (z16) {
            TextView textView = this.f121495l;
            if (textView == null) {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
            textView.setTextColor(a3.f181960a.getResources().getColor(R.color.a0c));
            TextView textView2 = this.f121495l;
            if (textView2 != null) {
                sj.a(textView2);
                return;
            } else {
                kotlin.jvm.internal.o.o("titleTipsTv");
                throw null;
            }
        }
        TextView textView3 = this.f121495l;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("titleTipsTv");
            throw null;
        }
        textView3.setTextColor(a3.f181960a.getResources().getColor(R.color.FG_1));
        TextView textView4 = this.f121495l;
        if (textView4 != null) {
            sj.c(textView4);
        } else {
            kotlin.jvm.internal.o.o("titleTipsTv");
            throw null;
        }
    }
}

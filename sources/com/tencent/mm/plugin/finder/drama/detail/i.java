package com.tencent.mm.plugin.finder.drama.detail;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import d05.z;
import fk2.x1;
import j42.o0;
import java.util.Map;
import wq4.tb2;

/* loaded from: classes2.dex */
public final class i extends po2.k {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ FinderNativeDramaDetailTabUIC f99481k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(FinderNativeDramaDetailTabUIC finderNativeDramaDetailTabUIC, CharSequence title) {
        super(title);
        kotlin.jvm.internal.o.g(title, "title");
        this.f99481k = finderNativeDramaDetailTabUIC;
    }

    @Override // po2.k, po2.i
    public int a() {
        return R.layout.e6a;
    }

    @Override // po2.k, po2.i
    public void d(boolean z16, ViewGroup tabView) {
        kotlin.jvm.internal.o.g(tabView, "tabView");
        super.d(z16, tabView);
        if (z16) {
            FinderNativeDramaDetailTabUIC finderNativeDramaDetailTabUIC = this.f99481k;
            if (finderNativeDramaDetailTabUIC.B) {
                finderNativeDramaDetailTabUIC.B = false;
                return;
            }
            x1 x1Var = x1.f230685a;
            Context context = tabView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Map mapC = x1Var.c(context);
            tb2 tb2Var = finderNativeDramaDetailTabUIC.f99449v;
            mapC.put("native_drama_id", ah0.v.t(tb2Var != null ? tb2Var.getLong(0) : 0L));
            Activity context2 = finderNativeDramaDetailTabUIC.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            z zVar = z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            mapC.put("feed_id", ah0.v.t(((h) zVar.a((AppCompatActivity) context2).a(h.class)).f99480u));
            o0.b(tabView, "native_drama_collection_tab", "view_clk", 0, mapC, null, 20, null);
        }
    }

    @Override // po2.k, po2.i
    public void e(boolean z16) {
        TextView textView = this.f329215j;
        if (textView != null) {
            Context context = textView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            textView.setText(i(context));
            k(z16);
            if (z16) {
                oj.p0(textView.getPaint());
            } else {
                oj.q0(textView.getPaint());
            }
        }
    }
}

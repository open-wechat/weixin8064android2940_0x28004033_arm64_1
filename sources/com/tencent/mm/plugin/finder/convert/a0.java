package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class a0 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b2v;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        qi2.a item = (qi2.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.i3k);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        View viewC3 = ((qi2.l) zVar.a((AppCompatActivity) context).a(qi2.l.class)).C3();
        if (viewC3.getParent() != null) {
            ViewParent parent = viewC3.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(viewC3);
        }
        viewGroup.addView(viewC3);
    }
}

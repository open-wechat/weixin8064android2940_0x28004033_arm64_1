package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHorizontalVideoDrawerUIC;

/* loaded from: classes2.dex */
public final class w9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99167d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(c75.s0 s0Var) {
        super(0);
        this.f99167d = s0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Context context = this.f99167d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC = (FinderHorizontalVideoDrawerUIC) zVar.a((AppCompatActivity) context).e(FinderHorizontalVideoDrawerUIC.class);
        if (finderHorizontalVideoDrawerUIC != null && finderHorizontalVideoDrawerUIC.f125553g) {
            FinderDraggableLayout.p(finderHorizontalVideoDrawerUIC.D3(), 0, false, null, false, null, 31, null);
            finderHorizontalVideoDrawerUIC.f125553g = false;
        }
        return oh5.f0.f319900a;
    }
}

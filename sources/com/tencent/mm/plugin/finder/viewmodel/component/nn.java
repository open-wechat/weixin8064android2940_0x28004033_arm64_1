package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class nn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ pn f127208d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nn(pn pnVar) {
        super(0);
        this.f127208d = pnVar;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f127208d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        View view = ((FinderHorizontalVideoDrawerUIC) zVar.a((AppCompatActivity) context).a(FinderHorizontalVideoDrawerUIC.class)).f125551e;
        if (view != null) {
            return (RefreshLoadMoreLayout) view.findViewById(R.id.h1_);
        }
        kotlin.jvm.internal.o.o("drawerContainer");
        throw null;
    }
}

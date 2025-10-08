package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public final class dk implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ek f138194d;

    /* renamed from: e */
    public final /* synthetic */ fm3 f138195e;

    public dk(ek ekVar, fm3 fm3Var) {
        this.f138194d = ekVar;
        this.f138195e = fm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ek ekVar = this.f138194d;
        if (ekVar.f138231e == null) {
            kotlin.jvm.internal.o.o("envelopeMaskIv");
            throw null;
        }
        int height = (int) ((r1.getHeight() / 1200.0f) * (com.tencent.mm.sdk.platformtools.x8.K0(this.f138195e.f399184x) ^ true ? 40 : 38));
        i13.f fVar = (i13.f) bv4.n0.c(i13.f.class);
        em3 em3Var = ekVar.f138230d;
        if (em3Var == null) {
            kotlin.jvm.internal.o.o("hbEnvelopSource");
            throw null;
        }
        View view = ekVar.f138232f;
        ListScrollPAGView listScrollPAGView = ekVar.f138233g;
        kotlinx.coroutines.x0 x0Var = ekVar.f138234h;
        AppCompatActivity activity = ekVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeItemDetailUINew");
        int i16 = ((LuckyMoneyPickEnvelopeItemDetailUINew) activity).f137849m;
        ImageView imageView = ekVar.f138231e;
        if (imageView != null) {
            ((com.tencent.mm.plugin.luckymoney.model.r2) fVar).lb(10, em3Var, view, listScrollPAGView, x0Var, i16, 0, imageView, height);
        } else {
            kotlin.jvm.internal.o.o("envelopeMaskIv");
            throw null;
        }
    }
}

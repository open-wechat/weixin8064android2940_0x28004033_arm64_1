package com.tencent.mm.view.manager;

import android.view.View;
import com.tencent.mm.pluginsdk.ui.n1;
import kotlin.jvm.internal.q;
import s65.f0;

/* loaded from: classes7.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ View f200266d;

    /* renamed from: e */
    public final /* synthetic */ n1 f200267e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View view, n1 n1Var) {
        super(0);
        this.f200266d = view;
        this.f200267e = n1Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f200266d.setTranslationY(((f0) this.f200267e).f352428p * 1.0f);
        return oh5.f0.f319900a;
    }
}

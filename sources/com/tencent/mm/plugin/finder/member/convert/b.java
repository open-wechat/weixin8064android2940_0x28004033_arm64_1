package com.tencent.mm.plugin.finder.member.convert;

import androidx.appcompat.app.AppCompatActivity;
import s65.x;

/* loaded from: classes2.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c f114203d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f114203d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        c cVar = this.f114203d;
        boolean z16 = cVar.f114207d;
        AppCompatActivity appCompatActivity = cVar.f114205b;
        return Integer.valueOf(z16 ? x.a(appCompatActivity, 1.0f) : x.a(appCompatActivity, 8.0f));
    }
}

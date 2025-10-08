package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

/* loaded from: classes.dex */
public final class tw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ yw f113243d;

    /* renamed from: e */
    public final /* synthetic */ List f113244e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw(yw ywVar, List list) {
        super(0);
        this.f113243d = ywVar;
        this.f113244e = list;
    }

    @Override // di5.a
    public Object invoke() {
        List listT0 = ph5.n0.T0(this.f113244e);
        yw ywVar = this.f113243d;
        Context context = ywVar.f111732d;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null) {
            kotlinx.coroutines.l.d(us4.m.b(appCompatActivity), null, null, new pw(appCompatActivity, listT0, ywVar, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}

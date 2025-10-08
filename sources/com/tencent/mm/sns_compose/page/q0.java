package com.tencent.mm.sns_compose.page;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Collection;
import kotlinx.coroutines.flow.g3;
import tw4.u7;

/* loaded from: classes12.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f183088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ iu4.t f183089e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f183090f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(p1 p1Var, iu4.t tVar, Context context) {
        super(1);
        this.f183088d = p1Var;
        this.f183089e = tVar;
        this.f183090f = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Context context = this.f183090f;
        if (zBooleanValue) {
            t0 t0Var = new t0(this.f183089e);
            p1 p1Var = this.f183088d;
            p1Var.getClass();
            g3 g3Var = (g3) p1Var.f183084e;
            g3Var.i(ph5.n0.s0((Collection) g3Var.getValue(), t0Var));
            u7.h(context, a3.j(R.string.jht));
        } else {
            u7.g(context, a3.j(R.string.jhu));
        }
        return oh5.f0.f319900a;
    }
}

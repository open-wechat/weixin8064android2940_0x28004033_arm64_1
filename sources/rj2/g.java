package rj2;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import fk2.k2;
import iw1.f0;

/* loaded from: classes6.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f346564d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f346565e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f346566f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f346567g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f346568h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f346569i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(boolean z16, Context context, Intent intent, p pVar, long j16, long j17) {
        super(0);
        this.f346564d = z16;
        this.f346565e = context;
        this.f346566f = intent;
        this.f346567g = pVar;
        this.f346568h = j16;
        this.f346569i = j17;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f346564d;
        Context context = this.f346565e;
        if (z16) {
            k2 k2Var = k2.f230402a;
            k2Var.V(k2Var.i(context, 27, false));
        } else {
            k2 k2Var2 = k2.f230402a;
            k2Var2.V(k2Var2.i(context, 16, false));
        }
        k2.f230402a.A(4);
        ((j0) n0.c(j0.class)).de(context, this.f346566f);
        p pVar = this.f346567g;
        long j16 = this.f346568h;
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        pVar.vb(true, j16, strYa, this.f346569i, false, this.f346564d);
        return oh5.f0.f319900a;
    }
}

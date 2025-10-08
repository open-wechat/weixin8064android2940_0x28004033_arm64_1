package aa2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f2018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f2019e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(n nVar, long j16) {
        super(0);
        this.f2018d = nVar;
        this.f2019e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f2018d;
        v72.r0 r0Var = nVar.R;
        if (r0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r0Var.f379937f.setVisibility(0);
        v72.r0 r0Var2 = nVar.R;
        if (r0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        long j16 = this.f2019e;
        r0Var2.f379934c.setText(String.valueOf(j16));
        v72.r0 r0Var3 = nVar.R;
        if (r0Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r0Var3.f379941j.setVisibility(8);
        ((zd2.v0) nVar.H.a(zd2.v0.class)).t5(j16);
        nVar.R();
        z92.a aVar = nVar.K;
        long j17 = aVar != null ? aVar.f442897d : 0;
        Context context = nVar.f111497e;
        if (j16 >= j17) {
            v72.r0 r0Var4 = nVar.R;
            if (r0Var4 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r0Var4.f379939h.setText(context.getResources().getString(R.string.mmx));
            v72.r0 r0Var5 = nVar.R;
            if (r0Var5 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r0Var5.f379938g.setVisibility(0);
            v72.r0 r0Var6 = nVar.R;
            if (r0Var6 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r0Var6.f379942k.setVisibility(8);
        } else {
            v72.r0 r0Var7 = nVar.R;
            if (r0Var7 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r0Var7.f379939h.setText(context.getResources().getString(R.string.mmo));
            v72.r0 r0Var8 = nVar.R;
            if (r0Var8 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r0Var8.f379938g.setVisibility(8);
            v72.r0 r0Var9 = nVar.R;
            if (r0Var9 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r0Var9.f379942k.setVisibility(0);
        }
        return oh5.f0.f319900a;
    }
}

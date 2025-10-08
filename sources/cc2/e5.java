package cc2;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22196e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.n f22197f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(boolean z16, p8 p8Var, us4.n nVar) {
        super(2);
        this.f22195d = z16;
        this.f22196e = p8Var;
        this.f22197f = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            boolean z16 = this.f22195d;
            p8 p8Var = this.f22196e;
            String string = z16 ? p8Var.f22521d.getResources().getString(R.string.dwl) : p8Var.f22521d.getResources().getString(R.string.dwu);
            kotlin.jvm.internal.o.d(string);
            tw4.u7.b(p8Var.f22521d, string + com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cud));
        }
        this.f22197f.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}

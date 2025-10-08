package m44;

import wq4.if3;

/* loaded from: classes.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f302477d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f302478e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f302479f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(String str, int i16, String str2) {
        super(0);
        this.f302477d = str;
        this.f302478e = i16;
        this.f302479f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        if3 if3Var = new if3();
        if3Var.f401534d = this.f302477d;
        if3Var.f401535e = this.f302478e;
        if3Var.f401536f = this.f302479f;
        return if3Var;
    }
}

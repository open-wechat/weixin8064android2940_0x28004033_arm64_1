package m44;

import wq4.ah;

/* loaded from: classes2.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f302464d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f302465e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f302466f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(String str, String str2, int i16) {
        super(0);
        this.f302464d = str;
        this.f302465e = str2;
        this.f302466f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        ah ahVar = new ah();
        ahVar.f394767d = this.f302464d;
        ahVar.f394768e = this.f302465e;
        ahVar.f394769f = this.f302466f;
        return ahVar;
    }
}

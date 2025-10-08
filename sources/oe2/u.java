package oe2;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w f319115d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar) {
        super(0);
        this.f319115d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("finder_avatar_");
        String str = this.f319115d.f319135e;
        if (str == null) {
            str = "";
        }
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b(str.getBytes()));
        return sb6.toString();
    }
}

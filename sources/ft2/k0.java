package ft2;

/* loaded from: classes10.dex */
public class k0 implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f233447a;

    public k0(o0 o0Var) {
        this.f233447a = o0Var;
    }

    @Override // ft2.n0
    public String a() {
        return "";
    }

    @Override // ft2.n0
    public void b(String str) {
        o0 o0Var = this.f233447a;
        o0Var.f233467e.size();
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!o0Var.f233467e.containsKey(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GalleryCache", "not hit!!!", null);
            return;
        }
        n0 n0Var = (n0) o0Var.f233467e.get(str);
        if (n0Var != null) {
            n0Var.b(str);
        }
    }
}

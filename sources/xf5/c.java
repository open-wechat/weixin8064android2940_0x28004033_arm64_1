package xf5;

/* loaded from: classes6.dex */
public class c implements b {

    /* renamed from: b, reason: collision with root package name */
    public static a f423208b;

    /* renamed from: a, reason: collision with root package name */
    public b f423209a = null;

    @Override // xf5.b
    public void a(String str, String str2, boolean z16) {
        b bVar = this.f423209a;
        if (bVar != null) {
            bVar.a(str, str2, z16);
        }
    }

    @Override // xf5.b
    public void b(String str, int i16, boolean z16) {
        b bVar = this.f423209a;
        if (bVar != null) {
            bVar.b(str, i16, z16);
        }
    }

    @Override // xf5.b
    public void c(String str, long j16, long j17) {
        b bVar = this.f423209a;
        if (bVar != null) {
            bVar.c(str, j16, j17);
        }
    }
}

package s74;

import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public final class r0 implements xu0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f353653a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qa0.s f353654b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f353655c;

    public r0(long j16, String str, qa0.s sVar, String str2) {
        this.f353653a = str;
        this.f353654b = sVar;
        this.f353655c = str2;
    }

    @Override // xu0.d
    public final void a(boolean z16, Object[] objArr) throws Throwable {
        String str = this.f353655c;
        qa0.s sVar = this.f353654b;
        if (!z16) {
            if (sVar != null) {
                ((n) sVar).a(str, null, false);
            }
        } else {
            byte[] bArrO = w6.O(this.f353653a, 0, -1);
            if (sVar != null) {
                ((n) sVar).a(str, bArrO, bArrO != null);
            }
        }
    }
}

package n53;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.f3;
import wq4.al2;

/* loaded from: classes2.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f308959d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f308960e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f308961f;

    public j(byte[] bArr, int i16, int i17) {
        this.f308959d = bArr;
        this.f308960e = i16;
        this.f308961f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f308960e;
        try {
            FinderObject finderObject = new FinderObject();
            finderObject.parseFrom(this.f308959d);
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((f3) mVarC).se(finderObject, i16, null);
            al2 al2Var = new al2();
            al2Var.set(0, ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya());
            al2Var.set(5, Integer.valueOf(i16));
            ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).getClass();
            String strC = fx1.b.c();
            if (strC == null) {
                strC = "";
            }
            al2Var.set(1, strC);
            ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).getClass();
            al2Var.set(2, fx1.b.d());
            fk2.l0.b(fk2.o0.f230513q, al2Var, finderObject.getId(), 14, String.valueOf(this.f308961f), 0L, null, null, null, 240, null);
        } catch (Exception e16) {
            m2.s("MicroMsg.FinderLegacyJavaStatic", "parse pb error:" + e16.getMessage(), null);
        }
    }
}

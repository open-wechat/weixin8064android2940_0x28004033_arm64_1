package og1;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hg1.i;
import qg1.y;
import qg1.z;
import rj.p;

/* loaded from: classes14.dex */
public class a extends i {

    /* renamed from: u, reason: collision with root package name */
    public final y f319453u;

    /* renamed from: v, reason: collision with root package name */
    public final z f319454v;

    /* renamed from: w, reason: collision with root package name */
    public final String f319455w;

    /* renamed from: x, reason: collision with root package name */
    public final byte[] f319456x;

    /* renamed from: y, reason: collision with root package name */
    public final String f319457y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f319458z;

    public a(String str, String str2, byte[] bArr, String str3, int i16, int i17) {
        y yVar = new y();
        this.f319453u = yVar;
        this.f319454v = new z();
        this.f319458z = false;
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.BakOldAuthScene", "summerbak init id:%s,  hello:%s, ok:%s, stack[%s]", str3, str, str2, new c4());
        yVar.f336877f = new g(p.c(str.getBytes(), bArr));
        yVar.f336875d = 0;
        yVar.f336876e = str3;
        yVar.f336878g = i16;
        this.f319455w = str2;
        this.f319457y = str3;
        this.f319456x = bArr;
    }

    @Override // hg1.i
    public f R() {
        return this.f319453u;
    }

    @Override // hg1.i
    public f S() {
        return this.f319454v;
    }

    @Override // hg1.i
    public void U(int i16) {
        z zVar = this.f319454v;
        int i17 = zVar.f336883e;
        if (i17 != 0) {
            m2.e("MicroMsg.BakOldAuthScene", "errType %d", Integer.valueOf(i17));
            N(4, zVar.f336883e, "not not success");
            return;
        }
        String str = zVar.f336884f;
        String str2 = this.f319457y;
        if (!str2.equals(str)) {
            m2.e("MicroMsg.BakOldAuthScene", "not the same id", null);
            N(4, -1, "not the same id");
            return;
        }
        byte[] bArr = zVar.f336885g.f181696a;
        byte[] bArr2 = this.f319456x;
        String str3 = new String(p.b(bArr, bArr2));
        int length = str3.length();
        String str4 = this.f319455w;
        boolean zEquals = length != str4.length() ? false : str3.equals(str4);
        this.f319458z = zEquals;
        m2.j("MicroMsg.BakOldAuthScene", "check ok result:%b", Boolean.valueOf(zEquals));
        if (!this.f319458z) {
            m2.e("MicroMsg.BakOldAuthScene", "check ok failed", null);
            N(4, 1, "not ok packet");
            return;
        }
        N(0, 0, "auth ok");
        g gVar = new g(p.c(str4.getBytes(), bArr2));
        y yVar = this.f319453u;
        yVar.f336877f = gVar;
        yVar.f336875d = 1;
        yVar.f336876e = str2;
        try {
            m2.j("MicroMsg.BakOldAuthScene", "directSendAuthOk", null);
            i.X(yVar.toByteArray(), 1, i16);
        } catch (Exception e16) {
            m2.n("MicroMsg.BakOldAuthScene", e16, "directSendAuthOk req to bur err.", new Object[0]);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1;
    }
}

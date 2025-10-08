package w03;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class a extends f {

    /* renamed from: d, reason: collision with root package name */
    public String f388246d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f388247e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public double f388248f;

    /* renamed from: g, reason: collision with root package name */
    public double f388249g;

    /* renamed from: h, reason: collision with root package name */
    public String f388250h;

    /* renamed from: i, reason: collision with root package name */
    public long f388251i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(this.f388246d, aVar.f388246d) && oy0.f.a(this.f388247e, aVar.f388247e) && oy0.f.a(Double.valueOf(this.f388248f), Double.valueOf(aVar.f388248f)) && oy0.f.a(Double.valueOf(this.f388249g), Double.valueOf(aVar.f388249g)) && oy0.f.a(this.f388250h, aVar.f388250h) && oy0.f.a(Long.valueOf(this.f388251i), Long.valueOf(aVar.f388251i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f388246d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 1, this.f388247e);
            aVar.c(3, this.f388248f);
            aVar.c(4, this.f388249g);
            String str2 = this.f388250h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.h(6, this.f388251i);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f388246d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.g(2, 1, this.f388247e) + gl5.a.c(3, this.f388248f) + gl5.a.c(4, this.f388249g);
            String str4 = this.f388250h;
            if (str4 != null) {
                iJ += gl5.a.j(5, str4);
            }
            return iJ + gl5.a.h(6, this.f388251i);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f388247e.clear();
            hl5.a aVar2 = new hl5.a(bArr, f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                aVar4.f388246d = aVar3.k(iIntValue);
                return 0;
            case 2:
                aVar4.f388247e.add(aVar3.k(iIntValue));
                return 0;
            case 3:
                aVar4.f388248f = aVar3.e(iIntValue);
                return 0;
            case 4:
                aVar4.f388249g = aVar3.e(iIntValue);
                return 0;
            case 5:
                aVar4.f388250h = aVar3.k(iIntValue);
                return 0;
            case 6:
                aVar4.f388251i = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

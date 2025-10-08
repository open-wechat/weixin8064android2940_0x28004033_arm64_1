package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class cc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f396296d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f396297e;

    /* renamed from: f, reason: collision with root package name */
    public int f396298f;

    /* renamed from: g, reason: collision with root package name */
    public String f396299g;

    /* renamed from: h, reason: collision with root package name */
    public String f396300h;

    /* renamed from: i, reason: collision with root package name */
    public String f396301i;

    static {
        new cc();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cc)) {
            return false;
        }
        cc ccVar = (cc) fVar;
        return oy0.f.a(this.f396296d, ccVar.f396296d) && oy0.f.a(Integer.valueOf(this.f396297e), Integer.valueOf(ccVar.f396297e)) && oy0.f.a(Integer.valueOf(this.f396298f), Integer.valueOf(ccVar.f396298f)) && oy0.f.a(this.f396299g, ccVar.f396299g) && oy0.f.a(this.f396300h, ccVar.f396300h) && oy0.f.a(this.f396301i, ccVar.f396301i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, this.f396296d);
            aVar.e(2, this.f396297e);
            aVar.e(3, this.f396298f);
            String str = this.f396299g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f396300h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f396301i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 1, this.f396296d) + 0 + gl5.a.e(2, this.f396297e) + gl5.a.e(3, this.f396298f);
            String str4 = this.f396299g;
            if (str4 != null) {
                iG += gl5.a.j(4, str4);
            }
            String str5 = this.f396300h;
            if (str5 != null) {
                iG += gl5.a.j(5, str5);
            }
            String str6 = this.f396301i;
            return str6 != null ? iG + gl5.a.j(6, str6) : iG;
        }
        if (i16 == 2) {
            this.f396296d.clear();
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f396296d.add(aVar3.k(iIntValue));
                return 0;
            case 2:
                this.f396297e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f396298f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f396299g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f396300h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f396301i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (cc) super.parseFrom(bArr);
    }
}

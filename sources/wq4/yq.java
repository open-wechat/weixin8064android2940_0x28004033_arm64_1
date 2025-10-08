package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class yq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f415405d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f415406e;

    /* renamed from: f, reason: collision with root package name */
    public int f415407f;

    /* renamed from: g, reason: collision with root package name */
    public String f415408g;

    /* renamed from: h, reason: collision with root package name */
    public String f415409h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yq)) {
            return false;
        }
        yq yqVar = (yq) fVar;
        return oy0.f.a(this.f415405d, yqVar.f415405d) && oy0.f.a(this.f415406e, yqVar.f415406e) && oy0.f.a(Integer.valueOf(this.f415407f), Integer.valueOf(yqVar.f415407f)) && oy0.f.a(this.f415408g, yqVar.f415408g) && oy0.f.a(this.f415409h, yqVar.f415409h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f415405d);
            String str = this.f415406e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f415407f);
            String str2 = this.f415408g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f415409h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f415405d) + 0;
            String str4 = this.f415406e;
            if (str4 != null) {
                iG += gl5.a.j(2, str4);
            }
            int iE = iG + gl5.a.e(3, this.f415407f);
            String str5 = this.f415408g;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f415409h;
            return str6 != null ? iE + gl5.a.j(5, str6) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f415405d.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        yq yqVar = (yq) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                g60 g60Var = new g60();
                if (bArr2 != null && bArr2.length > 0) {
                    g60Var.parseFrom(bArr2);
                }
                yqVar.f415405d.add(g60Var);
            }
            return 0;
        }
        if (iIntValue == 2) {
            yqVar.f415406e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            yqVar.f415407f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            yqVar.f415408g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        yqVar.f415409h = aVar3.k(iIntValue);
        return 0;
    }
}

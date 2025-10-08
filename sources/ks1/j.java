package ks1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class j extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f293912d;

    /* renamed from: e, reason: collision with root package name */
    public long f293913e;

    /* renamed from: f, reason: collision with root package name */
    public m f293914f;

    /* renamed from: g, reason: collision with root package name */
    public String f293915g;

    /* renamed from: h, reason: collision with root package name */
    public String f293916h;

    /* renamed from: i, reason: collision with root package name */
    public String f293917i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j)) {
            return false;
        }
        j jVar = (j) fVar;
        return oy0.f.a(this.f293912d, jVar.f293912d) && oy0.f.a(Long.valueOf(this.f293913e), Long.valueOf(jVar.f293913e)) && oy0.f.a(this.f293914f, jVar.f293914f) && oy0.f.a(this.f293915g, jVar.f293915g) && oy0.f.a(this.f293916h, jVar.f293916h) && oy0.f.a(this.f293917i, jVar.f293917i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f293912d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f293913e);
            m mVar = this.f293914f;
            if (mVar != null) {
                aVar.i(3, mVar.computeSize());
                this.f293914f.writeFields(aVar);
            }
            String str2 = this.f293915g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f293916h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f293917i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f293912d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.h(2, this.f293913e);
            m mVar2 = this.f293914f;
            if (mVar2 != null) {
                iJ += gl5.a.i(3, mVar2.computeSize());
            }
            String str6 = this.f293915g;
            if (str6 != null) {
                iJ += gl5.a.j(4, str6);
            }
            String str7 = this.f293916h;
            if (str7 != null) {
                iJ += gl5.a.j(5, str7);
            }
            String str8 = this.f293917i;
            return str8 != null ? iJ + gl5.a.j(6, str8) : iJ;
        }
        if (i16 == 2) {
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
        j jVar = (j) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jVar.f293912d = aVar3.k(iIntValue);
                return 0;
            case 2:
                jVar.f293913e = aVar3.i(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    m mVar3 = new m();
                    if (bArr != null && bArr.length > 0) {
                        mVar3.parseFrom(bArr);
                    }
                    jVar.f293914f = mVar3;
                }
                return 0;
            case 4:
                jVar.f293915g = aVar3.k(iIntValue);
                return 0;
            case 5:
                jVar.f293916h = aVar3.k(iIntValue);
                return 0;
            case 6:
                jVar.f293917i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

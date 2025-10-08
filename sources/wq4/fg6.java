package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class fg6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399063d;

    /* renamed from: e, reason: collision with root package name */
    public int f399064e;

    /* renamed from: f, reason: collision with root package name */
    public int f399065f;

    /* renamed from: g, reason: collision with root package name */
    public int f399066g;

    /* renamed from: h, reason: collision with root package name */
    public int f399067h;

    /* renamed from: i, reason: collision with root package name */
    public String f399068i;

    /* renamed from: m, reason: collision with root package name */
    public int f399069m;

    /* renamed from: n, reason: collision with root package name */
    public String f399070n;

    /* renamed from: o, reason: collision with root package name */
    public int f399071o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fg6)) {
            return false;
        }
        fg6 fg6Var = (fg6) fVar;
        return oy0.f.a(this.BaseRequest, fg6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f399063d), Integer.valueOf(fg6Var.f399063d)) && oy0.f.a(Integer.valueOf(this.f399064e), Integer.valueOf(fg6Var.f399064e)) && oy0.f.a(Integer.valueOf(this.f399065f), Integer.valueOf(fg6Var.f399065f)) && oy0.f.a(Integer.valueOf(this.f399066g), Integer.valueOf(fg6Var.f399066g)) && oy0.f.a(Integer.valueOf(this.f399067h), Integer.valueOf(fg6Var.f399067h)) && oy0.f.a(this.f399068i, fg6Var.f399068i) && oy0.f.a(Integer.valueOf(this.f399069m), Integer.valueOf(fg6Var.f399069m)) && oy0.f.a(this.f399070n, fg6Var.f399070n) && oy0.f.a(Integer.valueOf(this.f399071o), Integer.valueOf(fg6Var.f399071o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f399063d);
            aVar.e(3, this.f399064e);
            aVar.e(4, this.f399065f);
            aVar.e(5, this.f399066g);
            aVar.e(6, this.f399067h);
            String str = this.f399068i;
            if (str != null) {
                aVar.j(7, str);
            }
            aVar.e(8, this.f399069m);
            String str2 = this.f399070n;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            aVar.e(11, this.f399071o);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f399063d) + gl5.a.e(3, this.f399064e) + gl5.a.e(4, this.f399065f) + gl5.a.e(5, this.f399066g) + gl5.a.e(6, this.f399067h);
            String str3 = this.f399068i;
            if (str3 != null) {
                i17 += gl5.a.j(7, str3);
            }
            int iE = i17 + gl5.a.e(8, this.f399069m);
            String str4 = this.f399070n;
            if (str4 != null) {
                iE += gl5.a.j(9, str4);
            }
            return iE + gl5.a.e(11, this.f399071o);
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
        fg6 fg6Var = (fg6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    fg6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                fg6Var.f399063d = aVar3.g(iIntValue);
                return 0;
            case 3:
                fg6Var.f399064e = aVar3.g(iIntValue);
                return 0;
            case 4:
                fg6Var.f399065f = aVar3.g(iIntValue);
                return 0;
            case 5:
                fg6Var.f399066g = aVar3.g(iIntValue);
                return 0;
            case 6:
                fg6Var.f399067h = aVar3.g(iIntValue);
                return 0;
            case 7:
                fg6Var.f399068i = aVar3.k(iIntValue);
                return 0;
            case 8:
                fg6Var.f399069m = aVar3.g(iIntValue);
                return 0;
            case 9:
                fg6Var.f399070n = aVar3.k(iIntValue);
                return 0;
            case 10:
            default:
                return -1;
            case 11:
                fg6Var.f399071o = aVar3.g(iIntValue);
                return 0;
        }
    }
}

package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ao extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394928d;

    /* renamed from: i, reason: collision with root package name */
    public rd5 f394933i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f394934m;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f394929e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f394930f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f394931g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f394932h = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f394935n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ao)) {
            return false;
        }
        ao aoVar = (ao) fVar;
        return oy0.f.a(Integer.valueOf(this.f394928d), Integer.valueOf(aoVar.f394928d)) && oy0.f.a(this.f394929e, aoVar.f394929e) && oy0.f.a(this.f394930f, aoVar.f394930f) && oy0.f.a(this.f394931g, aoVar.f394931g) && oy0.f.a(this.f394932h, aoVar.f394932h) && oy0.f.a(this.f394933i, aoVar.f394933i) && oy0.f.a(this.f394934m, aoVar.f394934m) && oy0.f.a(this.f394935n, aoVar.f394935n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f394935n;
        LinkedList linkedList2 = this.f394932h;
        LinkedList linkedList3 = this.f394931g;
        LinkedList linkedList4 = this.f394930f;
        LinkedList linkedList5 = this.f394929e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394928d);
            aVar.g(2, 8, linkedList5);
            aVar.g(3, 8, linkedList4);
            aVar.g(4, 8, linkedList3);
            aVar.g(5, 8, linkedList2);
            rd5 rd5Var = this.f394933i;
            if (rd5Var != null) {
                aVar.i(6, rd5Var.computeSize());
                this.f394933i.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f394934m;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.g(8, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394928d) + 0 + gl5.a.g(2, 8, linkedList5) + gl5.a.g(3, 8, linkedList4) + gl5.a.g(4, 8, linkedList3) + gl5.a.g(5, 8, linkedList2);
            rd5 rd5Var2 = this.f394933i;
            if (rd5Var2 != null) {
                iE += gl5.a.i(6, rd5Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f394934m;
            if (gVar2 != null) {
                iE += gl5.a.b(7, gVar2);
            }
            return iE + gl5.a.g(8, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList5.clear();
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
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
        ao aoVar = (ao) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                aoVar.f394928d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    pk pkVar = new pk();
                    if (bArr2 != null && bArr2.length > 0) {
                        pkVar.parseFrom(bArr2);
                    }
                    aoVar.f394929e.add(pkVar);
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    gv6 gv6Var = new gv6();
                    if (bArr3 != null && bArr3.length > 0) {
                        gv6Var.parseFrom(bArr3);
                    }
                    aoVar.f394930f.add(gv6Var);
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    ob0 ob0Var = new ob0();
                    if (bArr4 != null && bArr4.length > 0) {
                        ob0Var.parseFrom(bArr4);
                    }
                    aoVar.f394931g.add(ob0Var);
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    xy6 xy6Var = new xy6();
                    if (bArr5 != null && bArr5.length > 0) {
                        xy6Var.parseFrom(bArr5);
                    }
                    aoVar.f394932h.add(xy6Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    rd5 rd5Var3 = new rd5();
                    if (bArr6 != null && bArr6.length > 0) {
                        rd5Var3.parseFrom(bArr6);
                    }
                    aoVar.f394933i = rd5Var3;
                }
                return 0;
            case 7:
                aoVar.f394934m = aVar3.d(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    kt4 kt4Var = new kt4();
                    if (bArr7 != null && bArr7.length > 0) {
                        kt4Var.parseFrom(bArr7);
                    }
                    aoVar.f394935n.add(kt4Var);
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f394928d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Type", numValueOf, false);
            eVar.d(jSONObject, "BizResults", this.f394929e, false);
            eVar.d(jSONObject, "WeappResults", this.f394930f, false);
            eVar.d(jSONObject, "DocResults", this.f394931g, false);
            eVar.d(jSONObject, "WidgetResults", this.f394932h, false);
            eVar.d(jSONObject, "ReportInfo", this.f394933i, false);
            eVar.d(jSONObject, "DebugInfo", this.f394934m, false);
            eVar.d(jSONObject, "PardusResults", this.f394935n, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

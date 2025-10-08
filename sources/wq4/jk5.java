package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class jk5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f402489d;

    /* renamed from: e, reason: collision with root package name */
    public String f402490e;

    /* renamed from: f, reason: collision with root package name */
    public sv3 f402491f;

    /* renamed from: g, reason: collision with root package name */
    public int f402492g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f402493h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jk5)) {
            return false;
        }
        jk5 jk5Var = (jk5) fVar;
        return oy0.f.a(Long.valueOf(this.f402489d), Long.valueOf(jk5Var.f402489d)) && oy0.f.a(this.f402490e, jk5Var.f402490e) && oy0.f.a(this.f402491f, jk5Var.f402491f) && oy0.f.a(Integer.valueOf(this.f402492g), Integer.valueOf(jk5Var.f402492g)) && oy0.f.a(this.f402493h, jk5Var.f402493h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402493h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f402489d);
            String str = this.f402490e;
            if (str != null) {
                aVar.j(2, str);
            }
            sv3 sv3Var = this.f402491f;
            if (sv3Var != null) {
                aVar.i(3, sv3Var.computeSize());
                this.f402491f.writeFields(aVar);
            }
            aVar.e(4, this.f402492g);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f402489d) + 0;
            String str2 = this.f402490e;
            if (str2 != null) {
                iH += gl5.a.j(2, str2);
            }
            sv3 sv3Var2 = this.f402491f;
            if (sv3Var2 != null) {
                iH += gl5.a.i(3, sv3Var2.computeSize());
            }
            return iH + gl5.a.e(4, this.f402492g) + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        jk5 jk5Var = (jk5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            jk5Var.f402489d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            jk5Var.f402490e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                sv3 sv3Var3 = new sv3();
                if (bArr2 != null && bArr2.length > 0) {
                    sv3Var3.parseFrom(bArr2);
                }
                jk5Var.f402491f = sv3Var3;
            }
            return 0;
        }
        if (iIntValue == 4) {
            jk5Var.f402492g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            ej6 ej6Var = new ej6();
            if (bArr3 != null && bArr3.length > 0) {
                ej6Var.parseFrom(bArr3);
            }
            jk5Var.f402493h.add(ej6Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f402489d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BusinessType", lValueOf, false);
            eVar.d(jSONObject, "KeyWord", this.f402490e, false);
            eVar.d(jSONObject, "Location", this.f402491f, false);
            eVar.d(jSONObject, "RequestSrc", Integer.valueOf(this.f402492g), false);
            eVar.d(jSONObject, "MatchUserList", this.f402493h, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

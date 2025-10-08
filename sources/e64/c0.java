package e64;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f219046d;

    /* renamed from: e */
    public String f219047e;

    /* renamed from: f */
    public String f219048f;

    /* renamed from: g */
    public String f219049g;

    /* renamed from: h */
    public String f219050h;

    /* renamed from: i */
    public int f219051i;

    /* renamed from: m */
    public LinkedList f219052m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) fVar;
        return oy0.f.a(Integer.valueOf(this.f219046d), Integer.valueOf(c0Var.f219046d)) && oy0.f.a(this.f219047e, c0Var.f219047e) && oy0.f.a(this.f219048f, c0Var.f219048f) && oy0.f.a(this.f219049g, c0Var.f219049g) && oy0.f.a(this.f219050h, c0Var.f219050h) && oy0.f.a(Integer.valueOf(this.f219051i), Integer.valueOf(c0Var.f219051i)) && oy0.f.a(this.f219052m, c0Var.f219052m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f219046d);
            String str = this.f219047e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f219048f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f219049g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f219050h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f219051i);
            aVar.g(21, 8, this.f219052m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f219046d) + 0;
            String str5 = this.f219047e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f219048f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f219049g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f219050h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            return iE + gl5.a.e(6, this.f219051i) + gl5.a.g(21, 8, this.f219052m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f219052m.clear();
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
        c0 c0Var = (c0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 21) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                j0 j0Var = new j0();
                if (bArr2 != null && bArr2.length > 0) {
                    j0Var.parseFrom(bArr2);
                }
                c0Var.f219052m.add(j0Var);
            }
            return 0;
        }
        switch (iIntValue) {
            case 1:
                c0Var.f219046d = aVar3.g(iIntValue);
                return 0;
            case 2:
                c0Var.f219047e = aVar3.k(iIntValue);
                return 0;
            case 3:
                c0Var.f219048f = aVar3.k(iIntValue);
                return 0;
            case 4:
                c0Var.f219049g = aVar3.k(iIntValue);
                return 0;
            case 5:
                c0Var.f219050h = aVar3.k(iIntValue);
                return 0;
            case 6:
                c0Var.f219051i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f219046d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "uin", numValueOf, false);
            eVar.d(jSONObject, "sourceId", this.f219047e, false);
            eVar.d(jSONObject, "sourceActivityId", this.f219048f, false);
            eVar.d(jSONObject, "sourceName", this.f219049g, false);
            eVar.d(jSONObject, "sourceIcon", this.f219050h, false);
            eVar.d(jSONObject, "createTime", Integer.valueOf(this.f219051i), false);
            eVar.d(jSONObject, "jumps", this.f219052m, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class em extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public xa1 f398283d;

    /* renamed from: e */
    public boolean f398284e;

    /* renamed from: f */
    public int f398285f;

    /* renamed from: g */
    public boolean f398286g;

    /* renamed from: h */
    public boolean f398287h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof em)) {
            return false;
        }
        em emVar = (em) fVar;
        return oy0.f.a(this.f398283d, emVar.f398283d) && oy0.f.a(Boolean.valueOf(this.f398284e), Boolean.valueOf(emVar.f398284e)) && oy0.f.a(Integer.valueOf(this.f398285f), Integer.valueOf(emVar.f398285f)) && oy0.f.a(Boolean.valueOf(this.f398286g), Boolean.valueOf(emVar.f398286g)) && oy0.f.a(Boolean.valueOf(this.f398287h), Boolean.valueOf(emVar.f398287h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xa1 xa1Var = this.f398283d;
            if (xa1Var != null) {
                aVar.i(1, xa1Var.computeSize());
                this.f398283d.writeFields(aVar);
            }
            aVar.a(2, this.f398284e);
            aVar.e(3, this.f398285f);
            aVar.a(4, this.f398286g);
            aVar.a(5, this.f398287h);
            return 0;
        }
        if (i16 == 1) {
            xa1 xa1Var2 = this.f398283d;
            return (xa1Var2 != null ? 0 + gl5.a.i(1, xa1Var2.computeSize()) : 0) + gl5.a.a(2, this.f398284e) + gl5.a.e(3, this.f398285f) + gl5.a.a(4, this.f398286g) + gl5.a.a(5, this.f398287h);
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
        em emVar = (em) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                xa1 xa1Var3 = new xa1();
                if (bArr != null && bArr.length > 0) {
                    xa1Var3.parseFrom(bArr);
                }
                emVar.f398283d = xa1Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            emVar.f398284e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            emVar.f398285f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            emVar.f398286g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        emVar.f398287h = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            xa1 xa1Var = this.f398283d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, oa.b.SOURCE, xa1Var, false);
            eVar.d(jSONObject, "isLocal", Boolean.valueOf(this.f398284e), false);
            eVar.d(jSONObject, "likeCount", Integer.valueOf(this.f398285f), false);
            eVar.d(jSONObject, "selfLike", Boolean.valueOf(this.f398286g), false);
            eVar.d(jSONObject, "selfOp", Boolean.valueOf(this.f398287h), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

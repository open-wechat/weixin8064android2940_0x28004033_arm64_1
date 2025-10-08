package e64;

import java.util.LinkedList;
import org.json.JSONObject;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class k1 extends yf5 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f219206e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f219207f;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f219205d = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f219208g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) fVar;
        return oy0.f.a(this.BaseResponse, k1Var.BaseResponse) && oy0.f.a(this.f219205d, k1Var.f219205d) && oy0.f.a(this.f219206e, k1Var.f219206e) && oy0.f.a(Boolean.valueOf(this.f219207f), Boolean.valueOf(k1Var.f219207f)) && oy0.f.a(this.f219208g, k1Var.f219208g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219208g;
        LinkedList linkedList2 = this.f219205d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            com.tencent.mm.protobuf.g gVar = this.f219206e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.a(4, this.f219207f);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList2);
            com.tencent.mm.protobuf.g gVar2 = this.f219206e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            return i17 + gl5.a.a(4, this.f219207f) + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        k1 k1Var = (k1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                k1Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                b2 b2Var = new b2();
                if (bArr3 != null && bArr3.length > 0) {
                    b2Var.parseFrom(bArr3);
                }
                k1Var.f219205d.add(b2Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            k1Var.f219206e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            k1Var.f219207f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            l2 l2Var = new l2();
            if (bArr4 != null && bArr4.length > 0) {
                l2Var.parseFrom(bArr4);
            }
            k1Var.f219208g.add(l2Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "likeds", this.f219205d, false);
            eVar.d(jSONObject, "context", this.f219206e, false);
            eVar.d(jSONObject, "continue_flag", Boolean.valueOf(this.f219207f), false);
            eVar.d(jSONObject, "referenceds", this.f219208g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

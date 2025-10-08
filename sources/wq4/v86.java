package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class v86 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f412341d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f412342e;

    /* renamed from: f, reason: collision with root package name */
    public int f412343f;

    /* renamed from: g, reason: collision with root package name */
    public int f412344g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f412345h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v86)) {
            return false;
        }
        v86 v86Var = (v86) fVar;
        return oy0.f.a(this.BaseResponse, v86Var.BaseResponse) && oy0.f.a(this.f412341d, v86Var.f412341d) && oy0.f.a(Integer.valueOf(this.f412342e), Integer.valueOf(v86Var.f412342e)) && oy0.f.a(Integer.valueOf(this.f412343f), Integer.valueOf(v86Var.f412343f)) && oy0.f.a(Integer.valueOf(this.f412344g), Integer.valueOf(v86Var.f412344g)) && oy0.f.a(Boolean.valueOf(this.f412345h), Boolean.valueOf(v86Var.f412345h));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.v86.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412341d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f412342e);
            aVar.e(4, this.f412343f);
            aVar.e(5, this.f412344g);
            aVar.a(9, this.f412345h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f412342e) + gl5.a.e(4, this.f412343f) + gl5.a.e(5, this.f412344g) + gl5.a.a(9, this.f412345h);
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
        v86 v86Var = (v86) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                v86Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                x86 x86Var = new x86();
                if (bArr3 != null && bArr3.length > 0) {
                    x86Var.parseFrom(bArr3);
                }
                v86Var.f412341d.add(x86Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            v86Var.f412342e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            v86Var.f412343f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            v86Var.f412344g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 9) {
            return -1;
        }
        v86Var.f412345h = aVar3.c(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, true);
            eVar.d(jSONObject, "biz_info_list", this.f412341d, true);
            eVar.d(jSONObject, "display_ctrl_flag", Integer.valueOf(this.f412342e), true);
            eVar.d(jSONObject, "server_rank_often_read_biz", Integer.valueOf(this.f412343f), true);
            eVar.d(jSONObject, "green_point_stay_time_in_sec", Integer.valueOf(this.f412344g), true);
            eVar.d(jSONObject, "show_finder_live", Boolean.valueOf(this.f412345h), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

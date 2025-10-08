package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class pk4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public c20 f407409d;

    /* renamed from: e, reason: collision with root package name */
    public int f407410e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f407411f;

    /* renamed from: g, reason: collision with root package name */
    public int f407412g;

    /* renamed from: h, reason: collision with root package name */
    public String f407413h;

    /* renamed from: i, reason: collision with root package name */
    public int f407414i;

    /* renamed from: m, reason: collision with root package name */
    public long f407415m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pk4)) {
            return false;
        }
        pk4 pk4Var = (pk4) fVar;
        return oy0.f.a(this.f407409d, pk4Var.f407409d) && oy0.f.a(Integer.valueOf(this.f407410e), Integer.valueOf(pk4Var.f407410e)) && oy0.f.a(this.f407411f, pk4Var.f407411f) && oy0.f.a(Integer.valueOf(this.f407412g), Integer.valueOf(pk4Var.f407412g)) && oy0.f.a(this.f407413h, pk4Var.f407413h) && oy0.f.a(Integer.valueOf(this.f407414i), Integer.valueOf(pk4Var.f407414i)) && oy0.f.a(Long.valueOf(this.f407415m), Long.valueOf(pk4Var.f407415m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c20 c20Var = this.f407409d;
            if (c20Var != null) {
                aVar.i(1, c20Var.computeSize());
                this.f407409d.writeFields(aVar);
            }
            aVar.e(2, this.f407410e);
            nh5 nh5Var = this.f407411f;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f407411f.writeFields(aVar);
            }
            aVar.e(4, this.f407412g);
            String str = this.f407413h;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f407414i);
            aVar.h(7, this.f407415m);
            return 0;
        }
        if (i16 == 1) {
            c20 c20Var2 = this.f407409d;
            int i17 = (c20Var2 != null ? 0 + gl5.a.i(1, c20Var2.computeSize()) : 0) + gl5.a.e(2, this.f407410e);
            nh5 nh5Var2 = this.f407411f;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(3, nh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f407412g);
            String str2 = this.f407413h;
            if (str2 != null) {
                iE += gl5.a.j(5, str2);
            }
            return iE + gl5.a.e(6, this.f407414i) + gl5.a.h(7, this.f407415m);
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
        pk4 pk4Var = (pk4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    c20 c20Var3 = new c20();
                    if (bArr != null && bArr.length > 0) {
                        c20Var3.parseFrom(bArr);
                    }
                    pk4Var.f407409d = c20Var3;
                }
                return 0;
            case 2:
                pk4Var.f407410e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    pk4Var.f407411f = nh5Var3;
                }
                return 0;
            case 4:
                pk4Var.f407412g = aVar3.g(iIntValue);
                return 0;
            case 5:
                pk4Var.f407413h = aVar3.k(iIntValue);
                return 0;
            case 6:
                pk4Var.f407414i = aVar3.g(iIntValue);
                return 0;
            case 7:
                pk4Var.f407415m = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            c20 c20Var = this.f407409d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Oplog", c20Var, false);
            eVar.d(jSONObject, "Selector", Integer.valueOf(this.f407410e), false);
            eVar.d(jSONObject, "KeyBuf", this.f407411f, false);
            eVar.d(jSONObject, "Scene", Integer.valueOf(this.f407412g), false);
            eVar.d(jSONObject, "DeviceType", this.f407413h, false);
            eVar.d(jSONObject, "SyncMsgDigest", Integer.valueOf(this.f407414i), false);
            eVar.d(jSONObject, "prev_download_flag", Long.valueOf(this.f407415m), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ob0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ag5 f406404d;

    /* renamed from: e, reason: collision with root package name */
    public String f406405e;

    /* renamed from: f, reason: collision with root package name */
    public String f406406f;

    /* renamed from: g, reason: collision with root package name */
    public int f406407g;

    /* renamed from: h, reason: collision with root package name */
    public String f406408h;

    /* renamed from: i, reason: collision with root package name */
    public String f406409i;

    /* renamed from: m, reason: collision with root package name */
    public int f406410m;

    /* renamed from: n, reason: collision with root package name */
    public String f406411n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ob0)) {
            return false;
        }
        ob0 ob0Var = (ob0) fVar;
        return oy0.f.a(this.f406404d, ob0Var.f406404d) && oy0.f.a(this.f406405e, ob0Var.f406405e) && oy0.f.a(this.f406406f, ob0Var.f406406f) && oy0.f.a(Integer.valueOf(this.f406407g), Integer.valueOf(ob0Var.f406407g)) && oy0.f.a(this.f406408h, ob0Var.f406408h) && oy0.f.a(this.f406409i, ob0Var.f406409i) && oy0.f.a(Integer.valueOf(this.f406410m), Integer.valueOf(ob0Var.f406410m)) && oy0.f.a(this.f406411n, ob0Var.f406411n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ag5 ag5Var = this.f406404d;
            if (ag5Var != null) {
                aVar.i(1, ag5Var.computeSize());
                this.f406404d.writeFields(aVar);
            }
            String str = this.f406405e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f406406f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f406407g);
            String str3 = this.f406408h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f406409i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f406410m);
            String str5 = this.f406411n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            ag5 ag5Var2 = this.f406404d;
            int i17 = ag5Var2 != null ? 0 + gl5.a.i(1, ag5Var2.computeSize()) : 0;
            String str6 = this.f406405e;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f406406f;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            int iE = i17 + gl5.a.e(4, this.f406407g);
            String str8 = this.f406408h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            String str9 = this.f406409i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            int iE2 = iE + gl5.a.e(7, this.f406410m);
            String str10 = this.f406411n;
            return str10 != null ? iE2 + gl5.a.j(8, str10) : iE2;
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
        ob0 ob0Var = (ob0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    ag5 ag5Var3 = new ag5();
                    if (bArr != null && bArr.length > 0) {
                        ag5Var3.parseFrom(bArr);
                    }
                    ob0Var.f406404d = ag5Var3;
                }
                return 0;
            case 2:
                ob0Var.f406405e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ob0Var.f406406f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ob0Var.f406407g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ob0Var.f406408h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ob0Var.f406409i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ob0Var.f406410m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ob0Var.f406411n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            ag5 ag5Var = this.f406404d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "CommContent", ag5Var, false);
            eVar.d(jSONObject, "JumpUrl", this.f406405e, false);
            eVar.d(jSONObject, "Date", this.f406406f, false);
            eVar.d(jSONObject, "JumpType", Integer.valueOf(this.f406407g), false);
            eVar.d(jSONObject, "UserName", this.f406408h, false);
            eVar.d(jSONObject, "WeappPath", this.f406409i, false);
            eVar.d(jSONObject, "WeappVersion", Integer.valueOf(this.f406410m), false);
            eVar.d(jSONObject, "SceneNote", this.f406411n, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

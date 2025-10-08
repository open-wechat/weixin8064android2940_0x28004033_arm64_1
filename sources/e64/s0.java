package e64;

import com.google.android.gms.dynamite.ProviderConstants;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class s0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f219329d;

    /* renamed from: e */
    public String f219330e;

    /* renamed from: f */
    public long f219331f;

    /* renamed from: g */
    public int f219332g;

    /* renamed from: h */
    public int f219333h;

    /* renamed from: i */
    public String f219334i;

    /* renamed from: m */
    public final LinkedList f219335m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) fVar;
        return oy0.f.a(Long.valueOf(this.f219329d), Long.valueOf(s0Var.f219329d)) && oy0.f.a(this.f219330e, s0Var.f219330e) && oy0.f.a(Long.valueOf(this.f219331f), Long.valueOf(s0Var.f219331f)) && oy0.f.a(Integer.valueOf(this.f219332g), Integer.valueOf(s0Var.f219332g)) && oy0.f.a(Integer.valueOf(this.f219333h), Integer.valueOf(s0Var.f219333h)) && oy0.f.a(this.f219334i, s0Var.f219334i) && oy0.f.a(this.f219335m, s0Var.f219335m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219335m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f219329d);
            String str = this.f219330e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f219331f);
            aVar.e(4, this.f219332g);
            aVar.e(5, this.f219333h);
            String str2 = this.f219334i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.g(7, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f219329d) + 0;
            String str3 = this.f219330e;
            if (str3 != null) {
                iH += gl5.a.j(2, str3);
            }
            int iH2 = iH + gl5.a.h(3, this.f219331f) + gl5.a.e(4, this.f219332g) + gl5.a.e(5, this.f219333h);
            String str4 = this.f219334i;
            if (str4 != null) {
                iH2 += gl5.a.j(6, str4);
            }
            return iH2 + gl5.a.g(7, 8, linkedList);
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
        s0 s0Var = (s0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                s0Var.f219329d = aVar3.i(iIntValue);
                return 0;
            case 2:
                s0Var.f219330e = aVar3.k(iIntValue);
                return 0;
            case 3:
                s0Var.f219331f = aVar3.i(iIntValue);
                return 0;
            case 4:
                s0Var.f219332g = aVar3.g(iIntValue);
                return 0;
            case 5:
                s0Var.f219333h = aVar3.g(iIntValue);
                return 0;
            case 6:
                s0Var.f219334i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    t0 t0Var = new t0();
                    if (bArr2 != null && bArr2.length > 0) {
                        t0Var.parseFrom(bArr2);
                    }
                    s0Var.f219335m.add(t0Var);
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
            Long lValueOf = Long.valueOf(this.f219329d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "uid", lValueOf, false);
            eVar.d(jSONObject, "sub_id", this.f219330e, false);
            eVar.d(jSONObject, ProviderConstants.API_COLNAME_FEATURE_VERSION, Long.valueOf(this.f219331f), false);
            eVar.d(jSONObject, "create_time", Integer.valueOf(this.f219332g), false);
            eVar.d(jSONObject, "update_time", Integer.valueOf(this.f219333h), false);
            eVar.d(jSONObject, "description", this.f219334i, false);
            eVar.d(jSONObject, "templates", this.f219335m, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

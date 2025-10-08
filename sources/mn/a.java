package mn;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import org.json.JSONObject;
import oy0.e;

/* loaded from: classes7.dex */
public class a extends f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f305921d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f305922e;

    /* renamed from: f, reason: collision with root package name */
    public int f305923f;

    /* renamed from: g, reason: collision with root package name */
    public int f305924g;

    /* renamed from: h, reason: collision with root package name */
    public int f305925h;

    /* renamed from: i, reason: collision with root package name */
    public String f305926i;

    /* renamed from: m, reason: collision with root package name */
    public int f305927m;

    /* renamed from: n, reason: collision with root package name */
    public int f305928n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(this.f305921d, aVar.f305921d) && oy0.f.a(Integer.valueOf(this.f305922e), Integer.valueOf(aVar.f305922e)) && oy0.f.a(Integer.valueOf(this.f305923f), Integer.valueOf(aVar.f305923f)) && oy0.f.a(Integer.valueOf(this.f305924g), Integer.valueOf(aVar.f305924g)) && oy0.f.a(Integer.valueOf(this.f305925h), Integer.valueOf(aVar.f305925h)) && oy0.f.a(this.f305926i, aVar.f305926i) && oy0.f.a(Integer.valueOf(this.f305927m), Integer.valueOf(aVar.f305927m)) && oy0.f.a(Integer.valueOf(this.f305928n), Integer.valueOf(aVar.f305928n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f305921d);
            aVar.e(2, this.f305922e);
            aVar.e(3, this.f305923f);
            aVar.e(4, this.f305924g);
            aVar.e(5, this.f305925h);
            String str = this.f305926i;
            if (str != null) {
                aVar.j(6, str);
            }
            aVar.e(7, this.f305927m);
            aVar.e(8, this.f305928n);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f305921d) + 0 + gl5.a.e(2, this.f305922e) + gl5.a.e(3, this.f305923f) + gl5.a.e(4, this.f305924g) + gl5.a.e(5, this.f305925h);
            String str2 = this.f305926i;
            if (str2 != null) {
                iG += gl5.a.j(6, str2);
            }
            return iG + gl5.a.e(7, this.f305927m) + gl5.a.e(8, this.f305928n);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f305921d.clear();
            hl5.a aVar2 = new hl5.a(bArr, f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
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
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    b bVar = new b();
                    if (bArr2 != null && bArr2.length > 0) {
                        bVar.parseFrom(bArr2);
                    }
                    aVar4.f305921d.add(bVar);
                }
                return 0;
            case 2:
                aVar4.f305922e = aVar3.g(iIntValue);
                return 0;
            case 3:
                aVar4.f305923f = aVar3.g(iIntValue);
                return 0;
            case 4:
                aVar4.f305924g = aVar3.g(iIntValue);
                return 0;
            case 5:
                aVar4.f305925h = aVar3.g(iIntValue);
                return 0;
            case 6:
                aVar4.f305926i = aVar3.k(iIntValue);
                return 0;
            case 7:
                aVar4.f305927m = aVar3.g(iIntValue);
                return 0;
            case 8:
                aVar4.f305928n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            LinkedList linkedList = this.f305921d;
            e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "list", linkedList, false);
            eVar.d(jSONObject, "flag", Integer.valueOf(this.f305922e), false);
            eVar.d(jSONObject, "type", Integer.valueOf(this.f305923f), false);
            eVar.d(jSONObject, "status", Integer.valueOf(this.f305924g), false);
            eVar.d(jSONObject, "maxCount", Integer.valueOf(this.f305925h), false);
            eVar.d(jSONObject, "upgrader", this.f305926i, false);
            eVar.d(jSONObject, "oldVer", Integer.valueOf(this.f305927m), false);
            eVar.d(jSONObject, "newVer", Integer.valueOf(this.f305928n), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

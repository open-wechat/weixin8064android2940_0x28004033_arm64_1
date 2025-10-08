package mn;

import com.tencent.mm.protobuf.f;
import org.json.JSONObject;
import oy0.e;

/* loaded from: classes7.dex */
public class b extends f {

    /* renamed from: d, reason: collision with root package name */
    public String f305929d;

    /* renamed from: e, reason: collision with root package name */
    public String f305930e;

    /* renamed from: f, reason: collision with root package name */
    public int f305931f;

    /* renamed from: g, reason: collision with root package name */
    public String f305932g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.f305929d, bVar.f305929d) && oy0.f.a(this.f305930e, bVar.f305930e) && oy0.f.a(Integer.valueOf(this.f305931f), Integer.valueOf(bVar.f305931f)) && oy0.f.a(this.f305932g, bVar.f305932g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f305929d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f305930e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f305931f);
            String str3 = this.f305932g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f305929d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f305930e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f305931f);
            String str6 = this.f305932g;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bVar.f305929d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            bVar.f305930e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            bVar.f305931f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        bVar.f305932g = aVar3.k(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f305929d;
            e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "userName", str, false);
            eVar.d(jSONObject, "displayName", this.f305930e, false);
            eVar.d(jSONObject, "roomFlag", Integer.valueOf(this.f305931f), false);
            eVar.d(jSONObject, "inviterUserName", this.f305932g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

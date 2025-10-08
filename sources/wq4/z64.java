package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class z64 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415765d;

    /* renamed from: e, reason: collision with root package name */
    public String f415766e;

    /* renamed from: f, reason: collision with root package name */
    public long f415767f;

    /* renamed from: g, reason: collision with root package name */
    public long f415768g;

    /* renamed from: h, reason: collision with root package name */
    public String f415769h;

    /* renamed from: i, reason: collision with root package name */
    public int f415770i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z64)) {
            return false;
        }
        z64 z64Var = (z64) fVar;
        return oy0.f.a(Integer.valueOf(this.f415765d), Integer.valueOf(z64Var.f415765d)) && oy0.f.a(this.f415766e, z64Var.f415766e) && oy0.f.a(Long.valueOf(this.f415767f), Long.valueOf(z64Var.f415767f)) && oy0.f.a(Long.valueOf(this.f415768g), Long.valueOf(z64Var.f415768g)) && oy0.f.a(this.f415769h, z64Var.f415769h) && oy0.f.a(Integer.valueOf(this.f415770i), Integer.valueOf(z64Var.f415770i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415765d);
            String str = this.f415766e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f415767f);
            aVar.h(4, this.f415768g);
            String str2 = this.f415769h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f415770i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415765d) + 0;
            String str3 = this.f415766e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            int iH = iE + gl5.a.h(3, this.f415767f) + gl5.a.h(4, this.f415768g);
            String str4 = this.f415769h;
            if (str4 != null) {
                iH += gl5.a.j(5, str4);
            }
            return iH + gl5.a.e(6, this.f415770i);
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
        z64 z64Var = (z64) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                z64Var.f415765d = aVar3.g(iIntValue);
                return 0;
            case 2:
                z64Var.f415766e = aVar3.k(iIntValue);
                return 0;
            case 3:
                z64Var.f415767f = aVar3.i(iIntValue);
                return 0;
            case 4:
                z64Var.f415768g = aVar3.i(iIntValue);
                return 0;
            case 5:
                z64Var.f415769h = aVar3.k(iIntValue);
                return 0;
            case 6:
                z64Var.f415770i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f415765d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, numValueOf, false);
            eVar.d(jSONObject, "Json", this.f415766e, false);
            eVar.d(jSONObject, "CacheSecond", Long.valueOf(this.f415767f), false);
            eVar.d(jSONObject, "LastCacheSecond", Long.valueOf(this.f415768g), false);
            eVar.d(jSONObject, "SearchID", this.f415769h, false);
            eVar.d(jSONObject, "Type", Integer.valueOf(this.f415770i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

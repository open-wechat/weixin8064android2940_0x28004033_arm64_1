package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class ha6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f400687d;

    /* renamed from: e, reason: collision with root package name */
    public String f400688e;

    /* renamed from: f, reason: collision with root package name */
    public int f400689f;

    /* renamed from: g, reason: collision with root package name */
    public int f400690g;

    /* renamed from: h, reason: collision with root package name */
    public int f400691h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f400692i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public boolean f400693m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f400694n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ha6)) {
            return false;
        }
        ha6 ha6Var = (ha6) fVar;
        return oy0.f.a(Integer.valueOf(this.f400687d), Integer.valueOf(ha6Var.f400687d)) && oy0.f.a(this.f400688e, ha6Var.f400688e) && oy0.f.a(Integer.valueOf(this.f400689f), Integer.valueOf(ha6Var.f400689f)) && oy0.f.a(Integer.valueOf(this.f400690g), Integer.valueOf(ha6Var.f400690g)) && oy0.f.a(Integer.valueOf(this.f400691h), Integer.valueOf(ha6Var.f400691h)) && oy0.f.a(this.f400692i, ha6Var.f400692i) && oy0.f.a(Boolean.valueOf(this.f400693m), Boolean.valueOf(ha6Var.f400693m)) && oy0.f.a(Boolean.valueOf(this.f400694n), Boolean.valueOf(ha6Var.f400694n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400692i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f400687d);
            String str = this.f400688e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f400689f);
            aVar.e(4, this.f400690g);
            aVar.e(5, this.f400691h);
            aVar.g(6, 8, linkedList);
            aVar.a(7, this.f400693m);
            aVar.a(8, this.f400694n);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f400687d) + 0;
            String str2 = this.f400688e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f400689f) + gl5.a.e(4, this.f400690g) + gl5.a.e(5, this.f400691h) + gl5.a.g(6, 8, linkedList) + gl5.a.a(7, this.f400693m) + gl5.a.a(8, this.f400694n);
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
        ha6 ha6Var = (ha6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ha6Var.f400687d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ha6Var.f400688e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ha6Var.f400689f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ha6Var.f400690g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ha6Var.f400691h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ma6 ma6Var = new ma6();
                    if (bArr2 != null && bArr2.length > 0) {
                        ma6Var.parseFrom(bArr2);
                    }
                    ha6Var.f400692i.add(ma6Var);
                }
                return 0;
            case 7:
                ha6Var.f400693m = aVar3.c(iIntValue);
                return 0;
            case 8:
                ha6Var.f400694n = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f400687d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "videoSecondType", numValueOf, false);
            eVar.d(jSONObject, "originVideoId", this.f400688e, false);
            eVar.d(jSONObject, "insertPos", Integer.valueOf(this.f400689f), false);
            eVar.d(jSONObject, "requestDuration", Integer.valueOf(this.f400690g), false);
            eVar.d(jSONObject, "requestPercent", Integer.valueOf(this.f400691h), false);
            eVar.d(jSONObject, "secondVideoInfoList", this.f400692i, false);
            eVar.d(jSONObject, "isRequest", Boolean.valueOf(this.f400693m), false);
            eVar.d(jSONObject, "isShow", Boolean.valueOf(this.f400694n), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

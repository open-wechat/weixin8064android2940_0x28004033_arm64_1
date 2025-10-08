package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ku6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public double f403467d;

    /* renamed from: e, reason: collision with root package name */
    public double f403468e;

    /* renamed from: f, reason: collision with root package name */
    public String f403469f;

    /* renamed from: g, reason: collision with root package name */
    public int f403470g;

    /* renamed from: h, reason: collision with root package name */
    public String f403471h;

    /* renamed from: i, reason: collision with root package name */
    public int f403472i;

    /* renamed from: m, reason: collision with root package name */
    public LinkedList f403473m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ku6)) {
            return false;
        }
        ku6 ku6Var = (ku6) fVar;
        return oy0.f.a(this.BaseRequest, ku6Var.BaseRequest) && oy0.f.a(Double.valueOf(this.f403467d), Double.valueOf(ku6Var.f403467d)) && oy0.f.a(Double.valueOf(this.f403468e), Double.valueOf(ku6Var.f403468e)) && oy0.f.a(this.f403469f, ku6Var.f403469f) && oy0.f.a(Integer.valueOf(this.f403470g), Integer.valueOf(ku6Var.f403470g)) && oy0.f.a(this.f403471h, ku6Var.f403471h) && oy0.f.a(Integer.valueOf(this.f403472i), Integer.valueOf(ku6Var.f403472i)) && oy0.f.a(this.f403473m, ku6Var.f403473m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.c(2, this.f403467d);
            aVar.c(3, this.f403468e);
            String str = this.f403469f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f403470g);
            String str2 = this.f403471h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f403472i);
            aVar.g(8, 8, this.f403473m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.c(2, this.f403467d) + gl5.a.c(3, this.f403468e);
            String str3 = this.f403469f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            int iE = i17 + gl5.a.e(5, this.f403470g);
            String str4 = this.f403471h;
            if (str4 != null) {
                iE += gl5.a.j(6, str4);
            }
            return iE + gl5.a.e(7, this.f403472i) + gl5.a.g(8, 8, this.f403473m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f403473m.clear();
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
        ku6 ku6Var = (ku6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    ku6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ku6Var.f403467d = aVar3.e(iIntValue);
                return 0;
            case 3:
                ku6Var.f403468e = aVar3.e(iIntValue);
                return 0;
            case 4:
                ku6Var.f403469f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ku6Var.f403470g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ku6Var.f403471h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ku6Var.f403472i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    sj6 sj6Var = new sj6();
                    if (bArr3 != null && bArr3.length > 0) {
                        sj6Var.parseFrom(bArr3);
                    }
                    ku6Var.f403473m.add(sj6Var);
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
            jd jdVar = this.BaseRequest;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseRequest", jdVar, false);
            eVar.d(jSONObject, "locationX", Double.valueOf(this.f403467d), false);
            eVar.d(jSONObject, "locationY", Double.valueOf(this.f403468e), false);
            eVar.d(jSONObject, TPReportKeys.LiveExKeys.LIVE_EX_NET_TYPE, this.f403469f, false);
            eVar.d(jSONObject, "h5Version", Integer.valueOf(this.f403470g), false);
            eVar.d(jSONObject, "sessionId", this.f403471h, false);
            eVar.d(jSONObject, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f403472i), false);
            eVar.d(jSONObject, "ExtReqParams", this.f403473m, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

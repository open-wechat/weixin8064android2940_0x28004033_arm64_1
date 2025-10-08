package wq4;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ie5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f401514d;

    /* renamed from: e, reason: collision with root package name */
    public String f401515e;

    /* renamed from: f, reason: collision with root package name */
    public me5 f401516f;

    /* renamed from: g, reason: collision with root package name */
    public int f401517g;

    /* renamed from: h, reason: collision with root package name */
    public long f401518h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f401519i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public long f401520m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ie5)) {
            return false;
        }
        ie5 ie5Var = (ie5) fVar;
        return oy0.f.a(this.BaseRequest, ie5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f401514d), Integer.valueOf(ie5Var.f401514d)) && oy0.f.a(this.f401515e, ie5Var.f401515e) && oy0.f.a(this.f401516f, ie5Var.f401516f) && oy0.f.a(Integer.valueOf(this.f401517g), Integer.valueOf(ie5Var.f401517g)) && oy0.f.a(Long.valueOf(this.f401518h), Long.valueOf(ie5Var.f401518h)) && oy0.f.a(this.f401519i, ie5Var.f401519i) && oy0.f.a(Long.valueOf(this.f401520m), Long.valueOf(ie5Var.f401520m));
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
            aVar.e(2, this.f401514d);
            String str = this.f401515e;
            if (str != null) {
                aVar.j(3, str);
            }
            me5 me5Var = this.f401516f;
            if (me5Var != null) {
                aVar.i(4, me5Var.computeSize());
                this.f401516f.writeFields(aVar);
            }
            aVar.e(5, this.f401517g);
            aVar.h(6, this.f401518h);
            aVar.g(7, 8, this.f401519i);
            aVar.h(8, this.f401520m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f401514d);
            String str2 = this.f401515e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            me5 me5Var2 = this.f401516f;
            if (me5Var2 != null) {
                i17 += gl5.a.i(4, me5Var2.computeSize());
            }
            return i17 + gl5.a.e(5, this.f401517g) + gl5.a.h(6, this.f401518h) + gl5.a.g(7, 8, this.f401519i) + gl5.a.h(8, this.f401520m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f401519i.clear();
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
        ie5 ie5Var = (ie5) objArr[1];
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
                    ie5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ie5Var.f401514d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ie5Var.f401515e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    me5 me5Var3 = new me5();
                    if (bArr3 != null && bArr3.length > 0) {
                        me5Var3.parseFrom(bArr3);
                    }
                    ie5Var.f401516f = me5Var3;
                }
                return 0;
            case 5:
                ie5Var.f401517g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ie5Var.f401518h = aVar3.i(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    he5 he5Var = new he5();
                    if (bArr4 != null && bArr4.length > 0) {
                        he5Var.parseFrom(bArr4);
                    }
                    ie5Var.f401519i.add(he5Var);
                }
                return 0;
            case 8:
                ie5Var.f401520m = aVar3.i(iIntValue);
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
            eVar.d(jSONObject, "business_id", Integer.valueOf(this.f401514d), false);
            eVar.d(jSONObject, ProviderConstants.API_COLNAME_FEATURE_VERSION, this.f401515e, false);
            eVar.d(jSONObject, "report_time", this.f401516f, false);
            eVar.d(jSONObject, TPDownloadProxyEnum.USER_NETWORK_TYPE, Integer.valueOf(this.f401517g), false);
            eVar.d(jSONObject, "user_mode_flag", Long.valueOf(this.f401518h), false);
            eVar.d(jSONObject, "item_data_list", this.f401519i, false);
            eVar.d(jSONObject, "item_confs_version", Long.valueOf(this.f401520m), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

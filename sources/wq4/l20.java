package wq4;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class l20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f403679d;

    /* renamed from: e, reason: collision with root package name */
    public String f403680e;

    /* renamed from: f, reason: collision with root package name */
    public String f403681f;

    /* renamed from: g, reason: collision with root package name */
    public String f403682g;

    /* renamed from: h, reason: collision with root package name */
    public h20 f403683h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l20)) {
            return false;
        }
        l20 l20Var = (l20) fVar;
        return oy0.f.a(Long.valueOf(this.f403679d), Long.valueOf(l20Var.f403679d)) && oy0.f.a(this.f403680e, l20Var.f403680e) && oy0.f.a(this.f403681f, l20Var.f403681f) && oy0.f.a(this.f403682g, l20Var.f403682g) && oy0.f.a(this.f403683h, l20Var.f403683h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f403679d);
            String str = this.f403680e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f403681f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f403682g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            h20 h20Var = this.f403683h;
            if (h20Var != null) {
                aVar.i(5, h20Var.computeSize());
                this.f403683h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f403679d) + 0;
            String str4 = this.f403680e;
            if (str4 != null) {
                iH += gl5.a.j(2, str4);
            }
            String str5 = this.f403681f;
            if (str5 != null) {
                iH += gl5.a.j(3, str5);
            }
            String str6 = this.f403682g;
            if (str6 != null) {
                iH += gl5.a.j(4, str6);
            }
            h20 h20Var2 = this.f403683h;
            return h20Var2 != null ? iH + gl5.a.i(5, h20Var2.computeSize()) : iH;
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
        l20 l20Var = (l20) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l20Var.f403679d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            l20Var.f403680e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            l20Var.f403681f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            l20Var.f403682g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            h20 h20Var3 = new h20();
            if (bArr != null && bArr.length > 0) {
                h20Var3.parseFrom(bArr);
            }
            l20Var.f403683h = h20Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f403679d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, AppMeasurement.Param.TIMESTAMP, lValueOf, false);
            eVar.d(jSONObject, "objectBuffer", this.f403680e, false);
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_COMMENT, this.f403681f, false);
            eVar.d(jSONObject, "requestId", this.f403682g, false);
            eVar.d(jSONObject, "appInfo", this.f403683h, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

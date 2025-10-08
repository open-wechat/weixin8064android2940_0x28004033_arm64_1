package e64;

import com.google.android.gms.dynamite.ProviderConstants;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class r extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f219318d;

    /* renamed from: e, reason: collision with root package name */
    public l f219319e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f219320f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f219321g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r)) {
            return false;
        }
        r rVar = (r) fVar;
        return oy0.f.a(Long.valueOf(this.f219318d), Long.valueOf(rVar.f219318d)) && oy0.f.a(this.f219319e, rVar.f219319e) && oy0.f.a(this.f219320f, rVar.f219320f) && oy0.f.a(this.f219321g, rVar.f219321g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219321g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f219318d);
            l lVar = this.f219319e;
            if (lVar != null) {
                aVar.i(2, lVar.computeSize());
                this.f219319e.writeFields(aVar);
            }
            aVar.g(3, 1, this.f219320f);
            aVar.g(4, 2, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f219318d) + 0;
            l lVar2 = this.f219319e;
            if (lVar2 != null) {
                iH += gl5.a.i(2, lVar2.computeSize());
            }
            return iH + gl5.a.g(3, 1, this.f219320f) + gl5.a.g(4, 2, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f219320f.clear();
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
        r rVar = (r) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rVar.f219318d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                rVar.f219320f.add(aVar3.k(iIntValue));
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            rVar.f219321g.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            l lVar3 = new l();
            if (bArr2 != null && bArr2.length > 0) {
                lVar3.parseFrom(bArr2);
            }
            rVar.f219319e = lVar3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f219318d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, ProviderConstants.API_COLNAME_FEATURE_VERSION, lValueOf, false);
            eVar.d(jSONObject, "hb_status", this.f219319e, false);
            eVar.d(jSONObject, "whitelist_usernames", this.f219320f, false);
            eVar.d(jSONObject, "whitelist_labels", this.f219321g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

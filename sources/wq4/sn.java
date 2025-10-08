package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class sn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410030d;

    /* renamed from: e, reason: collision with root package name */
    public String f410031e;

    /* renamed from: f, reason: collision with root package name */
    public String f410032f;

    /* renamed from: g, reason: collision with root package name */
    public vn f410033g;

    /* renamed from: h, reason: collision with root package name */
    public wn f410034h;

    /* renamed from: i, reason: collision with root package name */
    public nn f410035i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sn)) {
            return false;
        }
        sn snVar = (sn) fVar;
        return oy0.f.a(this.f410030d, snVar.f410030d) && oy0.f.a(this.f410031e, snVar.f410031e) && oy0.f.a(this.f410032f, snVar.f410032f) && oy0.f.a(this.f410033g, snVar.f410033g) && oy0.f.a(this.f410034h, snVar.f410034h) && oy0.f.a(this.f410035i, snVar.f410035i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410030d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410031e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f410032f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            vn vnVar = this.f410033g;
            if (vnVar != null) {
                aVar.i(4, vnVar.computeSize());
                this.f410033g.writeFields(aVar);
            }
            wn wnVar = this.f410034h;
            if (wnVar != null) {
                aVar.i(5, wnVar.computeSize());
                this.f410034h.writeFields(aVar);
            }
            nn nnVar = this.f410035i;
            if (nnVar != null) {
                aVar.i(6, nnVar.computeSize());
                this.f410035i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f410030d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f410031e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f410032f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            vn vnVar2 = this.f410033g;
            if (vnVar2 != null) {
                iJ += gl5.a.i(4, vnVar2.computeSize());
            }
            wn wnVar2 = this.f410034h;
            if (wnVar2 != null) {
                iJ += gl5.a.i(5, wnVar2.computeSize());
            }
            nn nnVar2 = this.f410035i;
            return nnVar2 != null ? iJ + gl5.a.i(6, nnVar2.computeSize()) : iJ;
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
        sn snVar = (sn) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                snVar.f410030d = aVar3.k(iIntValue);
                return 0;
            case 2:
                snVar.f410031e = aVar3.k(iIntValue);
                return 0;
            case 3:
                snVar.f410032f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    vn vnVar3 = new vn();
                    if (bArr != null && bArr.length > 0) {
                        vnVar3.parseFrom(bArr);
                    }
                    snVar.f410033g = vnVar3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    wn wnVar3 = new wn();
                    if (bArr2 != null && bArr2.length > 0) {
                        wnVar3.parseFrom(bArr2);
                    }
                    snVar.f410034h = wnVar3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    nn nnVar3 = new nn();
                    if (bArr3 != null && bArr3.length > 0) {
                        nnVar3.parseFrom(bArr3);
                    }
                    snVar.f410035i = nnVar3;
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
            String str = this.f410030d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Title", str, false);
            eVar.d(jSONObject, "Desc", this.f410031e, false);
            eVar.d(jSONObject, "ThumbUrl", this.f410032f, false);
            eVar.d(jSONObject, "DetailInfo", this.f410033g, false);
            eVar.d(jSONObject, "ExtendInfo", this.f410034h, false);
            eVar.d(jSONObject, "ActionInfo", this.f410035i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

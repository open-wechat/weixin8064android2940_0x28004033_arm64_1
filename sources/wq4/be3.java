package wq4;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class be3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public xk5 f395493d;

    /* renamed from: e, reason: collision with root package name */
    public nj5 f395494e;

    /* renamed from: f, reason: collision with root package name */
    public mj5 f395495f;

    /* renamed from: g, reason: collision with root package name */
    public cl5 f395496g;

    /* renamed from: h, reason: collision with root package name */
    public dl5 f395497h;

    /* renamed from: i, reason: collision with root package name */
    public ak5 f395498i;

    /* renamed from: m, reason: collision with root package name */
    public bk5 f395499m;

    /* renamed from: n, reason: collision with root package name */
    public xj5 f395500n;

    /* renamed from: o, reason: collision with root package name */
    public lk5 f395501o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof be3)) {
            return false;
        }
        be3 be3Var = (be3) fVar;
        return oy0.f.a(this.BaseResponse, be3Var.BaseResponse) && oy0.f.a(this.f395493d, be3Var.f395493d) && oy0.f.a(this.f395494e, be3Var.f395494e) && oy0.f.a(this.f395495f, be3Var.f395495f) && oy0.f.a(this.f395496g, be3Var.f395496g) && oy0.f.a(this.f395497h, be3Var.f395497h) && oy0.f.a(this.f395498i, be3Var.f395498i) && oy0.f.a(this.f395499m, be3Var.f395499m) && oy0.f.a(this.f395500n, be3Var.f395500n) && oy0.f.a(this.f395501o, be3Var.f395501o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            xk5 xk5Var = this.f395493d;
            if (xk5Var != null) {
                aVar.i(2, xk5Var.computeSize());
                this.f395493d.writeFields(aVar);
            }
            nj5 nj5Var = this.f395494e;
            if (nj5Var != null) {
                aVar.i(3, nj5Var.computeSize());
                this.f395494e.writeFields(aVar);
            }
            mj5 mj5Var = this.f395495f;
            if (mj5Var != null) {
                aVar.i(4, mj5Var.computeSize());
                this.f395495f.writeFields(aVar);
            }
            cl5 cl5Var = this.f395496g;
            if (cl5Var != null) {
                aVar.i(5, cl5Var.computeSize());
                this.f395496g.writeFields(aVar);
            }
            dl5 dl5Var = this.f395497h;
            if (dl5Var != null) {
                aVar.i(6, dl5Var.computeSize());
                this.f395497h.writeFields(aVar);
            }
            ak5 ak5Var = this.f395498i;
            if (ak5Var != null) {
                aVar.i(7, ak5Var.computeSize());
                this.f395498i.writeFields(aVar);
            }
            bk5 bk5Var = this.f395499m;
            if (bk5Var != null) {
                aVar.i(8, bk5Var.computeSize());
                this.f395499m.writeFields(aVar);
            }
            xj5 xj5Var = this.f395500n;
            if (xj5Var != null) {
                aVar.i(9, xj5Var.computeSize());
                this.f395500n.writeFields(aVar);
            }
            lk5 lk5Var = this.f395501o;
            if (lk5Var != null) {
                aVar.i(10, lk5Var.computeSize());
                this.f395501o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            xk5 xk5Var2 = this.f395493d;
            if (xk5Var2 != null) {
                i17 += gl5.a.i(2, xk5Var2.computeSize());
            }
            nj5 nj5Var2 = this.f395494e;
            if (nj5Var2 != null) {
                i17 += gl5.a.i(3, nj5Var2.computeSize());
            }
            mj5 mj5Var2 = this.f395495f;
            if (mj5Var2 != null) {
                i17 += gl5.a.i(4, mj5Var2.computeSize());
            }
            cl5 cl5Var2 = this.f395496g;
            if (cl5Var2 != null) {
                i17 += gl5.a.i(5, cl5Var2.computeSize());
            }
            dl5 dl5Var2 = this.f395497h;
            if (dl5Var2 != null) {
                i17 += gl5.a.i(6, dl5Var2.computeSize());
            }
            ak5 ak5Var2 = this.f395498i;
            if (ak5Var2 != null) {
                i17 += gl5.a.i(7, ak5Var2.computeSize());
            }
            bk5 bk5Var2 = this.f395499m;
            if (bk5Var2 != null) {
                i17 += gl5.a.i(8, bk5Var2.computeSize());
            }
            xj5 xj5Var2 = this.f395500n;
            if (xj5Var2 != null) {
                i17 += gl5.a.i(9, xj5Var2.computeSize());
            }
            lk5 lk5Var2 = this.f395501o;
            return lk5Var2 != null ? i17 + gl5.a.i(10, lk5Var2.computeSize()) : i17;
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
        be3 be3Var = (be3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    be3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    xk5 xk5Var3 = new xk5();
                    if (bArr2 != null && bArr2.length > 0) {
                        xk5Var3.parseFrom(bArr2);
                    }
                    be3Var.f395493d = xk5Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nj5 nj5Var3 = new nj5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nj5Var3.parseFrom(bArr3);
                    }
                    be3Var.f395494e = nj5Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    mj5 mj5Var3 = new mj5();
                    if (bArr4 != null && bArr4.length > 0) {
                        mj5Var3.parseFrom(bArr4);
                    }
                    be3Var.f395495f = mj5Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    cl5 cl5Var3 = new cl5();
                    if (bArr5 != null && bArr5.length > 0) {
                        cl5Var3.parseFrom(bArr5);
                    }
                    be3Var.f395496g = cl5Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    dl5 dl5Var3 = new dl5();
                    if (bArr6 != null && bArr6.length > 0) {
                        dl5Var3.parseFrom(bArr6);
                    }
                    be3Var.f395497h = dl5Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    ak5 ak5Var3 = new ak5();
                    if (bArr7 != null && bArr7.length > 0) {
                        ak5Var3.parseFrom(bArr7);
                    }
                    be3Var.f395498i = ak5Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    bk5 bk5Var3 = new bk5();
                    if (bArr8 != null && bArr8.length > 0) {
                        bk5Var3.parseFrom(bArr8);
                    }
                    be3Var.f395499m = bk5Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    xj5 xj5Var3 = new xj5();
                    if (bArr9 != null && bArr9.length > 0) {
                        xj5Var3.parseFrom(bArr9);
                    }
                    be3Var.f395500n = xj5Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    lk5 lk5Var3 = new lk5();
                    if (bArr10 != null && bArr10.length > 0) {
                        lk5Var3.parseFrom(bArr10);
                    }
                    be3Var.f395501o = lk5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "Context", this.f395493d, false);
            eVar.d(jSONObject, "BrandFeed", this.f395494e, false);
            eVar.d(jSONObject, "BrandProfile", this.f395495f, false);
            eVar.d(jSONObject, "WeappFeed", this.f395496g, false);
            eVar.d(jSONObject, "WeappProfile", this.f395497h, false);
            eVar.d(jSONObject, "FinderProfile", this.f395498i, false);
            eVar.d(jSONObject, "FinderFeed", this.f395499m, false);
            eVar.d(jSONObject, "Emoticon", this.f395500n, false);
            eVar.d(jSONObject, WxaLiteAppInfo.KEY_LITE_APP, this.f395501o, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

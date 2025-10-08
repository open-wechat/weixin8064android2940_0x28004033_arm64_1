package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class xl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f414438d;

    /* renamed from: e, reason: collision with root package name */
    public int f414439e;

    /* renamed from: f, reason: collision with root package name */
    public String f414440f;

    /* renamed from: g, reason: collision with root package name */
    public String f414441g;

    /* renamed from: h, reason: collision with root package name */
    public String f414442h;

    /* renamed from: i, reason: collision with root package name */
    public int f414443i;

    /* renamed from: m, reason: collision with root package name */
    public int f414444m;

    /* renamed from: n, reason: collision with root package name */
    public int f414445n;

    /* renamed from: o, reason: collision with root package name */
    public th1 f414446o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xl)) {
            return false;
        }
        xl xlVar = (xl) fVar;
        return oy0.f.a(Long.valueOf(this.f414438d), Long.valueOf(xlVar.f414438d)) && oy0.f.a(Integer.valueOf(this.f414439e), Integer.valueOf(xlVar.f414439e)) && oy0.f.a(this.f414440f, xlVar.f414440f) && oy0.f.a(this.f414441g, xlVar.f414441g) && oy0.f.a(this.f414442h, xlVar.f414442h) && oy0.f.a(Integer.valueOf(this.f414443i), Integer.valueOf(xlVar.f414443i)) && oy0.f.a(Integer.valueOf(this.f414444m), Integer.valueOf(xlVar.f414444m)) && oy0.f.a(Integer.valueOf(this.f414445n), Integer.valueOf(xlVar.f414445n)) && oy0.f.a(this.f414446o, xlVar.f414446o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f414438d);
            aVar.e(2, this.f414439e);
            String str = this.f414440f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f414441g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f414442h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f414443i);
            aVar.e(7, this.f414444m);
            aVar.e(8, this.f414445n);
            th1 th1Var = this.f414446o;
            if (th1Var != null) {
                aVar.i(9, th1Var.computeSize());
                this.f414446o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f414438d) + 0 + gl5.a.e(2, this.f414439e);
            String str4 = this.f414440f;
            if (str4 != null) {
                iH += gl5.a.j(3, str4);
            }
            String str5 = this.f414441g;
            if (str5 != null) {
                iH += gl5.a.j(4, str5);
            }
            String str6 = this.f414442h;
            if (str6 != null) {
                iH += gl5.a.j(5, str6);
            }
            int iE = iH + gl5.a.e(6, this.f414443i) + gl5.a.e(7, this.f414444m) + gl5.a.e(8, this.f414445n);
            th1 th1Var2 = this.f414446o;
            return th1Var2 != null ? iE + gl5.a.i(9, th1Var2.computeSize()) : iE;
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
        xl xlVar = (xl) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xlVar.f414438d = aVar3.i(iIntValue);
                return 0;
            case 2:
                xlVar.f414439e = aVar3.g(iIntValue);
                return 0;
            case 3:
                xlVar.f414440f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xlVar.f414441g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xlVar.f414442h = aVar3.k(iIntValue);
                return 0;
            case 6:
                xlVar.f414443i = aVar3.g(iIntValue);
                return 0;
            case 7:
                xlVar.f414444m = aVar3.g(iIntValue);
                return 0;
            case 8:
                xlVar.f414445n = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    th1 th1Var3 = new th1();
                    if (bArr != null && bArr.length > 0) {
                        th1Var3.parseFrom(bArr);
                    }
                    xlVar.f414446o = th1Var3;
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
            Long lValueOf = Long.valueOf(this.f414438d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, gl.d4.COL_ID, lValueOf, false);
            eVar.d(jSONObject, "type", Integer.valueOf(this.f414439e), false);
            eVar.d(jSONObject, gl.d4.COL_USERNAME, this.f414440f, false);
            eVar.d(jSONObject, "nickname", this.f414441g, false);
            eVar.d(jSONObject, "msg", this.f414442h, false);
            eVar.d(jSONObject, "create_time", Integer.valueOf(this.f414443i), false);
            eVar.d(jSONObject, "relation", Integer.valueOf(this.f414444m), false);
            eVar.d(jSONObject, "del_flag", Integer.valueOf(this.f414445n), false);
            eVar.d(jSONObject, "to_user_contact", this.f414446o, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class ea6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f398073d;

    /* renamed from: e, reason: collision with root package name */
    public int f398074e;

    /* renamed from: f, reason: collision with root package name */
    public int f398075f;

    /* renamed from: g, reason: collision with root package name */
    public int f398076g;

    /* renamed from: h, reason: collision with root package name */
    public String f398077h;

    /* renamed from: i, reason: collision with root package name */
    public String f398078i;

    /* renamed from: m, reason: collision with root package name */
    public String f398079m;

    /* renamed from: n, reason: collision with root package name */
    public da6 f398080n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f398081o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ea6)) {
            return false;
        }
        ea6 ea6Var = (ea6) fVar;
        return oy0.f.a(Integer.valueOf(this.f398073d), Integer.valueOf(ea6Var.f398073d)) && oy0.f.a(Integer.valueOf(this.f398074e), Integer.valueOf(ea6Var.f398074e)) && oy0.f.a(Integer.valueOf(this.f398075f), Integer.valueOf(ea6Var.f398075f)) && oy0.f.a(Integer.valueOf(this.f398076g), Integer.valueOf(ea6Var.f398076g)) && oy0.f.a(this.f398077h, ea6Var.f398077h) && oy0.f.a(this.f398078i, ea6Var.f398078i) && oy0.f.a(this.f398079m, ea6Var.f398079m) && oy0.f.a(this.f398080n, ea6Var.f398080n) && oy0.f.a(Boolean.valueOf(this.f398081o), Boolean.valueOf(ea6Var.f398081o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398073d);
            aVar.e(2, this.f398074e);
            aVar.e(3, this.f398075f);
            aVar.e(4, this.f398076g);
            String str = this.f398077h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f398078i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f398079m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            da6 da6Var = this.f398080n;
            if (da6Var != null) {
                aVar.i(8, da6Var.computeSize());
                this.f398080n.writeFields(aVar);
            }
            aVar.a(9, this.f398081o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f398073d) + 0 + gl5.a.e(2, this.f398074e) + gl5.a.e(3, this.f398075f) + gl5.a.e(4, this.f398076g);
            String str4 = this.f398077h;
            if (str4 != null) {
                iE += gl5.a.j(5, str4);
            }
            String str5 = this.f398078i;
            if (str5 != null) {
                iE += gl5.a.j(6, str5);
            }
            String str6 = this.f398079m;
            if (str6 != null) {
                iE += gl5.a.j(7, str6);
            }
            da6 da6Var2 = this.f398080n;
            if (da6Var2 != null) {
                iE += gl5.a.i(8, da6Var2.computeSize());
            }
            return iE + gl5.a.a(9, this.f398081o);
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
        ea6 ea6Var = (ea6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ea6Var.f398073d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ea6Var.f398074e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ea6Var.f398075f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ea6Var.f398076g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ea6Var.f398077h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ea6Var.f398078i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ea6Var.f398079m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    da6 da6Var3 = new da6();
                    if (bArr != null && bArr.length > 0) {
                        da6Var3.parseFrom(bArr);
                    }
                    ea6Var.f398080n = da6Var3;
                }
                return 0;
            case 9:
                ea6Var.f398081o = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f398073d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "beginTime", numValueOf, false);
            eVar.d(jSONObject, "endTime", Integer.valueOf(this.f398074e), false);
            eVar.d(jSONObject, "minShowTime", Integer.valueOf(this.f398075f), false);
            eVar.d(jSONObject, "type", Integer.valueOf(this.f398076g), false);
            eVar.d(jSONObject, gl.d4.COL_ID, this.f398077h, false);
            eVar.d(jSONObject, "subId", this.f398078i, false);
            eVar.d(jSONObject, "bizUin", this.f398079m, false);
            eVar.d(jSONObject, "videoDotInfo", this.f398080n, false);
            eVar.d(jSONObject, "isShow", Boolean.valueOf(this.f398081o), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

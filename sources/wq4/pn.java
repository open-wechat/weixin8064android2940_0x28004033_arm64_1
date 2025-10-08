package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class pn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f407517d;

    /* renamed from: e, reason: collision with root package name */
    public wc5 f407518e;

    /* renamed from: f, reason: collision with root package name */
    public float f407519f;

    /* renamed from: g, reason: collision with root package name */
    public tl f407520g;

    /* renamed from: h, reason: collision with root package name */
    public va5 f407521h;

    /* renamed from: i, reason: collision with root package name */
    public int f407522i;

    /* renamed from: m, reason: collision with root package name */
    public to3 f407523m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f407524n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pn)) {
            return false;
        }
        pn pnVar = (pn) fVar;
        return oy0.f.a(Integer.valueOf(this.f407517d), Integer.valueOf(pnVar.f407517d)) && oy0.f.a(this.f407518e, pnVar.f407518e) && oy0.f.a(Float.valueOf(this.f407519f), Float.valueOf(pnVar.f407519f)) && oy0.f.a(this.f407520g, pnVar.f407520g) && oy0.f.a(this.f407521h, pnVar.f407521h) && oy0.f.a(Integer.valueOf(this.f407522i), Integer.valueOf(pnVar.f407522i)) && oy0.f.a(this.f407523m, pnVar.f407523m) && oy0.f.a(Boolean.valueOf(this.f407524n), Boolean.valueOf(pnVar.f407524n));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    @Override // com.tencent.mm.protobuf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.protobuf.f fromJson(java.lang.String r4) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wq4.pn.fromJson(java.lang.String):com.tencent.mm.protobuf.f");
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407517d);
            wc5 wc5Var = this.f407518e;
            if (wc5Var != null) {
                aVar.i(2, wc5Var.computeSize());
                this.f407518e.writeFields(aVar);
            }
            aVar.d(3, this.f407519f);
            tl tlVar = this.f407520g;
            if (tlVar != null) {
                aVar.i(4, tlVar.computeSize());
                this.f407520g.writeFields(aVar);
            }
            va5 va5Var = this.f407521h;
            if (va5Var != null) {
                aVar.i(5, va5Var.computeSize());
                this.f407521h.writeFields(aVar);
            }
            aVar.e(6, this.f407522i);
            to3 to3Var = this.f407523m;
            if (to3Var != null) {
                aVar.i(7, to3Var.computeSize());
                this.f407523m.writeFields(aVar);
            }
            aVar.a(8, this.f407524n);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f407517d) + 0;
            wc5 wc5Var2 = this.f407518e;
            if (wc5Var2 != null) {
                iE += gl5.a.i(2, wc5Var2.computeSize());
            }
            int iD = iE + gl5.a.d(3, this.f407519f);
            tl tlVar2 = this.f407520g;
            if (tlVar2 != null) {
                iD += gl5.a.i(4, tlVar2.computeSize());
            }
            va5 va5Var2 = this.f407521h;
            if (va5Var2 != null) {
                iD += gl5.a.i(5, va5Var2.computeSize());
            }
            int iE2 = iD + gl5.a.e(6, this.f407522i);
            to3 to3Var2 = this.f407523m;
            if (to3Var2 != null) {
                iE2 += gl5.a.i(7, to3Var2.computeSize());
            }
            return iE2 + gl5.a.a(8, this.f407524n);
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
        pn pnVar = (pn) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                pnVar.f407517d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    wc5 wc5Var3 = new wc5();
                    if (bArr != null && bArr.length > 0) {
                        wc5Var3.parseFrom(bArr);
                    }
                    pnVar.f407518e = wc5Var3;
                }
                return 0;
            case 3:
                pnVar.f407519f = aVar3.f(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    tl tlVar3 = new tl();
                    if (bArr2 != null && bArr2.length > 0) {
                        tlVar3.parseFrom(bArr2);
                    }
                    pnVar.f407520g = tlVar3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    va5 va5Var3 = new va5();
                    if (bArr3 != null && bArr3.length > 0) {
                        va5Var3.parseFrom(bArr3);
                    }
                    pnVar.f407521h = va5Var3;
                }
                return 0;
            case 6:
                pnVar.f407522i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    to3 to3Var3 = new to3();
                    if (bArr4 != null && bArr4.length > 0) {
                        to3Var3.parseFrom(bArr4);
                    }
                    pnVar.f407523m = to3Var3;
                }
                return 0;
            case 8:
                pnVar.f407524n = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f407517d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "font_weight", numValueOf, true);
            eVar.d(jSONObject, "background", this.f407518e, true);
            eVar.d(jSONObject, "radius", Float.valueOf(this.f407519f), true);
            eVar.d(jSONObject, "border", this.f407520g, true);
            eVar.d(jSONObject, "reddot_pendant", this.f407521h, true);
            eVar.d(jSONObject, "text_align", Integer.valueOf(this.f407522i), true);
            eVar.d(jSONObject, "icon_size", this.f407523m, true);
            eVar.d(jSONObject, "disable_bracket_render", Boolean.valueOf(this.f407524n), true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

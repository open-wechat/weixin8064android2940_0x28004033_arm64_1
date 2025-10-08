package e64;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f219089d;

    /* renamed from: e */
    public long f219090e;

    /* renamed from: h */
    public int f219093h;

    /* renamed from: i */
    public int f219094i;

    /* renamed from: m */
    public String f219095m;

    /* renamed from: n */
    public int f219096n;

    /* renamed from: p */
    public String f219098p;

    /* renamed from: q */
    public String f219099q;

    /* renamed from: f */
    public final LinkedList f219091f = new LinkedList();

    /* renamed from: g */
    public final LinkedList f219092g = new LinkedList();

    /* renamed from: o */
    public final LinkedList f219097o = new LinkedList();

    /* renamed from: r */
    public final LinkedList f219100r = new LinkedList();

    /* renamed from: s */
    public final LinkedList f219101s = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) fVar;
        return oy0.f.a(this.f219089d, g0Var.f219089d) && oy0.f.a(Long.valueOf(this.f219090e), Long.valueOf(g0Var.f219090e)) && oy0.f.a(this.f219091f, g0Var.f219091f) && oy0.f.a(this.f219092g, g0Var.f219092g) && oy0.f.a(Integer.valueOf(this.f219093h), Integer.valueOf(g0Var.f219093h)) && oy0.f.a(Integer.valueOf(this.f219094i), Integer.valueOf(g0Var.f219094i)) && oy0.f.a(this.f219095m, g0Var.f219095m) && oy0.f.a(Integer.valueOf(this.f219096n), Integer.valueOf(g0Var.f219096n)) && oy0.f.a(this.f219097o, g0Var.f219097o) && oy0.f.a(this.f219098p, g0Var.f219098p) && oy0.f.a(this.f219099q, g0Var.f219099q) && oy0.f.a(this.f219100r, g0Var.f219100r) && oy0.f.a(this.f219101s, g0Var.f219101s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219101s;
        LinkedList linkedList2 = this.f219100r;
        LinkedList linkedList3 = this.f219097o;
        LinkedList linkedList4 = this.f219092g;
        LinkedList linkedList5 = this.f219091f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219089d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f219090e);
            aVar.g(3, 8, linkedList5);
            aVar.g(4, 8, linkedList4);
            aVar.e(5, this.f219093h);
            aVar.e(6, this.f219094i);
            String str2 = this.f219095m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f219096n);
            aVar.g(9, 8, linkedList3);
            String str3 = this.f219098p;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            String str4 = this.f219099q;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            aVar.g(13, 8, linkedList2);
            aVar.g(14, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f219089d;
            int iJ = (str5 != null ? gl5.a.j(1, str5) + 0 : 0) + gl5.a.h(2, this.f219090e) + gl5.a.g(3, 8, linkedList5) + gl5.a.g(4, 8, linkedList4) + gl5.a.e(5, this.f219093h) + gl5.a.e(6, this.f219094i);
            String str6 = this.f219095m;
            if (str6 != null) {
                iJ += gl5.a.j(7, str6);
            }
            int iE = iJ + gl5.a.e(8, this.f219096n) + gl5.a.g(9, 8, linkedList3);
            String str7 = this.f219098p;
            if (str7 != null) {
                iE += gl5.a.j(10, str7);
            }
            String str8 = this.f219099q;
            if (str8 != null) {
                iE += gl5.a.j(11, str8);
            }
            return iE + gl5.a.g(13, 8, linkedList2) + gl5.a.g(14, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList5.clear();
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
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
        g0 g0Var = (g0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                g0Var.f219089d = aVar3.k(iIntValue);
                return 0;
            case 2:
                g0Var.f219090e = aVar3.i(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    f0 f0Var = new f0();
                    if (bArr2 != null && bArr2.length > 0) {
                        f0Var.parseFrom(bArr2);
                    }
                    g0Var.f219091f.add(f0Var);
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    f0 f0Var2 = new f0();
                    if (bArr3 != null && bArr3.length > 0) {
                        f0Var2.parseFrom(bArr3);
                    }
                    g0Var.f219092g.add(f0Var2);
                }
                return 0;
            case 5:
                g0Var.f219093h = aVar3.g(iIntValue);
                return 0;
            case 6:
                g0Var.f219094i = aVar3.g(iIntValue);
                return 0;
            case 7:
                g0Var.f219095m = aVar3.k(iIntValue);
                return 0;
            case 8:
                g0Var.f219096n = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    f0 f0Var3 = new f0();
                    if (bArr4 != null && bArr4.length > 0) {
                        f0Var3.parseFrom(bArr4);
                    }
                    g0Var.f219097o.add(f0Var3);
                }
                return 0;
            case 10:
                g0Var.f219098p = aVar3.k(iIntValue);
                return 0;
            case 11:
                g0Var.f219099q = aVar3.k(iIntValue);
                return 0;
            case 12:
            default:
                return -1;
            case 13:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    f0 f0Var4 = new f0();
                    if (bArr5 != null && bArr5.length > 0) {
                        f0Var4.parseFrom(bArr5);
                    }
                    g0Var.f219100r.add(f0Var4);
                }
                return 0;
            case 14:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    f0 f0Var5 = new f0();
                    if (bArr6 != null && bArr6.length > 0) {
                        f0Var5.parseFrom(bArr6);
                    }
                    g0Var.f219101s.add(f0Var5);
                }
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219089d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "url", str, false);
            eVar.d(jSONObject, "extOption", Long.valueOf(this.f219090e), false);
            eVar.d(jSONObject, "iconDescriptions", this.f219091f, false);
            eVar.d(jSONObject, "clusterDescriptions", this.f219092g, false);
            eVar.d(jSONObject, "beginTime", Integer.valueOf(this.f219093h), false);
            eVar.d(jSONObject, "endTime", Integer.valueOf(this.f219094i), false);
            eVar.d(jSONObject, "groupId", this.f219095m, false);
            eVar.d(jSONObject, "order", Integer.valueOf(this.f219096n), false);
            eVar.d(jSONObject, "otherClusterDescriptions", this.f219097o, false);
            eVar.d(jSONObject, "bigIconUrl", this.f219098p, false);
            eVar.d(jSONObject, "unreadTextColor", this.f219099q, false);
            eVar.d(jSONObject, "cluster_with_me_descriptions", this.f219100r, false);
            eVar.d(jSONObject, "cluster_only_me_descriptions", this.f219101s, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

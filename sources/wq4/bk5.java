package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class bk5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f395647d;

    /* renamed from: e */
    public String f395648e;

    /* renamed from: f */
    public int f395649f;

    /* renamed from: g */
    public String f395650g;

    /* renamed from: h */
    public String f395651h;

    /* renamed from: i */
    public String f395652i;

    /* renamed from: m */
    public int f395653m;

    /* renamed from: n */
    public final LinkedList f395654n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bk5)) {
            return false;
        }
        bk5 bk5Var = (bk5) fVar;
        return oy0.f.a(this.f395647d, bk5Var.f395647d) && oy0.f.a(this.f395648e, bk5Var.f395648e) && oy0.f.a(Integer.valueOf(this.f395649f), Integer.valueOf(bk5Var.f395649f)) && oy0.f.a(this.f395650g, bk5Var.f395650g) && oy0.f.a(this.f395651h, bk5Var.f395651h) && oy0.f.a(this.f395652i, bk5Var.f395652i) && oy0.f.a(Integer.valueOf(this.f395653m), Integer.valueOf(bk5Var.f395653m)) && oy0.f.a(this.f395654n, bk5Var.f395654n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395654n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395647d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395648e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f395649f);
            String str3 = this.f395650g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f395651h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f395652i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f395653m);
            aVar.g(8, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f395647d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f395648e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            int iE = iJ + gl5.a.e(3, this.f395649f);
            String str8 = this.f395650g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f395651h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f395652i;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            return iE + gl5.a.e(7, this.f395653m) + gl5.a.g(8, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        bk5 bk5Var = (bk5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bk5Var.f395647d = aVar3.k(iIntValue);
                return 0;
            case 2:
                bk5Var.f395648e = aVar3.k(iIntValue);
                return 0;
            case 3:
                bk5Var.f395649f = aVar3.g(iIntValue);
                return 0;
            case 4:
                bk5Var.f395650g = aVar3.k(iIntValue);
                return 0;
            case 5:
                bk5Var.f395651h = aVar3.k(iIntValue);
                return 0;
            case 6:
                bk5Var.f395652i = aVar3.k(iIntValue);
                return 0;
            case 7:
                bk5Var.f395653m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ck5 ck5Var = new ck5();
                    if (bArr2 != null && bArr2.length > 0) {
                        ck5Var.parseFrom(bArr2);
                    }
                    bk5Var.f395654n.add(ck5Var);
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
            String str = this.f395647d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Title", str, false);
            eVar.d(jSONObject, "Tid", this.f395648e, false);
            eVar.d(jSONObject, "FeedType", Integer.valueOf(this.f395649f), false);
            eVar.d(jSONObject, "NickName", this.f395650g, false);
            eVar.d(jSONObject, "Avatar", this.f395651h, false);
            eVar.d(jSONObject, "NonceID", this.f395652i, false);
            eVar.d(jSONObject, "MediaCount", Integer.valueOf(this.f395653m), false);
            eVar.d(jSONObject, "MediaList", this.f395654n, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

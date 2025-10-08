package e64;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class o0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219263d;

    /* renamed from: e, reason: collision with root package name */
    public String f219264e;

    /* renamed from: h, reason: collision with root package name */
    public String f219267h;

    /* renamed from: i, reason: collision with root package name */
    public String f219268i;

    /* renamed from: o, reason: collision with root package name */
    public c0 f219271o;

    /* renamed from: p, reason: collision with root package name */
    public String f219272p;

    /* renamed from: q, reason: collision with root package name */
    public x f219273q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f219274r;

    /* renamed from: s, reason: collision with root package name */
    public int f219275s;

    /* renamed from: u, reason: collision with root package name */
    public String f219277u;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f219265f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f219266g = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public LinkedList f219269m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f219270n = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f219276t = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) fVar;
        return oy0.f.a(this.f219263d, o0Var.f219263d) && oy0.f.a(this.f219264e, o0Var.f219264e) && oy0.f.a(this.f219265f, o0Var.f219265f) && oy0.f.a(this.f219266g, o0Var.f219266g) && oy0.f.a(this.f219267h, o0Var.f219267h) && oy0.f.a(this.f219268i, o0Var.f219268i) && oy0.f.a(this.f219269m, o0Var.f219269m) && oy0.f.a(this.f219270n, o0Var.f219270n) && oy0.f.a(this.f219271o, o0Var.f219271o) && oy0.f.a(this.f219272p, o0Var.f219272p) && oy0.f.a(this.f219273q, o0Var.f219273q) && oy0.f.a(this.f219274r, o0Var.f219274r) && oy0.f.a(Integer.valueOf(this.f219275s), Integer.valueOf(o0Var.f219275s)) && oy0.f.a(this.f219276t, o0Var.f219276t) && oy0.f.a(this.f219277u, o0Var.f219277u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219276t;
        LinkedList linkedList2 = this.f219270n;
        LinkedList linkedList3 = this.f219265f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219263d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f219264e;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            aVar.g(13, 1, linkedList3);
            aVar.g(15, 8, this.f219266g);
            String str3 = this.f219267h;
            if (str3 != null) {
                aVar.j(16, str3);
            }
            String str4 = this.f219268i;
            if (str4 != null) {
                aVar.j(17, str4);
            }
            aVar.g(19, 8, this.f219269m);
            aVar.g(20, 8, linkedList2);
            c0 c0Var = this.f219271o;
            if (c0Var != null) {
                aVar.i(22, c0Var.computeSize());
                this.f219271o.writeFields(aVar);
            }
            String str5 = this.f219272p;
            if (str5 != null) {
                aVar.j(23, str5);
            }
            x xVar = this.f219273q;
            if (xVar != null) {
                aVar.i(24, xVar.computeSize());
                this.f219273q.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f219274r;
            if (gVar != null) {
                aVar.b(25, gVar);
            }
            aVar.e(26, this.f219275s);
            aVar.g(27, 8, linkedList);
            String str6 = this.f219277u;
            if (str6 != null) {
                aVar.j(28, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f219263d;
            int iJ = str7 != null ? gl5.a.j(1, str7) + 0 : 0;
            String str8 = this.f219264e;
            if (str8 != null) {
                iJ += gl5.a.j(10, str8);
            }
            int iG = iJ + gl5.a.g(13, 1, linkedList3) + gl5.a.g(15, 8, this.f219266g);
            String str9 = this.f219267h;
            if (str9 != null) {
                iG += gl5.a.j(16, str9);
            }
            String str10 = this.f219268i;
            if (str10 != null) {
                iG += gl5.a.j(17, str10);
            }
            int iG2 = iG + gl5.a.g(19, 8, this.f219269m) + gl5.a.g(20, 8, linkedList2);
            c0 c0Var2 = this.f219271o;
            if (c0Var2 != null) {
                iG2 += gl5.a.i(22, c0Var2.computeSize());
            }
            String str11 = this.f219272p;
            if (str11 != null) {
                iG2 += gl5.a.j(23, str11);
            }
            x xVar2 = this.f219273q;
            if (xVar2 != null) {
                iG2 += gl5.a.i(24, xVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f219274r;
            if (gVar2 != null) {
                iG2 += gl5.a.b(25, gVar2);
            }
            int iE = iG2 + gl5.a.e(26, this.f219275s) + gl5.a.g(27, 8, linkedList);
            String str12 = this.f219277u;
            return str12 != null ? iE + gl5.a.j(28, str12) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            this.f219266g.clear();
            this.f219269m.clear();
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
        o0 o0Var = (o0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            o0Var.f219263d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 10) {
            o0Var.f219264e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 13) {
            o0Var.f219265f.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 19) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                g0 g0Var = new g0();
                if (bArr2 != null && bArr2.length > 0) {
                    g0Var.parseFrom(bArr2);
                }
                o0Var.f219269m.add(g0Var);
            }
            return 0;
        }
        if (iIntValue == 20) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                i0 i0Var = new i0();
                if (bArr3 != null && bArr3.length > 0) {
                    i0Var.parseFrom(bArr3);
                }
                o0Var.f219270n.add(i0Var);
            }
            return 0;
        }
        switch (iIntValue) {
            case 15:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    j0 j0Var = new j0();
                    if (bArr4 != null && bArr4.length > 0) {
                        j0Var.parseFrom(bArr4);
                    }
                    o0Var.f219266g.add(j0Var);
                }
                return 0;
            case 16:
                o0Var.f219267h = aVar3.k(iIntValue);
                return 0;
            case 17:
                o0Var.f219268i = aVar3.k(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 22:
                        LinkedList linkedListJ4 = aVar3.j(iIntValue);
                        int size4 = linkedListJ4.size();
                        for (int i26 = 0; i26 < size4; i26++) {
                            byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                            c0 c0Var3 = new c0();
                            if (bArr5 != null && bArr5.length > 0) {
                                c0Var3.parseFrom(bArr5);
                            }
                            o0Var.f219271o = c0Var3;
                        }
                        return 0;
                    case 23:
                        o0Var.f219272p = aVar3.k(iIntValue);
                        return 0;
                    case 24:
                        LinkedList linkedListJ5 = aVar3.j(iIntValue);
                        int size5 = linkedListJ5.size();
                        for (int i27 = 0; i27 < size5; i27++) {
                            byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                            x xVar3 = new x();
                            if (bArr6 != null && bArr6.length > 0) {
                                xVar3.parseFrom(bArr6);
                            }
                            o0Var.f219273q = xVar3;
                        }
                        return 0;
                    case 25:
                        o0Var.f219274r = aVar3.d(iIntValue);
                        return 0;
                    case 26:
                        o0Var.f219275s = aVar3.g(iIntValue);
                        return 0;
                    case 27:
                        LinkedList linkedListJ6 = aVar3.j(iIntValue);
                        int size6 = linkedListJ6.size();
                        for (int i28 = 0; i28 < size6; i28++) {
                            byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                            x xVar4 = new x();
                            if (bArr7 != null && bArr7.length > 0) {
                                xVar4.parseFrom(bArr7);
                            }
                            o0Var.f219276t.add(xVar4);
                        }
                        return 0;
                    case 28:
                        o0Var.f219277u = aVar3.k(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f219263d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "topicId", str, false);
            eVar.d(jSONObject, "iconId", this.f219264e, false);
            eVar.d(jSONObject, "topics", this.f219265f, false);
            eVar.d(jSONObject, "jumpInfos", this.f219266g, false);
            eVar.d(jSONObject, "verifyInfo", this.f219267h, false);
            eVar.d(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f219268i, false);
            eVar.d(jSONObject, "iconActions", this.f219269m, false);
            eVar.d(jSONObject, "jumpElements", this.f219270n, false);
            eVar.d(jSONObject, "footer", this.f219271o, false);
            eVar.d(jSONObject, "clusterIdDeprecated", this.f219272p, false);
            eVar.d(jSONObject, "clusterPresentDeprecated", this.f219273q, false);
            eVar.d(jSONObject, "deprecatedBuffer", this.f219274r, false);
            eVar.d(jSONObject, "characterSetType", Integer.valueOf(this.f219275s), false);
            eVar.d(jSONObject, "clusterPresents", this.f219276t, false);
            eVar.d(jSONObject, "locale", this.f219277u, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}

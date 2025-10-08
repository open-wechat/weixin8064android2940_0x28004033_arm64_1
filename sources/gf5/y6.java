package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class y6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public x6 f246319d = x6.EmoticonBoardPageType_QQEmoji;

    /* renamed from: e */
    public String f246320e = "";

    /* renamed from: f */
    public String f246321f = "";

    /* renamed from: g */
    public int f246322g = 0;

    /* renamed from: h */
    public z6 f246323h = new z6();

    /* renamed from: i */
    public v6 f246324i = new v6();

    static {
        new y6();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public y6 parseFrom(byte[] bArr) {
        return (y6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y6)) {
            return false;
        }
        y6 y6Var = (y6) fVar;
        return oy0.f.a(this.f246319d, y6Var.f246319d) && oy0.f.a(this.f246320e, y6Var.f246320e) && oy0.f.a(this.f246321f, y6Var.f246321f) && oy0.f.a(Integer.valueOf(this.f246322g), Integer.valueOf(y6Var.f246322g)) && oy0.f.a(this.f246323h, y6Var.f246323h) && oy0.f.a(this.f246324i, y6Var.f246324i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        x6 x6Var;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            x6 x6Var2 = this.f246319d;
            if (x6Var2 != null) {
                aVar.e(1, x6Var2.f246032d);
            }
            String str = this.f246320e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f246321f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f246322g);
            z6 z6Var = this.f246323h;
            if (z6Var != null) {
                aVar.i(5, z6Var.computeSize());
                this.f246323h.writeFields(aVar);
            }
            v6 v6Var = this.f246324i;
            if (v6Var != null) {
                aVar.i(6, v6Var.computeSize());
                this.f246324i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            x6 x6Var3 = this.f246319d;
            int iE = x6Var3 != null ? 0 + gl5.a.e(1, x6Var3.f246032d) : 0;
            String str3 = this.f246320e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f246321f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            int iE2 = iE + gl5.a.e(4, this.f246322g);
            z6 z6Var2 = this.f246323h;
            if (z6Var2 != null) {
                iE2 += gl5.a.i(5, z6Var2.computeSize());
            }
            v6 v6Var2 = this.f246324i;
            return v6Var2 != null ? iE2 + gl5.a.i(6, v6Var2.computeSize()) : iE2;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                switch (aVar3.g(iIntValue)) {
                    case 0:
                        x6Var = x6.EmoticonBoardPageType_QQEmoji;
                        break;
                    case 1:
                        x6Var = x6.EmoticonBoardPageType_Emoticon;
                        break;
                    case 2:
                        x6Var = x6.EmoticonBoardPageType_Recommend;
                        break;
                    case 3:
                        x6Var = x6.EmoticonBoardPageType_CameraEntry;
                        break;
                    case 4:
                        x6Var = x6.EmoticonBoardPageType_SystemEmoji;
                        break;
                    case 5:
                        x6Var = x6.EmoticonBoardPageType_EmoticonIPSet;
                        break;
                    case 6:
                        x6Var = x6.EmoticonBoardPageType_EmoticonIPTip;
                        break;
                    default:
                        x6Var = null;
                        break;
                }
                this.f246319d = x6Var;
                return 0;
            case 2:
                this.f246320e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f246321f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f246322g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    z6 z6Var3 = new z6();
                    if (bArr != null && bArr.length > 0) {
                        z6Var3.parseFrom(bArr);
                    }
                    this.f246323h = z6Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    v6 v6Var3 = new v6();
                    if (bArr2 != null && bArr2.length > 0) {
                        v6Var3.parseFrom(bArr2);
                    }
                    this.f246324i = v6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}

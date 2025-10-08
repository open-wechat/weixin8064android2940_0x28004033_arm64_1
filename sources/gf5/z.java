package gf5;

/* loaded from: classes7.dex */
public class z extends com.tencent.mm.protobuf.f {

    /* renamed from: i, reason: collision with root package name */
    public static final z f246504i = new z();

    /* renamed from: d, reason: collision with root package name */
    public h70 f246505d;

    /* renamed from: e, reason: collision with root package name */
    public String f246506e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f246507f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f246508g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f246509h = new boolean[5];

    public h70 b() {
        return this.f246509h[1] ? this.f246505d : h70.NOTIFY_CODE_NONE;
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public z parseFrom(byte[] bArr) {
        return (z) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z)) {
            return false;
        }
        z zVar = (z) fVar;
        return oy0.f.a(this.f246505d, zVar.f246505d) && oy0.f.a(this.f246506e, zVar.f246506e) && oy0.f.a(Boolean.valueOf(this.f246507f), Boolean.valueOf(zVar.f246507f)) && oy0.f.a(Boolean.valueOf(this.f246508g), Boolean.valueOf(zVar.f246508g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        h70 h70Var;
        int iA = 0;
        boolean[] zArr = this.f246509h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h70 h70Var2 = this.f246505d;
            if (h70Var2 != null && zArr[1]) {
                aVar.e(1, h70Var2.f240600d);
            }
            String str = this.f246506e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.a(3, this.f246507f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f246508g);
            }
            return 0;
        }
        if (i16 == 1) {
            h70 h70Var3 = this.f246505d;
            if (h70Var3 != null && zArr[1]) {
                iA = 0 + gl5.a.e(1, h70Var3.f240600d);
            }
            String str2 = this.f246506e;
            if (str2 != null && zArr[2]) {
                iA += gl5.a.j(2, str2);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f246507f);
            }
            return zArr[4] ? iA + gl5.a.a(4, this.f246508g) : iA;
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                this.f246506e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue == 3) {
                this.f246507f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f246508g = aVar3.c(iIntValue);
            zArr[4] = true;
            return 0;
        }
        switch (aVar3.g(iIntValue)) {
            case 0:
                h70Var = h70.NOTIFY_CODE_NONE;
                break;
            case 1:
                h70Var = h70.NOTIFY_CODE_PREPARE_DONE;
                break;
            case 2:
                h70Var = h70.NOTIFY_CODE_START;
                break;
            case 3:
                h70Var = h70.NOTIFY_CODE_PAUSE;
                break;
            case 4:
                h70Var = h70.NOTIFY_CODE_FINISH;
                break;
            case 5:
                h70Var = h70.NOTIFY_CODE_CANCEL;
                break;
            case 6:
                h70Var = h70.NOTIFY_CODE_ERROR;
                break;
            case 7:
                h70Var = h70.NOTIFY_CODE_UI_PREPARING;
                break;
            case 8:
                h70Var = h70.NOTIFY_CODE_CONV_DONE;
                break;
            case 9:
                h70Var = h70.NOTIFY_CODE_IMPORTING;
                break;
            case 10:
                h70Var = h70.NOTIFY_CODE_CHOOSE_IS_QUICK;
                break;
            case 11:
                h70Var = h70.NOTIFY_CODE_WAIT_CHOOSE_SESSION;
                break;
            case 12:
                h70Var = h70.NOTIFY_CODE_CHOOSE_SESSION;
                break;
            case 13:
                h70Var = h70.NOTIFY_CODE_UI_SHOW_QRCODE;
                break;
            case 14:
                h70Var = h70.NOTIFY_CODE_UI_IMMIGRATION_GUIDE;
                break;
            case 15:
                h70Var = h70.NOTIFY_CODE_UI_WAIT_PC_RESP;
                break;
            case 16:
                h70Var = h70.NOTIFY_CODE_UI_READY;
                break;
            default:
                h70Var = null;
                break;
        }
        this.f246505d = h70Var;
        zArr[1] = true;
        return 0;
    }
}

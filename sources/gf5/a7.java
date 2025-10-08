package gf5;

/* loaded from: classes14.dex */
public class a7 extends com.tencent.mm.protobuf.f {

    /* renamed from: g */
    public static final a7 f238167g = new a7();

    /* renamed from: d */
    public boolean f238168d = false;

    /* renamed from: e */
    public d f238169e = d.AddEmoticonFailedReason_UnDefined;

    /* renamed from: f */
    public String f238170f = "";

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a7)) {
            return false;
        }
        a7 a7Var = (a7) fVar;
        return oy0.f.a(Boolean.valueOf(this.f238168d), Boolean.valueOf(a7Var.f238168d)) && oy0.f.a(this.f238169e, a7Var.f238169e) && oy0.f.a(this.f238170f, a7Var.f238170f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        d dVar;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f238168d);
            d dVar2 = this.f238169e;
            if (dVar2 != null) {
                aVar.e(2, dVar2.f239123d);
            }
            String str = this.f238170f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f238168d) + 0;
            d dVar3 = this.f238169e;
            if (dVar3 != null) {
                iA += gl5.a.e(2, dVar3.f239123d);
            }
            String str2 = this.f238170f;
            return str2 != null ? iA + gl5.a.j(3, str2) : iA;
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
        if (iIntValue == 1) {
            this.f238168d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f238170f = aVar3.k(iIntValue);
            return 0;
        }
        switch (aVar3.g(iIntValue)) {
            case 0:
                dVar = d.AddEmoticonFailedReason_UnDefined;
                break;
            case 1:
                dVar = d.AddEmoticonFailedReason_InfoInvalid;
                break;
            case 2:
                dVar = d.AddEmoticonFailedReason_DataCorrupt;
                break;
            case 3:
                dVar = d.AddEmoticonFailedReason_LogicBusy;
                break;
            case 4:
                dVar = d.AddEmoticonFailedReason_FileSizeLimit;
                break;
            case 5:
                dVar = d.AddEmoticonFailedReason_CountLimit;
                break;
            case 6:
                dVar = d.AddEmoticonFailedReason_AlreadyInList;
                break;
            case 7:
                dVar = d.AddEmoticonFailedReason_Exchange_NetworkError;
                break;
            case 8:
                dVar = d.AddEmoticonFailedReason_Exchange_NotPaid;
                break;
            case 9:
                dVar = d.AddEmoticonFailedReason_Exchange_InvalidArea;
                break;
            case 10:
                dVar = d.AddEmoticonFailedReason_Exchange_Expired;
                break;
            case 11:
                dVar = d.AddEmoticonFailedReason_Exchange_NoProduct;
                break;
            case 12:
                dVar = d.AddEmoticonFailedReason_Upload_DefaultFailure;
                break;
            case 13:
                dVar = d.AddEmoticonFailedReason_Upload_AllBufferUploadedButIncomplete;
                break;
            case 14:
                dVar = d.AddEmoticonFailedReason_Upload_AntiSpam;
                break;
            case 15:
                dVar = d.AddEmoticonFailedReason_Upload_ConnectionFailed;
                break;
            case 16:
                dVar = d.AddEmoticonFailedReason_Upload_ExceedRetryLimit;
                break;
            case 17:
                dVar = d.AddEmoticonFailedReason_Upload_CdnFailure;
                break;
            case 18:
                dVar = d.AddEmoticonFailedReason_Upload_CdnNoMd5;
                break;
            case 19:
                dVar = d.AddEmoticonFailedReason_Upload_CdnOKButStillNeedUpload;
                break;
            case 20:
                dVar = d.AddEmoticonFailedReason_Others;
                break;
            default:
                dVar = null;
                break;
        }
        this.f238169e = dVar;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (a7) super.parseFrom(bArr);
    }
}

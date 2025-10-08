package de4;

/* loaded from: classes13.dex */
public class l extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public c0 f210704d;

    /* renamed from: e, reason: collision with root package name */
    public int f210705e;

    /* renamed from: f, reason: collision with root package name */
    public int f210706f;

    /* renamed from: g, reason: collision with root package name */
    public int f210707g;

    /* renamed from: h, reason: collision with root package name */
    public int f210708h;

    /* renamed from: i, reason: collision with root package name */
    public int f210709i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f210710m = new boolean[7];

    static {
        new l();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l)) {
            return false;
        }
        l lVar = (l) fVar;
        return oy0.f.a(this.f210704d, lVar.f210704d) && oy0.f.a(Integer.valueOf(this.f210705e), Integer.valueOf(lVar.f210705e)) && oy0.f.a(Integer.valueOf(this.f210706f), Integer.valueOf(lVar.f210706f)) && oy0.f.a(Integer.valueOf(this.f210707g), Integer.valueOf(lVar.f210707g)) && oy0.f.a(Integer.valueOf(this.f210708h), Integer.valueOf(lVar.f210708h)) && oy0.f.a(Integer.valueOf(this.f210709i), Integer.valueOf(lVar.f210709i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        c0 c0Var;
        int iE = 0;
        boolean[] zArr = this.f210710m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c0 c0Var2 = this.f210704d;
            if (c0Var2 != null && zArr[1]) {
                aVar.e(1, c0Var2.f210654d);
            }
            if (zArr[3]) {
                aVar.e(3, this.f210705e);
            }
            if (zArr[4]) {
                aVar.e(4, this.f210706f);
            }
            if (zArr[5]) {
                aVar.e(5, this.f210707g);
            }
            if (zArr[6]) {
                aVar.e(6, this.f210708h);
            }
            if (zArr[2]) {
                aVar.e(2, this.f210709i);
            }
            return 0;
        }
        if (i16 == 1) {
            c0 c0Var3 = this.f210704d;
            if (c0Var3 != null && zArr[1]) {
                iE = 0 + gl5.a.e(1, c0Var3.f210654d);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f210705e);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f210706f);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f210707g);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f210708h);
            }
            return zArr[2] ? iE + gl5.a.e(2, this.f210709i) : iE;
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
                    case 1:
                        c0Var = c0.ACTION_TYPE_INCOMING_SHOW_NOTIFICATION;
                        break;
                    case 2:
                        c0Var = c0.ACTION_TYPE_INCOMING_SHOW_CALLKIT;
                        break;
                    case 3:
                        c0Var = c0.ACTION_TYPE_INCOMING_SHOW_CARD;
                        break;
                    case 4:
                        c0Var = c0.ACTION_TYPE_SHOW_MAIN_TALK_VIEW;
                        break;
                    case 5:
                        c0Var = c0.ACTION_TYPE_CAMERA_STARTUP_BEGIN;
                        break;
                    case 6:
                        c0Var = c0.ACTION_TYPE_CAMERA_FIRST_CALLBACK;
                        break;
                    case 7:
                        c0Var = c0.ACTION_TYPE_SHOW_LOCAL_FIRST_PICTURE;
                        break;
                    case 8:
                        c0Var = c0.ACTION_TYPE_SHOW_REMOTE_FIRST_PICTURE;
                        break;
                    case 9:
                        c0Var = c0.ACTION_TYPE_AUDIO_RECORDER_STARTUP_BEGIN;
                        break;
                    case 10:
                        c0Var = c0.ACTION_TYPE_AUDIO_RECORDER_STARTUP_SUCC;
                        break;
                    case 11:
                        c0Var = c0.ACTION_TYPE_AUDIO_RECORDER_FIRST_CALLBACK;
                        break;
                    case 12:
                        c0Var = c0.ACTION_TYPE_AUDIO_PLAYER_STARTUP_BEGIN;
                        break;
                    case 13:
                        c0Var = c0.ACTION_TYPE_AUDIO_PLAYER_FIRST_CALLBACK;
                        break;
                    case 14:
                        c0Var = c0.ACTION_TYPE_AUDIO_OCCUPY_BEGIN;
                        break;
                    case 15:
                        c0Var = c0.ACTION_TYPE_AUDIO_OCCUPY_END;
                        break;
                    default:
                        c0Var = null;
                        break;
                }
                this.f210704d = c0Var;
                zArr[1] = true;
                return 0;
            case 2:
                this.f210709i = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f210705e = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f210706f = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f210707g = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f210708h = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (l) super.parseFrom(bArr);
    }
}

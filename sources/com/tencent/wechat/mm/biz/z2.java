package com.tencent.wechat.mm.biz;

/* loaded from: classes9.dex */
public class z2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public y2 f203677d = y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_TIMELINE;

    /* renamed from: e, reason: collision with root package name */
    public int f203678e = 0;

    static {
        new z2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public z2 parseFrom(byte[] bArr) {
        return (z2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z2)) {
            return false;
        }
        z2 z2Var = (z2) fVar;
        return oy0.f.a(this.f203677d, z2Var.f203677d) && oy0.f.a(Integer.valueOf(this.f203678e), Integer.valueOf(z2Var.f203678e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        y2 y2Var;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            y2 y2Var2 = this.f203677d;
            if (y2Var2 != null) {
                aVar.e(1, y2Var2.f203660d);
            }
            aVar.e(2, this.f203678e);
            return 0;
        }
        if (i16 == 1) {
            y2 y2Var3 = this.f203677d;
            return (y2Var3 != null ? 0 + gl5.a.e(1, y2Var3.f203660d) : 0) + gl5.a.e(2, this.f203678e);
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
            if (iIntValue != 2) {
                return -1;
            }
            this.f203678e = aVar3.g(iIntValue);
            return 0;
        }
        int iG = aVar3.g(iIntValue);
        if (iG == 99) {
            y2Var = y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_FANS_MSG;
        } else if (iG != 100) {
            switch (iG) {
                case 1:
                    y2Var = y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_TIMELINE;
                    break;
                case 2:
                    y2Var = y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_INTERACTION;
                    break;
                case 3:
                    y2Var = y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_NOTIFY;
                    break;
                case 4:
                    y2Var = y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_COMMENT;
                    break;
                case 5:
                    y2Var = y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_LIKE;
                    break;
                case 6:
                    y2Var = y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_FOLLOW;
                    break;
                default:
                    y2Var = null;
                    break;
            }
        } else {
            y2Var = y2.IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_CREATOR;
        }
        this.f203677d = y2Var;
        return 0;
    }
}

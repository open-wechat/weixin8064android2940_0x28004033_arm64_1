package gf5;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class ia0 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public cd0 f240947e;

    /* renamed from: f, reason: collision with root package name */
    public String f240948f;

    /* renamed from: g, reason: collision with root package name */
    public String f240949g;

    /* renamed from: h, reason: collision with root package name */
    public yu f240950h;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f240946d = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f240951i = new boolean[6];

    static {
        new ia0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ia0 parseFrom(byte[] bArr) {
        return (ia0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ia0)) {
            return false;
        }
        ia0 ia0Var = (ia0) fVar;
        return oy0.f.a(this.f240946d, ia0Var.f240946d) && oy0.f.a(this.f240947e, ia0Var.f240947e) && oy0.f.a(this.f240948f, ia0Var.f240948f) && oy0.f.a(this.f240949g, ia0Var.f240949g) && oy0.f.a(this.f240950h, ia0Var.f240950h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ia0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240946d;
        boolean[] zArr = this.f240951i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            cd0 cd0Var = this.f240947e;
            if (cd0Var != null && zArr[2]) {
                aVar.e(2, cd0Var.f238961d);
            }
            String str = this.f240948f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f240949g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            yu yuVar = this.f240950h;
            if (yuVar != null && zArr[5]) {
                aVar.e(5, yuVar.f246470d);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            cd0 cd0Var2 = this.f240947e;
            if (cd0Var2 != null && zArr[2]) {
                iG += gl5.a.e(2, cd0Var2.f238961d);
            }
            String str3 = this.f240948f;
            if (str3 != null && zArr[3]) {
                iG += gl5.a.j(3, str3);
            }
            String str4 = this.f240949g;
            if (str4 != null && zArr[4]) {
                iG += gl5.a.j(4, str4);
            }
            yu yuVar2 = this.f240950h;
            return (yuVar2 == null || !zArr[5]) ? iG : iG + gl5.a.e(5, yuVar2.f246470d);
        }
        if (i16 == 2) {
            linkedList.clear();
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                k90 k90Var = new k90();
                if (bArr != null && bArr.length > 0) {
                    k90Var.parseFrom(bArr);
                }
                linkedList.add(k90Var);
            }
            zArr[1] = true;
            return 0;
        }
        cd0 cd0Var3 = null;
        yu yuVar3 = null;
        if (iIntValue == 2) {
            int iG2 = aVar3.g(iIntValue);
            if (iG2 == 0) {
                cd0Var3 = cd0.CLUSTER_DES_NONE;
            } else if (iG2 == 1) {
                cd0Var3 = cd0.CLUSTER_DES_ONLY_ME_TYPE;
            } else if (iG2 == 2) {
                cd0Var3 = cd0.CLUSTER_DES_WITH_ME_TYPE;
            } else if (iG2 == 3) {
                cd0Var3 = cd0.CLUSTER_DES_OTHER_TYPE;
            } else if (iG2 == 4) {
                cd0Var3 = cd0.CLUSTER_DES_FRIEND_SAME_TYPE;
            }
            this.f240947e = cd0Var3;
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240948f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f240949g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        switch (aVar3.g(iIntValue)) {
            case 0:
                yuVar3 = yu.DEFAULT;
                break;
            case 1:
                yuVar3 = yu.WHITE;
                break;
            case 2:
                yuVar3 = yu.ORANGE;
                break;
            case 3:
                yuVar3 = yu.GREEN;
                break;
            case 4:
                yuVar3 = yu.LINK;
                break;
            case 5:
                yuVar3 = yu.GREY;
                break;
            case 6:
                yuVar3 = yu.FG_1;
                break;
            case 7:
                yuVar3 = yu.FG_0;
                break;
            case 8:
                yuVar3 = yu.FG_2;
                break;
            case 9:
                yuVar3 = yu.FG_3;
                break;
            case 10:
                yuVar3 = yu.NORMAL_TXT_COLOR;
                break;
        }
        this.f240950h = yuVar3;
        zArr[5] = true;
        return 0;
    }
}

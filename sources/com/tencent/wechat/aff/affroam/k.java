package com.tencent.wechat.aff.affroam;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class k extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f202466d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f202467e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f202468f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f202469g = new LinkedList();

    static {
        new k();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k parseFrom(byte[] bArr) {
        return (k) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k)) {
            return false;
        }
        k kVar = (k) fVar;
        return oy0.f.a(this.f202466d, kVar.f202466d) && oy0.f.a(this.f202467e, kVar.f202467e) && oy0.f.a(this.f202468f, kVar.f202468f) && oy0.f.a(this.f202469g, kVar.f202469g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        j jVar;
        LinkedList linkedList = this.f202469g;
        LinkedList linkedList2 = this.f202468f;
        LinkedList linkedList3 = this.f202467e;
        LinkedList linkedList4 = this.f202466d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList4);
            LinkedList linkedList5 = new LinkedList();
            Iterator it = linkedList3.iterator();
            while (it.hasNext()) {
                linkedList5.add(Integer.valueOf(((j) it.next()).f202465d));
            }
            aVar.g(2, 2, linkedList5);
            aVar.g(3, 2, linkedList2);
            aVar.g(4, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 1, linkedList4) + 0;
            LinkedList linkedList6 = new LinkedList();
            Iterator it5 = linkedList3.iterator();
            while (it5.hasNext()) {
                linkedList6.add(Integer.valueOf(((j) it5.next()).f202465d));
            }
            return iG + gl5.a.g(2, 2, linkedList6) + gl5.a.g(3, 2, linkedList2) + gl5.a.g(4, 1, linkedList);
        }
        if (i16 == 2) {
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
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
            linkedList4.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                linkedList2.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            linkedList.add(aVar3.k(iIntValue));
            return 0;
        }
        switch (aVar3.g(iIntValue)) {
            case 1:
                jVar = j.kAll;
                break;
            case 2:
                jVar = j.kFriend;
                break;
            case 3:
                jVar = j.kChatRoom;
                break;
            case 4:
                jVar = j.kSticky;
                break;
            case 5:
                jVar = j.kStar;
                break;
            case 6:
                jVar = j.kFoldChatRoom;
                break;
            case 7:
                jVar = j.kFriendSnsBlack;
                break;
            default:
                jVar = null;
                break;
        }
        linkedList3.add(jVar);
        return 0;
    }
}

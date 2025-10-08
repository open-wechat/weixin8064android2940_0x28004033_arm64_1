package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class FinderMemberInfo extends f {
    private static final FinderMemberInfo DEFAULT_INSTANCE = new FinderMemberInfo();
    public boolean can_join_member = false;
    public LinkedList<FinderMemberSetting> member_setting = new LinkedList<>();

    public static FinderMemberInfo create() {
        return new FinderMemberInfo();
    }

    public static FinderMemberInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderMemberInfo newBuilder() {
        return new FinderMemberInfo();
    }

    public FinderMemberInfo addAllElementMemberSetting(Collection<FinderMemberSetting> collection) {
        this.member_setting.addAll(collection);
        return this;
    }

    public FinderMemberInfo addAllElementMember_setting(Collection<FinderMemberSetting> collection) {
        this.member_setting.addAll(collection);
        return this;
    }

    public FinderMemberInfo addElementMemberSetting(FinderMemberSetting finderMemberSetting) {
        this.member_setting.add(finderMemberSetting);
        return this;
    }

    public FinderMemberInfo addElementMember_setting(FinderMemberSetting finderMemberSetting) {
        this.member_setting.add(finderMemberSetting);
        return this;
    }

    public FinderMemberInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FinderMemberInfo)) {
            return false;
        }
        FinderMemberInfo finderMemberInfo = (FinderMemberInfo) fVar;
        return oy0.f.a(Boolean.valueOf(this.can_join_member), Boolean.valueOf(finderMemberInfo.can_join_member)) && oy0.f.a(this.member_setting, finderMemberInfo.member_setting);
    }

    public boolean getCanJoinMember() {
        return this.can_join_member;
    }

    public boolean getCan_join_member() {
        return this.can_join_member;
    }

    public LinkedList<FinderMemberSetting> getMemberSetting() {
        return this.member_setting;
    }

    public LinkedList<FinderMemberSetting> getMember_setting() {
        return this.member_setting;
    }

    public FinderMemberInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderMemberInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.a(1, this.can_join_member);
            aVar.g(2, 8, this.member_setting);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.can_join_member) + 0 + gl5.a.g(2, 8, this.member_setting);
        }
        if (i16 == 2) {
            this.member_setting.clear();
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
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
            this.can_join_member = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            FinderMemberSetting finderMemberSetting = new FinderMemberSetting();
            if (bArr != null && bArr.length > 0) {
                finderMemberSetting.parseFrom(bArr);
            }
            this.member_setting.add(finderMemberSetting);
        }
        return 0;
    }

    public FinderMemberInfo setCanJoinMember(boolean z16) {
        this.can_join_member = z16;
        return this;
    }

    public FinderMemberInfo setCan_join_member(boolean z16) {
        this.can_join_member = z16;
        return this;
    }

    public FinderMemberInfo setMemberSetting(LinkedList<FinderMemberSetting> linkedList) {
        this.member_setting = linkedList;
        return this;
    }

    public FinderMemberInfo setMember_setting(LinkedList<FinderMemberSetting> linkedList) {
        this.member_setting = linkedList;
        return this;
    }

    public FinderMemberInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderMemberInfo parseFrom(byte[] bArr) {
        return (FinderMemberInfo) super.parseFrom(bArr);
    }
}

package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes2.dex */
public class FinderMentionContact extends f {
    private static final FinderMentionContact DEFAULT_INSTANCE = new FinderMentionContact();
    public FinderContact contact = FinderContact.getDefaultInstance();
    public boolean isSelf = false;
    public long fans_id = 0;
    public int relation_type = 0;

    public static FinderMentionContact create() {
        return new FinderMentionContact();
    }

    public static FinderMentionContact getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderMentionContact newBuilder() {
        return new FinderMentionContact();
    }

    public FinderMentionContact build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FinderMentionContact)) {
            return false;
        }
        FinderMentionContact finderMentionContact = (FinderMentionContact) fVar;
        return oy0.f.a(this.contact, finderMentionContact.contact) && oy0.f.a(Boolean.valueOf(this.isSelf), Boolean.valueOf(finderMentionContact.isSelf)) && oy0.f.a(Long.valueOf(this.fans_id), Long.valueOf(finderMentionContact.fans_id)) && oy0.f.a(Integer.valueOf(this.relation_type), Integer.valueOf(finderMentionContact.relation_type));
    }

    public FinderContact getContact() {
        return this.contact;
    }

    public long getFansId() {
        return this.fans_id;
    }

    public long getFans_id() {
        return this.fans_id;
    }

    public boolean getIsSelf() {
        return this.isSelf;
    }

    public int getRelationType() {
        return this.relation_type;
    }

    public int getRelation_type() {
        return this.relation_type;
    }

    public FinderMentionContact mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderMentionContact();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            FinderContact finderContact = this.contact;
            if (finderContact != null) {
                aVar.i(1, finderContact.computeSize());
                this.contact.writeFields(aVar);
            }
            aVar.a(2, this.isSelf);
            aVar.h(3, this.fans_id);
            aVar.e(4, this.relation_type);
            return 0;
        }
        if (i16 == 1) {
            FinderContact finderContact2 = this.contact;
            return (finderContact2 != null ? 0 + gl5.a.i(1, finderContact2.computeSize()) : 0) + gl5.a.a(2, this.isSelf) + gl5.a.h(3, this.fans_id) + gl5.a.e(4, this.relation_type);
        }
        if (i16 == 2) {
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                this.isSelf = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                this.fans_id = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.relation_type = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            FinderContact finderContact3 = new FinderContact();
            if (bArr != null && bArr.length > 0) {
                finderContact3.parseFrom(bArr);
            }
            this.contact = finderContact3;
        }
        return 0;
    }

    public FinderMentionContact setContact(FinderContact finderContact) {
        this.contact = finderContact;
        return this;
    }

    public FinderMentionContact setFansId(long j16) {
        this.fans_id = j16;
        return this;
    }

    public FinderMentionContact setFans_id(long j16) {
        this.fans_id = j16;
        return this;
    }

    public FinderMentionContact setIsSelf(boolean z16) {
        this.isSelf = z16;
        return this;
    }

    public FinderMentionContact setRelationType(int i16) {
        this.relation_type = i16;
        return this;
    }

    public FinderMentionContact setRelation_type(int i16) {
        this.relation_type = i16;
        return this;
    }

    public FinderMentionContact mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderMentionContact parseFrom(byte[] bArr) {
        return (FinderMentionContact) super.parseFrom(bArr);
    }
}

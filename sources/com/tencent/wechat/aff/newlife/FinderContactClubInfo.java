package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class FinderContactClubInfo extends f {
    private static final FinderContactClubInfo DEFAULT_INSTANCE = new FinderContactClubInfo();
    public String chatroomd_id = "";

    public static FinderContactClubInfo create() {
        return new FinderContactClubInfo();
    }

    public static FinderContactClubInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderContactClubInfo newBuilder() {
        return new FinderContactClubInfo();
    }

    public FinderContactClubInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof FinderContactClubInfo) && oy0.f.a(this.chatroomd_id, ((FinderContactClubInfo) fVar).chatroomd_id);
    }

    public String getChatroomdId() {
        return this.chatroomd_id;
    }

    public String getChatroomd_id() {
        return this.chatroomd_id;
    }

    public FinderContactClubInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderContactClubInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.chatroomd_id;
            if (str != null) {
                aVar.j(1, str);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.chatroomd_id;
            if (str2 != null) {
                return 0 + gl5.a.j(1, str2);
            }
            return 0;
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
            return -1;
        }
        this.chatroomd_id = aVar3.k(iIntValue);
        return 0;
    }

    public FinderContactClubInfo setChatroomdId(String str) {
        this.chatroomd_id = str;
        return this;
    }

    public FinderContactClubInfo setChatroomd_id(String str) {
        this.chatroomd_id = str;
        return this;
    }

    public FinderContactClubInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderContactClubInfo parseFrom(byte[] bArr) {
        return (FinderContactClubInfo) super.parseFrom(bArr);
    }
}

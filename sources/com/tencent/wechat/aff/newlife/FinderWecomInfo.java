package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class FinderWecomInfo extends f {
    private static final FinderWecomInfo DEFAULT_INSTANCE = new FinderWecomInfo();
    public String kf_url = "";
    public String contact_id = "";
    public String contact_wording = "";

    public static FinderWecomInfo create() {
        return new FinderWecomInfo();
    }

    public static FinderWecomInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderWecomInfo newBuilder() {
        return new FinderWecomInfo();
    }

    public FinderWecomInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FinderWecomInfo)) {
            return false;
        }
        FinderWecomInfo finderWecomInfo = (FinderWecomInfo) fVar;
        return oy0.f.a(this.kf_url, finderWecomInfo.kf_url) && oy0.f.a(this.contact_id, finderWecomInfo.contact_id) && oy0.f.a(this.contact_wording, finderWecomInfo.contact_wording);
    }

    public String getContactId() {
        return this.contact_id;
    }

    public String getContactWording() {
        return this.contact_wording;
    }

    public String getContact_id() {
        return this.contact_id;
    }

    public String getContact_wording() {
        return this.contact_wording;
    }

    public String getKfUrl() {
        return this.kf_url;
    }

    public String getKf_url() {
        return this.kf_url;
    }

    public FinderWecomInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderWecomInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.kf_url;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.contact_id;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.contact_wording;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.kf_url;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.contact_id;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.contact_wording;
            return str6 != null ? iJ + gl5.a.j(3, str6) : iJ;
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
        if (iIntValue == 1) {
            this.kf_url = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.contact_id = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.contact_wording = aVar3.k(iIntValue);
        return 0;
    }

    public FinderWecomInfo setContactId(String str) {
        this.contact_id = str;
        return this;
    }

    public FinderWecomInfo setContactWording(String str) {
        this.contact_wording = str;
        return this;
    }

    public FinderWecomInfo setContact_id(String str) {
        this.contact_id = str;
        return this;
    }

    public FinderWecomInfo setContact_wording(String str) {
        this.contact_wording = str;
        return this;
    }

    public FinderWecomInfo setKfUrl(String str) {
        this.kf_url = str;
        return this;
    }

    public FinderWecomInfo setKf_url(String str) {
        this.kf_url = str;
        return this;
    }

    public FinderWecomInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderWecomInfo parseFrom(byte[] bArr) {
        return (FinderWecomInfo) super.parseFrom(bArr);
    }
}

package com.tencent.wechat.aff.finder;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class FinderPrefetchRequest extends f {
    private static final FinderPrefetchRequest DEFAULT_INSTANCE = new FinderPrefetchRequest();
    public String from_username = "";
    public String to_username = "";
    public String config_dir = "";

    public static FinderPrefetchRequest create() {
        return new FinderPrefetchRequest();
    }

    public static FinderPrefetchRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderPrefetchRequest newBuilder() {
        return new FinderPrefetchRequest();
    }

    public FinderPrefetchRequest build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FinderPrefetchRequest)) {
            return false;
        }
        FinderPrefetchRequest finderPrefetchRequest = (FinderPrefetchRequest) fVar;
        return oy0.f.a(this.from_username, finderPrefetchRequest.from_username) && oy0.f.a(this.to_username, finderPrefetchRequest.to_username) && oy0.f.a(this.config_dir, finderPrefetchRequest.config_dir);
    }

    public String getConfigDir() {
        return this.config_dir;
    }

    public String getConfig_dir() {
        return this.config_dir;
    }

    public String getFromUsername() {
        return this.from_username;
    }

    public String getFrom_username() {
        return this.from_username;
    }

    public String getToUsername() {
        return this.to_username;
    }

    public String getTo_username() {
        return this.to_username;
    }

    public FinderPrefetchRequest mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderPrefetchRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.from_username;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.to_username;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.config_dir;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.from_username;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.to_username;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.config_dir;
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
            this.from_username = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.to_username = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.config_dir = aVar3.k(iIntValue);
        return 0;
    }

    public FinderPrefetchRequest setConfigDir(String str) {
        this.config_dir = str;
        return this;
    }

    public FinderPrefetchRequest setConfig_dir(String str) {
        this.config_dir = str;
        return this;
    }

    public FinderPrefetchRequest setFromUsername(String str) {
        this.from_username = str;
        return this;
    }

    public FinderPrefetchRequest setFrom_username(String str) {
        this.from_username = str;
        return this;
    }

    public FinderPrefetchRequest setToUsername(String str) {
        this.to_username = str;
        return this;
    }

    public FinderPrefetchRequest setTo_username(String str) {
        this.to_username = str;
        return this;
    }

    public FinderPrefetchRequest mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderPrefetchRequest parseFrom(byte[] bArr) {
        return (FinderPrefetchRequest) super.parseFrom(bArr);
    }
}

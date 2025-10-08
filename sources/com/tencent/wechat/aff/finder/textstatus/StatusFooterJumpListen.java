package com.tencent.wechat.aff.finder.textstatus;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class StatusFooterJumpListen extends f {
    private static final StatusFooterJumpListen DEFAULT_INSTANCE = new StatusFooterJumpListen();
    public String listen_id = "";
    public String cover_url = "";

    public static StatusFooterJumpListen create() {
        return new StatusFooterJumpListen();
    }

    public static StatusFooterJumpListen getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static StatusFooterJumpListen newBuilder() {
        return new StatusFooterJumpListen();
    }

    public StatusFooterJumpListen build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof StatusFooterJumpListen)) {
            return false;
        }
        StatusFooterJumpListen statusFooterJumpListen = (StatusFooterJumpListen) fVar;
        return oy0.f.a(this.listen_id, statusFooterJumpListen.listen_id) && oy0.f.a(this.cover_url, statusFooterJumpListen.cover_url);
    }

    public String getCoverUrl() {
        return this.cover_url;
    }

    public String getCover_url() {
        return this.cover_url;
    }

    public String getListenId() {
        return this.listen_id;
    }

    public String getListen_id() {
        return this.listen_id;
    }

    public StatusFooterJumpListen mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new StatusFooterJumpListen();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.listen_id;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.cover_url;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.listen_id;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.cover_url;
            return str4 != null ? iJ + gl5.a.j(2, str4) : iJ;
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
            this.listen_id = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.cover_url = aVar3.k(iIntValue);
        return 0;
    }

    public StatusFooterJumpListen setCoverUrl(String str) {
        this.cover_url = str;
        return this;
    }

    public StatusFooterJumpListen setCover_url(String str) {
        this.cover_url = str;
        return this;
    }

    public StatusFooterJumpListen setListenId(String str) {
        this.listen_id = str;
        return this;
    }

    public StatusFooterJumpListen setListen_id(String str) {
        this.listen_id = str;
        return this;
    }

    public StatusFooterJumpListen mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public StatusFooterJumpListen parseFrom(byte[] bArr) {
        return (StatusFooterJumpListen) super.parseFrom(bArr);
    }
}

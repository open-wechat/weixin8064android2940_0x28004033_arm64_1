package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes9.dex */
public class LongVideoClientInfo extends f {
    private static final LongVideoClientInfo DEFAULT_INSTANCE = new LongVideoClientInfo();
    public boolean is_channel_ui = false;

    public static LongVideoClientInfo create() {
        return new LongVideoClientInfo();
    }

    public static LongVideoClientInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static LongVideoClientInfo newBuilder() {
        return new LongVideoClientInfo();
    }

    public LongVideoClientInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof LongVideoClientInfo) && oy0.f.a(Boolean.valueOf(this.is_channel_ui), Boolean.valueOf(((LongVideoClientInfo) fVar).is_channel_ui));
    }

    public boolean getIsChannelUi() {
        return this.is_channel_ui;
    }

    public boolean getIs_channel_ui() {
        return this.is_channel_ui;
    }

    public LongVideoClientInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new LongVideoClientInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).a(1, this.is_channel_ui);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.is_channel_ui) + 0;
        }
        if (i16 == 2) {
            hl5.a aVar = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        this.is_channel_ui = aVar2.c(iIntValue);
        return 0;
    }

    public LongVideoClientInfo setIsChannelUi(boolean z16) {
        this.is_channel_ui = z16;
        return this;
    }

    public LongVideoClientInfo setIs_channel_ui(boolean z16) {
        this.is_channel_ui = z16;
        return this;
    }

    public LongVideoClientInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public LongVideoClientInfo parseFrom(byte[] bArr) {
        return (LongVideoClientInfo) super.parseFrom(bArr);
    }
}

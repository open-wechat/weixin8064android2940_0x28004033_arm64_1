package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes4.dex */
public class MsgChannelInfo extends f {
    public boolean show_channel_info;

    public static final MsgChannelInfo create() {
        return new MsgChannelInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof MsgChannelInfo) && oy0.f.a(Boolean.valueOf(this.show_channel_info), Boolean.valueOf(((MsgChannelInfo) fVar).show_channel_info));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).a(1, this.show_channel_info);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.show_channel_info) + 0;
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
        MsgChannelInfo msgChannelInfo = (MsgChannelInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        msgChannelInfo.show_channel_info = aVar2.c(iIntValue);
        return 0;
    }

    public MsgChannelInfo setShow_channel_info(boolean z16) {
        this.show_channel_info = z16;
        return this;
    }
}

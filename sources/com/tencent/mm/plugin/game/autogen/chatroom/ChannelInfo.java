package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChannelInfo extends f {
    public LinkedList<Channel> channel_list = new LinkedList<>();
    public int default_channel_id;

    public static final ChannelInfo create() {
        return new ChannelInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChannelInfo)) {
            return false;
        }
        ChannelInfo channelInfo = (ChannelInfo) fVar;
        return oy0.f.a(this.channel_list, channelInfo.channel_list) && oy0.f.a(Integer.valueOf(this.default_channel_id), Integer.valueOf(channelInfo.default_channel_id));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.g(1, 8, this.channel_list);
            aVar.e(2, this.default_channel_id);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.channel_list) + 0 + gl5.a.e(2, this.default_channel_id);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.channel_list.clear();
            hl5.a aVar2 = new hl5.a(bArr, f.unknownTagHandler);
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
        ChannelInfo channelInfo = (ChannelInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            channelInfo.default_channel_id = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            Channel channel = new Channel();
            if (bArr2 != null && bArr2.length > 0) {
                channel.parseFrom(bArr2);
            }
            channelInfo.channel_list.add(channel);
        }
        return 0;
    }

    public ChannelInfo setChannel_list(LinkedList<Channel> linkedList) {
        this.channel_list = linkedList;
        return this;
    }

    public ChannelInfo setDefault_channel_id(int i16) {
        this.default_channel_id = i16;
        return this;
    }
}

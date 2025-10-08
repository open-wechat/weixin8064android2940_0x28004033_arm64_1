package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class MyChatroomNotice extends f {
    public Color bg_color;
    public LinkedList<ContentBlock> content_list = new LinkedList<>();

    public static final MyChatroomNotice create() {
        return new MyChatroomNotice();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof MyChatroomNotice)) {
            return false;
        }
        MyChatroomNotice myChatroomNotice = (MyChatroomNotice) fVar;
        return oy0.f.a(this.content_list, myChatroomNotice.content_list) && oy0.f.a(this.bg_color, myChatroomNotice.bg_color);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.g(1, 8, this.content_list);
            Color color = this.bg_color;
            if (color != null) {
                aVar.i(2, color.computeSize());
                this.bg_color.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.content_list) + 0;
            Color color2 = this.bg_color;
            return color2 != null ? iG + gl5.a.i(2, color2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.content_list.clear();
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
        MyChatroomNotice myChatroomNotice = (MyChatroomNotice) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                ContentBlock contentBlock = new ContentBlock();
                if (bArr2 != null && bArr2.length > 0) {
                    contentBlock.parseFrom(bArr2);
                }
                myChatroomNotice.content_list.add(contentBlock);
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            Color color3 = new Color();
            if (bArr3 != null && bArr3.length > 0) {
                color3.parseFrom(bArr3);
            }
            myChatroomNotice.bg_color = color3;
        }
        return 0;
    }

    public MyChatroomNotice setBg_color(Color color) {
        this.bg_color = color;
        return this;
    }

    public MyChatroomNotice setContent_list(LinkedList<ContentBlock> linkedList) {
        this.content_list = linkedList;
        return this;
    }
}

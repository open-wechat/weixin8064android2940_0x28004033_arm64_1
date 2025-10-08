package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ContentBlock extends f {
    public Color color;
    public String content;
    public JumpInfo jump_info;

    public static final ContentBlock create() {
        return new ContentBlock();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ContentBlock)) {
            return false;
        }
        ContentBlock contentBlock = (ContentBlock) fVar;
        return oy0.f.a(this.content, contentBlock.content) && oy0.f.a(this.color, contentBlock.color) && oy0.f.a(this.jump_info, contentBlock.jump_info);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.content;
            if (str != null) {
                aVar.j(1, str);
            }
            Color color = this.color;
            if (color != null) {
                aVar.i(2, color.computeSize());
                this.color.writeFields(aVar);
            }
            JumpInfo jumpInfo = this.jump_info;
            if (jumpInfo != null) {
                aVar.i(3, jumpInfo.computeSize());
                this.jump_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.content;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            Color color2 = this.color;
            if (color2 != null) {
                iJ += gl5.a.i(2, color2.computeSize());
            }
            JumpInfo jumpInfo2 = this.jump_info;
            return jumpInfo2 != null ? iJ + gl5.a.i(3, jumpInfo2.computeSize()) : iJ;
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
        ContentBlock contentBlock = (ContentBlock) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            contentBlock.content = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                Color color3 = new Color();
                if (bArr != null && bArr.length > 0) {
                    color3.parseFrom(bArr);
                }
                contentBlock.color = color3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            JumpInfo jumpInfo3 = new JumpInfo();
            if (bArr2 != null && bArr2.length > 0) {
                jumpInfo3.parseFrom(bArr2);
            }
            contentBlock.jump_info = jumpInfo3;
        }
        return 0;
    }

    public ContentBlock setColor(Color color) {
        this.color = color;
        return this;
    }

    public ContentBlock setContent(String str) {
        this.content = str;
        return this;
    }

    public ContentBlock setJump_info(JumpInfo jumpInfo) {
        this.jump_info = jumpInfo;
        return this;
    }
}

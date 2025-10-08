package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class TextInfo extends f {
    public String desc;
    public Color text_color;

    public static final TextInfo create() {
        return new TextInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof TextInfo)) {
            return false;
        }
        TextInfo textInfo = (TextInfo) fVar;
        return oy0.f.a(this.text_color, textInfo.text_color) && oy0.f.a(this.desc, textInfo.desc);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            Color color = this.text_color;
            if (color != null) {
                aVar.i(1, color.computeSize());
                this.text_color.writeFields(aVar);
            }
            String str = this.desc;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            Color color2 = this.text_color;
            int i17 = color2 != null ? 0 + gl5.a.i(1, color2.computeSize()) : 0;
            String str2 = this.desc;
            return str2 != null ? i17 + gl5.a.j(2, str2) : i17;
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
        TextInfo textInfo = (TextInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            textInfo.desc = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            Color color3 = new Color();
            if (bArr != null && bArr.length > 0) {
                color3.parseFrom(bArr);
            }
            textInfo.text_color = color3;
        }
        return 0;
    }

    public TextInfo setDesc(String str) {
        this.desc = str;
        return this;
    }

    public TextInfo setText_color(Color color) {
        this.text_color = color;
        return this;
    }
}

package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class BackgroundInfo extends f {
    public String background_url;
    public Color color;

    public static final BackgroundInfo create() {
        return new BackgroundInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof BackgroundInfo)) {
            return false;
        }
        BackgroundInfo backgroundInfo = (BackgroundInfo) fVar;
        return oy0.f.a(this.background_url, backgroundInfo.background_url) && oy0.f.a(this.color, backgroundInfo.color);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.background_url;
            if (str != null) {
                aVar.j(1, str);
            }
            Color color = this.color;
            if (color != null) {
                aVar.i(2, color.computeSize());
                this.color.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.background_url;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            Color color2 = this.color;
            return color2 != null ? iJ + gl5.a.i(2, color2.computeSize()) : iJ;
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
        BackgroundInfo backgroundInfo = (BackgroundInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            backgroundInfo.background_url = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            Color color3 = new Color();
            if (bArr != null && bArr.length > 0) {
                color3.parseFrom(bArr);
            }
            backgroundInfo.color = color3;
        }
        return 0;
    }

    public BackgroundInfo setBackground_url(String str) {
        this.background_url = str;
        return this;
    }

    public BackgroundInfo setColor(Color color) {
        this.color = color;
        return this;
    }
}

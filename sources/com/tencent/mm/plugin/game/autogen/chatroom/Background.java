package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class Background extends f {
    public BgImgInfo img_info;
    public BgPagInfo pag_info;
    public int type;

    public static final Background create() {
        return new Background();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof Background)) {
            return false;
        }
        Background background = (Background) fVar;
        return oy0.f.a(Integer.valueOf(this.type), Integer.valueOf(background.type)) && oy0.f.a(this.pag_info, background.pag_info) && oy0.f.a(this.img_info, background.img_info);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.type);
            BgPagInfo bgPagInfo = this.pag_info;
            if (bgPagInfo != null) {
                aVar.i(2, bgPagInfo.computeSize());
                this.pag_info.writeFields(aVar);
            }
            BgImgInfo bgImgInfo = this.img_info;
            if (bgImgInfo != null) {
                aVar.i(3, bgImgInfo.computeSize());
                this.img_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.type) + 0;
            BgPagInfo bgPagInfo2 = this.pag_info;
            if (bgPagInfo2 != null) {
                iE += gl5.a.i(2, bgPagInfo2.computeSize());
            }
            BgImgInfo bgImgInfo2 = this.img_info;
            return bgImgInfo2 != null ? iE + gl5.a.i(3, bgImgInfo2.computeSize()) : iE;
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
        Background background = (Background) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            background.type = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                BgPagInfo bgPagInfo3 = new BgPagInfo();
                if (bArr != null && bArr.length > 0) {
                    bgPagInfo3.parseFrom(bArr);
                }
                background.pag_info = bgPagInfo3;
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
            BgImgInfo bgImgInfo3 = new BgImgInfo();
            if (bArr2 != null && bArr2.length > 0) {
                bgImgInfo3.parseFrom(bArr2);
            }
            background.img_info = bgImgInfo3;
        }
        return 0;
    }

    public Background setImg_info(BgImgInfo bgImgInfo) {
        this.img_info = bgImgInfo;
        return this;
    }

    public Background setPag_info(BgPagInfo bgPagInfo) {
        this.pag_info = bgPagInfo;
        return this;
    }

    public Background setType(int i16) {
        this.type = i16;
        return this;
    }
}

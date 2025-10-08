package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes4.dex */
public class BgPagInfo extends f {
    public String pag_url;
    public int play_time;

    public static final BgPagInfo create() {
        return new BgPagInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof BgPagInfo)) {
            return false;
        }
        BgPagInfo bgPagInfo = (BgPagInfo) fVar;
        return oy0.f.a(this.pag_url, bgPagInfo.pag_url) && oy0.f.a(Integer.valueOf(this.play_time), Integer.valueOf(bgPagInfo.play_time));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.pag_url;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.play_time);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.pag_url;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.play_time);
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
        BgPagInfo bgPagInfo = (BgPagInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bgPagInfo.pag_url = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        bgPagInfo.play_time = aVar3.g(iIntValue);
        return 0;
    }

    public BgPagInfo setPag_url(String str) {
        this.pag_url = str;
        return this;
    }

    public BgPagInfo setPlay_time(int i16) {
        this.play_time = i16;
        return this;
    }
}

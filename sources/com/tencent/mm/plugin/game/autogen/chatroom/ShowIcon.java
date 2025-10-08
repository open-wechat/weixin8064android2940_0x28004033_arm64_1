package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes4.dex */
public class ShowIcon extends f {
    public String dark_icon;
    public String light_icon;

    public static final ShowIcon create() {
        return new ShowIcon();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ShowIcon)) {
            return false;
        }
        ShowIcon showIcon = (ShowIcon) fVar;
        return oy0.f.a(this.light_icon, showIcon.light_icon) && oy0.f.a(this.dark_icon, showIcon.dark_icon);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.light_icon;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.dark_icon;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.light_icon;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.dark_icon;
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
        ShowIcon showIcon = (ShowIcon) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            showIcon.light_icon = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        showIcon.dark_icon = aVar3.k(iIntValue);
        return 0;
    }

    public ShowIcon setDark_icon(String str) {
        this.dark_icon = str;
        return this;
    }

    public ShowIcon setLight_icon(String str) {
        this.light_icon = str;
        return this;
    }
}

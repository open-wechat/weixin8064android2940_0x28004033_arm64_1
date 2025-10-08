package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes4.dex */
public class Color extends f {
    public String dark_color;
    public String h5_dark_color;
    public String h5_light_color;
    public String light_color;

    public static final Color create() {
        return new Color();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof Color)) {
            return false;
        }
        Color color = (Color) fVar;
        return oy0.f.a(this.light_color, color.light_color) && oy0.f.a(this.dark_color, color.dark_color) && oy0.f.a(this.h5_light_color, color.h5_light_color) && oy0.f.a(this.h5_dark_color, color.h5_dark_color);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.light_color;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.dark_color;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.h5_light_color;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.h5_dark_color;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.light_color;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.dark_color;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.h5_light_color;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.h5_dark_color;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
        Color color = (Color) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            color.light_color = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            color.dark_color = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            color.h5_light_color = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        color.h5_dark_color = aVar3.k(iIntValue);
        return 0;
    }

    public Color setDark_color(String str) {
        this.dark_color = str;
        return this;
    }

    public Color setH5_dark_color(String str) {
        this.h5_dark_color = str;
        return this;
    }

    public Color setH5_light_color(String str) {
        this.h5_light_color = str;
        return this;
    }

    public Color setLight_color(String str) {
        this.light_color = str;
        return this;
    }
}

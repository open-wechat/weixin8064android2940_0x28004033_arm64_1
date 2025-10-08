package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class RestrictRule extends f {
    public boolean can_pass;
    public Color color;
    public String rule_desc;
    public ShowIcon show_icon;

    public static final RestrictRule create() {
        return new RestrictRule();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof RestrictRule)) {
            return false;
        }
        RestrictRule restrictRule = (RestrictRule) fVar;
        return oy0.f.a(this.rule_desc, restrictRule.rule_desc) && oy0.f.a(Boolean.valueOf(this.can_pass), Boolean.valueOf(restrictRule.can_pass)) && oy0.f.a(this.color, restrictRule.color) && oy0.f.a(this.show_icon, restrictRule.show_icon);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.rule_desc;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.a(2, this.can_pass);
            Color color = this.color;
            if (color != null) {
                aVar.i(3, color.computeSize());
                this.color.writeFields(aVar);
            }
            ShowIcon showIcon = this.show_icon;
            if (showIcon != null) {
                aVar.i(4, showIcon.computeSize());
                this.show_icon.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.rule_desc;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.a(2, this.can_pass);
            Color color2 = this.color;
            if (color2 != null) {
                iJ += gl5.a.i(3, color2.computeSize());
            }
            ShowIcon showIcon2 = this.show_icon;
            return showIcon2 != null ? iJ + gl5.a.i(4, showIcon2.computeSize()) : iJ;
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
        RestrictRule restrictRule = (RestrictRule) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            restrictRule.rule_desc = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            restrictRule.can_pass = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                Color color3 = new Color();
                if (bArr != null && bArr.length > 0) {
                    color3.parseFrom(bArr);
                }
                restrictRule.color = color3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            ShowIcon showIcon3 = new ShowIcon();
            if (bArr2 != null && bArr2.length > 0) {
                showIcon3.parseFrom(bArr2);
            }
            restrictRule.show_icon = showIcon3;
        }
        return 0;
    }

    public RestrictRule setCan_pass(boolean z16) {
        this.can_pass = z16;
        return this;
    }

    public RestrictRule setColor(Color color) {
        this.color = color;
        return this;
    }

    public RestrictRule setRule_desc(String str) {
        this.rule_desc = str;
        return this;
    }

    public RestrictRule setShow_icon(ShowIcon showIcon) {
        this.show_icon = showIcon;
        return this;
    }
}

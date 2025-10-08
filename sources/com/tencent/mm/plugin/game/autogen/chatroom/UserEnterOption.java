package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes4.dex */
public class UserEnterOption extends f {
    public String avatar;
    public String option_desc;

    public static final UserEnterOption create() {
        return new UserEnterOption();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof UserEnterOption)) {
            return false;
        }
        UserEnterOption userEnterOption = (UserEnterOption) fVar;
        return oy0.f.a(this.avatar, userEnterOption.avatar) && oy0.f.a(this.option_desc, userEnterOption.option_desc);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.avatar;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.option_desc;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.avatar;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.option_desc;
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
        UserEnterOption userEnterOption = (UserEnterOption) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            userEnterOption.avatar = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        userEnterOption.option_desc = aVar3.k(iIntValue);
        return 0;
    }

    public UserEnterOption setAvatar(String str) {
        this.avatar = str;
        return this;
    }

    public UserEnterOption setOption_desc(String str) {
        this.option_desc = str;
        return this;
    }
}

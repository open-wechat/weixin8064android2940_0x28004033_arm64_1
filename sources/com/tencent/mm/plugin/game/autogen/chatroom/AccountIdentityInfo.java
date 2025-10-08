package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class AccountIdentityInfo extends f {
    public String auth_desc;
    public int auth_icon_type;
    public int auth_type;

    public static final AccountIdentityInfo create() {
        return new AccountIdentityInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof AccountIdentityInfo)) {
            return false;
        }
        AccountIdentityInfo accountIdentityInfo = (AccountIdentityInfo) fVar;
        return oy0.f.a(Integer.valueOf(this.auth_type), Integer.valueOf(accountIdentityInfo.auth_type)) && oy0.f.a(this.auth_desc, accountIdentityInfo.auth_desc) && oy0.f.a(Integer.valueOf(this.auth_icon_type), Integer.valueOf(accountIdentityInfo.auth_icon_type));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.auth_type);
            String str = this.auth_desc;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.auth_icon_type);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.auth_type) + 0;
            String str2 = this.auth_desc;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.auth_icon_type);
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
        AccountIdentityInfo accountIdentityInfo = (AccountIdentityInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            accountIdentityInfo.auth_type = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            accountIdentityInfo.auth_desc = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        accountIdentityInfo.auth_icon_type = aVar3.g(iIntValue);
        return 0;
    }

    public AccountIdentityInfo setAuth_desc(String str) {
        this.auth_desc = str;
        return this;
    }

    public AccountIdentityInfo setAuth_icon_type(int i16) {
        this.auth_icon_type = i16;
        return this;
    }

    public AccountIdentityInfo setAuth_type(int i16) {
        this.auth_type = i16;
        return this;
    }
}

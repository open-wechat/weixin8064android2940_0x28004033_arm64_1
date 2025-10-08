package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class AdminInfo extends f {
    public LinkedList<String> admin_username_list = new LinkedList<>();
    public String owner_username;

    public static final AdminInfo create() {
        return new AdminInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof AdminInfo)) {
            return false;
        }
        AdminInfo adminInfo = (AdminInfo) fVar;
        return oy0.f.a(this.owner_username, adminInfo.owner_username) && oy0.f.a(this.admin_username_list, adminInfo.admin_username_list);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.owner_username;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 1, this.admin_username_list);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.owner_username;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 1, this.admin_username_list);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.admin_username_list.clear();
            hl5.a aVar2 = new hl5.a(bArr, f.unknownTagHandler);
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
        AdminInfo adminInfo = (AdminInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            adminInfo.owner_username = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        adminInfo.admin_username_list.add(aVar3.k(iIntValue));
        return 0;
    }

    public AdminInfo setAdmin_username_list(LinkedList<String> linkedList) {
        this.admin_username_list = linkedList;
        return this;
    }

    public AdminInfo setOwner_username(String str) {
        this.owner_username = str;
        return this;
    }
}

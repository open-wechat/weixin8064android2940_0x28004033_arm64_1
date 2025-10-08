package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class RelievedBuySubInfo extends f {
    public String desc;
    public String icon;
    public int sub_type;
    public String title;

    public static final RelievedBuySubInfo create() {
        return new RelievedBuySubInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof RelievedBuySubInfo)) {
            return false;
        }
        RelievedBuySubInfo relievedBuySubInfo = (RelievedBuySubInfo) fVar;
        return oy0.f.a(Integer.valueOf(this.sub_type), Integer.valueOf(relievedBuySubInfo.sub_type)) && oy0.f.a(this.title, relievedBuySubInfo.title) && oy0.f.a(this.desc, relievedBuySubInfo.desc) && oy0.f.a(this.icon, relievedBuySubInfo.icon);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.sub_type);
            String str = this.title;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.desc;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.icon;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.sub_type) + 0;
            String str4 = this.title;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.desc;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.icon;
            return str6 != null ? iE + gl5.a.j(4, str6) : iE;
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
        RelievedBuySubInfo relievedBuySubInfo = (RelievedBuySubInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            relievedBuySubInfo.sub_type = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            relievedBuySubInfo.title = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            relievedBuySubInfo.desc = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        relievedBuySubInfo.icon = aVar3.k(iIntValue);
        return 0;
    }

    public RelievedBuySubInfo setDesc(String str) {
        this.desc = str;
        return this;
    }

    public RelievedBuySubInfo setIcon(String str) {
        this.icon = str;
        return this;
    }

    public RelievedBuySubInfo setSub_type(int i16) {
        this.sub_type = i16;
        return this;
    }

    public RelievedBuySubInfo setTitle(String str) {
        this.title = str;
        return this;
    }
}

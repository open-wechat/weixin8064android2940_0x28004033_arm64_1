package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class FeedBack extends f {
    public String jumpurl_prefix;
    public String title;

    public static final FeedBack create() {
        return new FeedBack();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FeedBack)) {
            return false;
        }
        FeedBack feedBack = (FeedBack) fVar;
        return oy0.f.a(this.title, feedBack.title) && oy0.f.a(this.jumpurl_prefix, feedBack.jumpurl_prefix);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.title;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.jumpurl_prefix;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.title;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.jumpurl_prefix;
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
        FeedBack feedBack = (FeedBack) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            feedBack.title = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        feedBack.jumpurl_prefix = aVar3.k(iIntValue);
        return 0;
    }

    public FeedBack setJumpurl_prefix(String str) {
        this.jumpurl_prefix = str;
        return this;
    }

    public FeedBack setTitle(String str) {
        this.title = str;
        return this;
    }
}

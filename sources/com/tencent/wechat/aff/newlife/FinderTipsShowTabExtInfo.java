package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class FinderTipsShowTabExtInfo extends f {
    private static final FinderTipsShowTabExtInfo DEFAULT_INSTANCE = new FinderTipsShowTabExtInfo();
    public int jumpPriority = 0;
    public String show_ext_info = "";

    public static FinderTipsShowTabExtInfo create() {
        return new FinderTipsShowTabExtInfo();
    }

    public static FinderTipsShowTabExtInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderTipsShowTabExtInfo newBuilder() {
        return new FinderTipsShowTabExtInfo();
    }

    public FinderTipsShowTabExtInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FinderTipsShowTabExtInfo)) {
            return false;
        }
        FinderTipsShowTabExtInfo finderTipsShowTabExtInfo = (FinderTipsShowTabExtInfo) fVar;
        return oy0.f.a(Integer.valueOf(this.jumpPriority), Integer.valueOf(finderTipsShowTabExtInfo.jumpPriority)) && oy0.f.a(this.show_ext_info, finderTipsShowTabExtInfo.show_ext_info);
    }

    public int getJumpPriority() {
        return this.jumpPriority;
    }

    public String getShowExtInfo() {
        return this.show_ext_info;
    }

    public String getShow_ext_info() {
        return this.show_ext_info;
    }

    public FinderTipsShowTabExtInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderTipsShowTabExtInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.jumpPriority);
            String str = this.show_ext_info;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.jumpPriority) + 0;
            String str2 = this.show_ext_info;
            return str2 != null ? iE + gl5.a.j(2, str2) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.jumpPriority = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.show_ext_info = aVar3.k(iIntValue);
        return 0;
    }

    public FinderTipsShowTabExtInfo setJumpPriority(int i16) {
        this.jumpPriority = i16;
        return this;
    }

    public FinderTipsShowTabExtInfo setShowExtInfo(String str) {
        this.show_ext_info = str;
        return this;
    }

    public FinderTipsShowTabExtInfo setShow_ext_info(String str) {
        this.show_ext_info = str;
        return this;
    }

    public FinderTipsShowTabExtInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderTipsShowTabExtInfo parseFrom(byte[] bArr) {
        return (FinderTipsShowTabExtInfo) super.parseFrom(bArr);
    }
}

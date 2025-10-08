package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class FinderTipsShowDiscoveryExtInfo extends f {
    private static final FinderTipsShowDiscoveryExtInfo DEFAULT_INSTANCE = new FinderTipsShowDiscoveryExtInfo();
    public String show_ext_info = "";

    public static FinderTipsShowDiscoveryExtInfo create() {
        return new FinderTipsShowDiscoveryExtInfo();
    }

    public static FinderTipsShowDiscoveryExtInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderTipsShowDiscoveryExtInfo newBuilder() {
        return new FinderTipsShowDiscoveryExtInfo();
    }

    public FinderTipsShowDiscoveryExtInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof FinderTipsShowDiscoveryExtInfo) && oy0.f.a(this.show_ext_info, ((FinderTipsShowDiscoveryExtInfo) fVar).show_ext_info);
    }

    public String getShowExtInfo() {
        return this.show_ext_info;
    }

    public String getShow_ext_info() {
        return this.show_ext_info;
    }

    public FinderTipsShowDiscoveryExtInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderTipsShowDiscoveryExtInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.show_ext_info;
            if (str != null) {
                aVar.j(1, str);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.show_ext_info;
            if (str2 != null) {
                return 0 + gl5.a.j(1, str2);
            }
            return 0;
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
        if (iIntValue != 1) {
            return -1;
        }
        this.show_ext_info = aVar3.k(iIntValue);
        return 0;
    }

    public FinderTipsShowDiscoveryExtInfo setShowExtInfo(String str) {
        this.show_ext_info = str;
        return this;
    }

    public FinderTipsShowDiscoveryExtInfo setShow_ext_info(String str) {
        this.show_ext_info = str;
        return this;
    }

    public FinderTipsShowDiscoveryExtInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderTipsShowDiscoveryExtInfo parseFrom(byte[] bArr) {
        return (FinderTipsShowDiscoveryExtInfo) super.parseFrom(bArr);
    }
}

package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class IconConfig extends f {
    private static final IconConfig DEFAULT_INSTANCE = new IconConfig();

    /* renamed from: id, reason: collision with root package name */
    public int f202963id = 0;
    public int positionFlag = 0;

    public static IconConfig create() {
        return new IconConfig();
    }

    public static IconConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IconConfig newBuilder() {
        return new IconConfig();
    }

    public IconConfig build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IconConfig)) {
            return false;
        }
        IconConfig iconConfig = (IconConfig) fVar;
        return oy0.f.a(Integer.valueOf(this.f202963id), Integer.valueOf(iconConfig.f202963id)) && oy0.f.a(Integer.valueOf(this.positionFlag), Integer.valueOf(iconConfig.positionFlag));
    }

    public int getId() {
        return this.f202963id;
    }

    public int getPositionFlag() {
        return this.positionFlag;
    }

    public IconConfig mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IconConfig();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.f202963id);
            aVar.e(2, this.positionFlag);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f202963id) + 0 + gl5.a.e(2, this.positionFlag);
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
            this.f202963id = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.positionFlag = aVar3.g(iIntValue);
        return 0;
    }

    public IconConfig setId(int i16) {
        this.f202963id = i16;
        return this;
    }

    public IconConfig setPositionFlag(int i16) {
        this.positionFlag = i16;
        return this;
    }

    public IconConfig mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IconConfig parseFrom(byte[] bArr) {
        return (IconConfig) super.parseFrom(bArr);
    }
}

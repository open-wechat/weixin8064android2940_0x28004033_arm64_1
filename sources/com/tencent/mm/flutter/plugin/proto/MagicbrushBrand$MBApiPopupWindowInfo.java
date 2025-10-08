package com.tencent.mm.flutter.plugin.proto;

import com.google.protobuf.b4;
import com.google.protobuf.e9;
import com.google.protobuf.g4;
import com.google.protobuf.j6;
import com.google.protobuf.j8;
import com.google.protobuf.k6;
import com.google.protobuf.k8;
import com.google.protobuf.l6;
import com.google.protobuf.q5;
import com.google.protobuf.r3;
import com.google.protobuf.r5;
import com.google.protobuf.sa;
import com.google.protobuf.t4;
import com.google.protobuf.w6;
import com.google.protobuf.wa;
import com.google.protobuf.y6;
import com.tencent.mm.plugin.appbrand.jsapi.share.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public final class MagicbrushBrand$MBApiPopupWindowInfo extends l6 implements MagicbrushBrand$MBApiPopupWindowInfoOrBuilder {

    /* renamed from: h, reason: collision with root package name */
    public static final MagicbrushBrand$MBApiPopupWindowInfo f63923h = new MagicbrushBrand$MBApiPopupWindowInfo();

    /* renamed from: i, reason: collision with root package name */
    public static final e9 f63924i = new AnonymousClass1();

    /* renamed from: d, reason: collision with root package name */
    public int f63925d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f63926e;

    /* renamed from: f, reason: collision with root package name */
    public int f63927f;

    /* renamed from: g, reason: collision with root package name */
    public byte f63928g;

    /* renamed from: com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfo$1, reason: invalid class name */
    public class AnonymousClass1 extends com.google.protobuf.g {
        @Override // com.google.protobuf.e9
        public MagicbrushBrand$MBApiPopupWindowInfo parsePartialFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
            return new MagicbrushBrand$MBApiPopupWindowInfo(d0Var, t4Var, null);
        }
    }

    public MagicbrushBrand$MBApiPopupWindowInfo(q5 q5Var, MagicbrushBrand$1 magicbrushBrand$1) {
        super(q5Var);
        this.f63928g = (byte) -1;
    }

    public static MagicbrushBrand$MBApiPopupWindowInfo getDefaultInstance() {
        return f63923h;
    }

    public static final r3 getDescriptor() {
        return m0.f64049a;
    }

    public static Builder newBuilder() {
        return f63923h.toBuilder();
    }

    public static MagicbrushBrand$MBApiPopupWindowInfo parseDelimitedFrom(InputStream inputStream) {
        return (MagicbrushBrand$MBApiPopupWindowInfo) l6.parseDelimitedWithIOException(f63924i, inputStream);
    }

    public static MagicbrushBrand$MBApiPopupWindowInfo parseFrom(ByteBuffer byteBuffer) {
        return (MagicbrushBrand$MBApiPopupWindowInfo) f63924i.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return f63924i;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MagicbrushBrand$MBApiPopupWindowInfo)) {
            return super.equals(obj);
        }
        MagicbrushBrand$MBApiPopupWindowInfo magicbrushBrand$MBApiPopupWindowInfo = (MagicbrushBrand$MBApiPopupWindowInfo) obj;
        if (hasMask() != magicbrushBrand$MBApiPopupWindowInfo.hasMask()) {
            return false;
        }
        if ((!hasMask() || getMask() == magicbrushBrand$MBApiPopupWindowInfo.getMask()) && hasMaskColor() == magicbrushBrand$MBApiPopupWindowInfo.hasMaskColor()) {
            return (!hasMaskColor() || getMaskColor() == magicbrushBrand$MBApiPopupWindowInfo.getMaskColor()) && this.unknownFields.equals(magicbrushBrand$MBApiPopupWindowInfo.unknownFields);
        }
        return false;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfoOrBuilder
    public boolean getMask() {
        return this.f63926e;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfoOrBuilder
    public int getMaskColor() {
        return this.f63927f;
    }

    public e9 getParserForType() {
        return f63924i;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f63925d & 1) != 0 ? 0 + com.google.protobuf.k0.b(1, this.f63926e) : 0;
        if ((this.f63925d & 2) != 0) {
            iB += com.google.protobuf.k0.k(2, this.f63927f);
        }
        int serializedSize = iB + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfoOrBuilder
    public boolean hasMask() {
        return (this.f63925d & 1) != 0;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfoOrBuilder
    public boolean hasMaskColor() {
        return (this.f63925d & 2) != 0;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = i1.CTRL_INDEX + getDescriptor().hashCode();
        if (hasMask()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + w6.a(getMask());
        }
        if (hasMaskColor()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getMaskColor();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = m0.f64050b;
        j6Var.c(MagicbrushBrand$MBApiPopupWindowInfo.class, Builder.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f63928g;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f63928g = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new MagicbrushBrand$MBApiPopupWindowInfo();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f63925d & 1) != 0) {
            k0Var.x(1, this.f63926e);
        }
        if ((this.f63925d & 2) != 0) {
            k0Var.H(2, this.f63927f);
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static final class Builder extends q5 implements MagicbrushBrand$MBApiPopupWindowInfoOrBuilder {

        /* renamed from: d, reason: collision with root package name */
        public int f63929d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f63930e;

        /* renamed from: f, reason: collision with root package name */
        public int f63931f;

        public Builder(r5 r5Var, MagicbrushBrand$1 magicbrushBrand$1) {
            super(r5Var);
            MagicbrushBrand$MBApiPopupWindowInfo magicbrushBrand$MBApiPopupWindowInfo = MagicbrushBrand$MBApiPopupWindowInfo.f63923h;
        }

        public static final r3 getDescriptor() {
            return m0.f64049a;
        }

        public Builder clearMask() {
            this.f63929d &= -2;
            this.f63930e = false;
            onChanged();
            return this;
        }

        public Builder clearMaskColor() {
            this.f63929d &= -3;
            this.f63931f = 0;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.j8, com.google.protobuf.r8
        public r3 getDescriptorForType() {
            return m0.f64049a;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfoOrBuilder
        public boolean getMask() {
            return this.f63930e;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfoOrBuilder
        public int getMaskColor() {
            return this.f63931f;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfoOrBuilder
        public boolean hasMask() {
            return (this.f63929d & 1) != 0;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfoOrBuilder
        public boolean hasMaskColor() {
            return (this.f63929d & 2) != 0;
        }

        @Override // com.google.protobuf.q5
        public j6 internalGetFieldAccessorTable() {
            j6 j6Var = m0.f64050b;
            j6Var.c(MagicbrushBrand$MBApiPopupWindowInfo.class, Builder.class);
            return j6Var;
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.p8
        public final boolean isInitialized() {
            return true;
        }

        public Builder setMask(boolean z16) {
            this.f63929d |= 1;
            this.f63930e = z16;
            onChanged();
            return this;
        }

        public Builder setMaskColor(int i16) {
            this.f63929d |= 2;
            this.f63931f = i16;
            onChanged();
            return this;
        }

        public Builder(MagicbrushBrand$1 magicbrushBrand$1) {
            super(null);
            MagicbrushBrand$MBApiPopupWindowInfo magicbrushBrand$MBApiPopupWindowInfo = MagicbrushBrand$MBApiPopupWindowInfo.f63923h;
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.j8
        public Builder addRepeatedField(b4 b4Var, Object obj) {
            super.addRepeatedField(b4Var, obj);
            return this;
        }

        @Override // com.google.protobuf.n8, com.google.protobuf.j8
        public MagicbrushBrand$MBApiPopupWindowInfo build() {
            MagicbrushBrand$MBApiPopupWindowInfo magicbrushBrand$MBApiPopupWindowInfoBuildPartial = buildPartial();
            if (magicbrushBrand$MBApiPopupWindowInfoBuildPartial.isInitialized()) {
                return magicbrushBrand$MBApiPopupWindowInfoBuildPartial;
            }
            throw com.google.protobuf.a.newUninitializedMessageException((k8) magicbrushBrand$MBApiPopupWindowInfoBuildPartial);
        }

        @Override // com.google.protobuf.n8, com.google.protobuf.j8
        public MagicbrushBrand$MBApiPopupWindowInfo buildPartial() {
            int i16;
            MagicbrushBrand$MBApiPopupWindowInfo magicbrushBrand$MBApiPopupWindowInfo = new MagicbrushBrand$MBApiPopupWindowInfo(this, null);
            int i17 = this.f63929d;
            if ((i17 & 1) != 0) {
                magicbrushBrand$MBApiPopupWindowInfo.f63926e = this.f63930e;
                i16 = 1;
            } else {
                i16 = 0;
            }
            if ((i17 & 2) != 0) {
                magicbrushBrand$MBApiPopupWindowInfo.f63927f = this.f63931f;
                i16 |= 2;
            }
            magicbrushBrand$MBApiPopupWindowInfo.f63925d = i16;
            onBuilt();
            return magicbrushBrand$MBApiPopupWindowInfo;
        }

        @Override // com.google.protobuf.q5
        public Builder clearField(b4 b4Var) {
            super.clearField(b4Var);
            return this;
        }

        @Override // com.google.protobuf.p8, com.google.protobuf.r8
        public MagicbrushBrand$MBApiPopupWindowInfo getDefaultInstanceForType() {
            return MagicbrushBrand$MBApiPopupWindowInfo.getDefaultInstance();
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.j8
        public Builder setField(b4 b4Var, Object obj) {
            super.setField(b4Var, obj);
            return this;
        }

        @Override // com.google.protobuf.q5
        public Builder setRepeatedField(b4 b4Var, int i16, Object obj) {
            super.setRepeatedField(b4Var, i16, obj);
            return this;
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.j8
        public final Builder setUnknownFields(wa waVar) {
            super.setUnknownFields(waVar);
            return this;
        }

        @Override // com.google.protobuf.q5
        /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m77clearOneof(g4 g4Var) {
            super.m77clearOneof(g4Var);
            return this;
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.a
        /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
        public final Builder m82mergeUnknownFields(wa waVar) {
            return (Builder) super.m82mergeUnknownFields(waVar);
        }

        @Override // com.google.protobuf.q5
        /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m76clear() {
            super.m76clear();
            this.f63930e = false;
            int i16 = this.f63929d & (-2);
            this.f63931f = 0;
            this.f63929d = i16 & (-3);
            return this;
        }

        @Override // com.google.protobuf.q5
        /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m81clone() {
            return (Builder) super.m81clone();
        }

        @Override // com.google.protobuf.a, com.google.protobuf.j8
        public Builder mergeFrom(k8 k8Var) {
            if (k8Var instanceof MagicbrushBrand$MBApiPopupWindowInfo) {
                return mergeFrom((MagicbrushBrand$MBApiPopupWindowInfo) k8Var);
            }
            super.mergeFrom(k8Var);
            return this;
        }

        public Builder mergeFrom(MagicbrushBrand$MBApiPopupWindowInfo magicbrushBrand$MBApiPopupWindowInfo) {
            if (magicbrushBrand$MBApiPopupWindowInfo == MagicbrushBrand$MBApiPopupWindowInfo.getDefaultInstance()) {
                return this;
            }
            if (magicbrushBrand$MBApiPopupWindowInfo.hasMask()) {
                setMask(magicbrushBrand$MBApiPopupWindowInfo.getMask());
            }
            if (magicbrushBrand$MBApiPopupWindowInfo.hasMaskColor()) {
                setMaskColor(magicbrushBrand$MBApiPopupWindowInfo.getMaskColor());
            }
            m82mergeUnknownFields(((l6) magicbrushBrand$MBApiPopupWindowInfo).unknownFields);
            onChanged();
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x001f  */
        @Override // com.google.protobuf.a, com.google.protobuf.n8
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfo.Builder mergeFrom(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.google.protobuf.e9 r1 = com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfo.f63924i     // Catch: java.lang.Throwable -> Lf com.google.protobuf.y6 -> L11
                java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.y6 -> L11
                com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfo r3 = (com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfo) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.y6 -> L11
                if (r3 == 0) goto Le
                r2.mergeFrom(r3)
            Le:
                return r2
            Lf:
                r3 = move-exception
                goto L1d
            L11:
                r3 = move-exception
                com.google.protobuf.o8 r4 = r3.f27355d     // Catch: java.lang.Throwable -> Lf
                com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfo r4 = (com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfo) r4     // Catch: java.lang.Throwable -> Lf
                java.io.IOException r3 = r3.j()     // Catch: java.lang.Throwable -> L1b
                throw r3     // Catch: java.lang.Throwable -> L1b
            L1b:
                r3 = move-exception
                r0 = r4
            L1d:
                if (r0 == 0) goto L22
                r2.mergeFrom(r0)
            L22:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfo.Builder.mergeFrom(com.google.protobuf.d0, com.google.protobuf.t4):com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfo$Builder");
        }
    }

    public static Builder newBuilder(MagicbrushBrand$MBApiPopupWindowInfo magicbrushBrand$MBApiPopupWindowInfo) {
        return f63923h.toBuilder().mergeFrom(magicbrushBrand$MBApiPopupWindowInfo);
    }

    public static MagicbrushBrand$MBApiPopupWindowInfo parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (MagicbrushBrand$MBApiPopupWindowInfo) f63924i.parseFrom(byteBuffer, t4Var);
    }

    public MagicbrushBrand$MBApiPopupWindowInfo() {
        this.f63928g = (byte) -1;
    }

    public static MagicbrushBrand$MBApiPopupWindowInfo parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (MagicbrushBrand$MBApiPopupWindowInfo) l6.parseDelimitedWithIOException(f63924i, inputStream, t4Var);
    }

    public static MagicbrushBrand$MBApiPopupWindowInfo parseFrom(com.google.protobuf.y yVar) {
        return (MagicbrushBrand$MBApiPopupWindowInfo) f63924i.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public MagicbrushBrand$MBApiPopupWindowInfo getDefaultInstanceForType() {
        return f63923h;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public Builder newBuilderForType() {
        return newBuilder();
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public Builder toBuilder() {
        return this == f63923h ? new Builder(null) : new Builder(null).mergeFrom(this);
    }

    public static MagicbrushBrand$MBApiPopupWindowInfo parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (MagicbrushBrand$MBApiPopupWindowInfo) f63924i.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new Builder(r5Var, null);
    }

    public MagicbrushBrand$MBApiPopupWindowInfo(com.google.protobuf.d0 d0Var, t4 t4Var, MagicbrushBrand$1 magicbrushBrand$1) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 8) {
                            this.f63925d |= 1;
                            this.f63926e = d0Var.l();
                        } else if (iF != 16) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f63925d |= 2;
                            this.f63927f = d0Var.t();
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = this;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = this;
                    throw y6Var;
                }
            } finally {
                this.unknownFields = saVarB.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static MagicbrushBrand$MBApiPopupWindowInfo parseFrom(byte[] bArr) {
        return (MagicbrushBrand$MBApiPopupWindowInfo) f63924i.parseFrom(bArr);
    }

    public static MagicbrushBrand$MBApiPopupWindowInfo parseFrom(byte[] bArr, t4 t4Var) {
        return (MagicbrushBrand$MBApiPopupWindowInfo) f63924i.parseFrom(bArr, t4Var);
    }

    public static MagicbrushBrand$MBApiPopupWindowInfo parseFrom(InputStream inputStream) {
        return (MagicbrushBrand$MBApiPopupWindowInfo) l6.parseWithIOException(f63924i, inputStream);
    }

    public static MagicbrushBrand$MBApiPopupWindowInfo parseFrom(InputStream inputStream, t4 t4Var) {
        return (MagicbrushBrand$MBApiPopupWindowInfo) l6.parseWithIOException(f63924i, inputStream, t4Var);
    }

    public static MagicbrushBrand$MBApiPopupWindowInfo parseFrom(com.google.protobuf.d0 d0Var) {
        return (MagicbrushBrand$MBApiPopupWindowInfo) l6.parseWithIOException(f63924i, d0Var);
    }

    public static MagicbrushBrand$MBApiPopupWindowInfo parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (MagicbrushBrand$MBApiPopupWindowInfo) l6.parseWithIOException(f63924i, d0Var, t4Var);
    }
}

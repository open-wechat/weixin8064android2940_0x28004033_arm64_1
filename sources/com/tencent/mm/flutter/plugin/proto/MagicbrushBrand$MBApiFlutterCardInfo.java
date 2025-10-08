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
public final class MagicbrushBrand$MBApiFlutterCardInfo extends l6 implements MagicbrushBrand$MBApiFlutterCardInfoOrBuilder {

    /* renamed from: i, reason: collision with root package name */
    public static final MagicbrushBrand$MBApiFlutterCardInfo f63912i = new MagicbrushBrand$MBApiFlutterCardInfo();

    /* renamed from: m, reason: collision with root package name */
    public static final e9 f63913m = new AnonymousClass1();

    /* renamed from: d, reason: collision with root package name */
    public int f63914d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f63915e;

    /* renamed from: f, reason: collision with root package name */
    public int f63916f;

    /* renamed from: g, reason: collision with root package name */
    public int f63917g;

    /* renamed from: h, reason: collision with root package name */
    public byte f63918h;

    /* renamed from: com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo$1, reason: invalid class name */
    public class AnonymousClass1 extends com.google.protobuf.g {
        @Override // com.google.protobuf.e9
        public MagicbrushBrand$MBApiFlutterCardInfo parsePartialFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
            return new MagicbrushBrand$MBApiFlutterCardInfo(d0Var, t4Var, null);
        }
    }

    public MagicbrushBrand$MBApiFlutterCardInfo(q5 q5Var, MagicbrushBrand$1 magicbrushBrand$1) {
        super(q5Var);
        this.f63918h = (byte) -1;
    }

    public static MagicbrushBrand$MBApiFlutterCardInfo getDefaultInstance() {
        return f63912i;
    }

    public static final r3 getDescriptor() {
        return m0.f64053e;
    }

    public static Builder newBuilder() {
        return f63912i.toBuilder();
    }

    public static MagicbrushBrand$MBApiFlutterCardInfo parseDelimitedFrom(InputStream inputStream) {
        return (MagicbrushBrand$MBApiFlutterCardInfo) l6.parseDelimitedWithIOException(f63913m, inputStream);
    }

    public static MagicbrushBrand$MBApiFlutterCardInfo parseFrom(ByteBuffer byteBuffer) {
        return (MagicbrushBrand$MBApiFlutterCardInfo) f63913m.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return f63913m;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MagicbrushBrand$MBApiFlutterCardInfo)) {
            return super.equals(obj);
        }
        MagicbrushBrand$MBApiFlutterCardInfo magicbrushBrand$MBApiFlutterCardInfo = (MagicbrushBrand$MBApiFlutterCardInfo) obj;
        if (hasIsRecCard() != magicbrushBrand$MBApiFlutterCardInfo.hasIsRecCard()) {
            return false;
        }
        if ((hasIsRecCard() && getIsRecCard() != magicbrushBrand$MBApiFlutterCardInfo.getIsRecCard()) || hasPos() != magicbrushBrand$MBApiFlutterCardInfo.hasPos()) {
            return false;
        }
        if ((!hasPos() || getPos() == magicbrushBrand$MBApiFlutterCardInfo.getPos()) && hasSubPos() == magicbrushBrand$MBApiFlutterCardInfo.hasSubPos()) {
            return (!hasSubPos() || getSubPos() == magicbrushBrand$MBApiFlutterCardInfo.getSubPos()) && this.unknownFields.equals(magicbrushBrand$MBApiFlutterCardInfo.unknownFields);
        }
        return false;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfoOrBuilder
    public boolean getIsRecCard() {
        return this.f63915e;
    }

    public e9 getParserForType() {
        return f63913m;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfoOrBuilder
    public int getPos() {
        return this.f63916f;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iB = (this.f63914d & 1) != 0 ? 0 + com.google.protobuf.k0.b(1, this.f63915e) : 0;
        if ((this.f63914d & 2) != 0) {
            iB += com.google.protobuf.k0.k(2, this.f63916f);
        }
        if ((this.f63914d & 4) != 0) {
            iB += com.google.protobuf.k0.k(3, this.f63917g);
        }
        int serializedSize = iB + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfoOrBuilder
    public int getSubPos() {
        return this.f63917g;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfoOrBuilder
    public boolean hasIsRecCard() {
        return (this.f63914d & 1) != 0;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfoOrBuilder
    public boolean hasPos() {
        return (this.f63914d & 2) != 0;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfoOrBuilder
    public boolean hasSubPos() {
        return (this.f63914d & 4) != 0;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = i1.CTRL_INDEX + getDescriptor().hashCode();
        if (hasIsRecCard()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + w6.a(getIsRecCard());
        }
        if (hasPos()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getPos();
        }
        if (hasSubPos()) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getSubPos();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = m0.f64054f;
        j6Var.c(MagicbrushBrand$MBApiFlutterCardInfo.class, Builder.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f63918h;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f63918h = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new MagicbrushBrand$MBApiFlutterCardInfo();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f63914d & 1) != 0) {
            k0Var.x(1, this.f63915e);
        }
        if ((this.f63914d & 2) != 0) {
            k0Var.H(2, this.f63916f);
        }
        if ((this.f63914d & 4) != 0) {
            k0Var.H(3, this.f63917g);
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static final class Builder extends q5 implements MagicbrushBrand$MBApiFlutterCardInfoOrBuilder {

        /* renamed from: d, reason: collision with root package name */
        public int f63919d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f63920e;

        /* renamed from: f, reason: collision with root package name */
        public int f63921f;

        /* renamed from: g, reason: collision with root package name */
        public int f63922g;

        public Builder(MagicbrushBrand$1 magicbrushBrand$1) {
            super(null);
            MagicbrushBrand$MBApiFlutterCardInfo magicbrushBrand$MBApiFlutterCardInfo = MagicbrushBrand$MBApiFlutterCardInfo.f63912i;
        }

        public static final r3 getDescriptor() {
            return m0.f64053e;
        }

        public Builder clearIsRecCard() {
            this.f63919d &= -2;
            this.f63920e = false;
            onChanged();
            return this;
        }

        public Builder clearPos() {
            this.f63919d &= -3;
            this.f63921f = 0;
            onChanged();
            return this;
        }

        public Builder clearSubPos() {
            this.f63919d &= -5;
            this.f63922g = 0;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.j8, com.google.protobuf.r8
        public r3 getDescriptorForType() {
            return m0.f64053e;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfoOrBuilder
        public boolean getIsRecCard() {
            return this.f63920e;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfoOrBuilder
        public int getPos() {
            return this.f63921f;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfoOrBuilder
        public int getSubPos() {
            return this.f63922g;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfoOrBuilder
        public boolean hasIsRecCard() {
            return (this.f63919d & 1) != 0;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfoOrBuilder
        public boolean hasPos() {
            return (this.f63919d & 2) != 0;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfoOrBuilder
        public boolean hasSubPos() {
            return (this.f63919d & 4) != 0;
        }

        @Override // com.google.protobuf.q5
        public j6 internalGetFieldAccessorTable() {
            j6 j6Var = m0.f64054f;
            j6Var.c(MagicbrushBrand$MBApiFlutterCardInfo.class, Builder.class);
            return j6Var;
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.p8
        public final boolean isInitialized() {
            return true;
        }

        public Builder setIsRecCard(boolean z16) {
            this.f63919d |= 1;
            this.f63920e = z16;
            onChanged();
            return this;
        }

        public Builder setPos(int i16) {
            this.f63919d |= 2;
            this.f63921f = i16;
            onChanged();
            return this;
        }

        public Builder setSubPos(int i16) {
            this.f63919d |= 4;
            this.f63922g = i16;
            onChanged();
            return this;
        }

        public Builder(r5 r5Var, MagicbrushBrand$1 magicbrushBrand$1) {
            super(r5Var);
            MagicbrushBrand$MBApiFlutterCardInfo magicbrushBrand$MBApiFlutterCardInfo = MagicbrushBrand$MBApiFlutterCardInfo.f63912i;
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.j8
        public Builder addRepeatedField(b4 b4Var, Object obj) {
            super.addRepeatedField(b4Var, obj);
            return this;
        }

        @Override // com.google.protobuf.n8, com.google.protobuf.j8
        public MagicbrushBrand$MBApiFlutterCardInfo build() {
            MagicbrushBrand$MBApiFlutterCardInfo magicbrushBrand$MBApiFlutterCardInfoBuildPartial = buildPartial();
            if (magicbrushBrand$MBApiFlutterCardInfoBuildPartial.isInitialized()) {
                return magicbrushBrand$MBApiFlutterCardInfoBuildPartial;
            }
            throw com.google.protobuf.a.newUninitializedMessageException((k8) magicbrushBrand$MBApiFlutterCardInfoBuildPartial);
        }

        @Override // com.google.protobuf.n8, com.google.protobuf.j8
        public MagicbrushBrand$MBApiFlutterCardInfo buildPartial() {
            int i16;
            MagicbrushBrand$MBApiFlutterCardInfo magicbrushBrand$MBApiFlutterCardInfo = new MagicbrushBrand$MBApiFlutterCardInfo(this, null);
            int i17 = this.f63919d;
            if ((i17 & 1) != 0) {
                magicbrushBrand$MBApiFlutterCardInfo.f63915e = this.f63920e;
                i16 = 1;
            } else {
                i16 = 0;
            }
            if ((i17 & 2) != 0) {
                magicbrushBrand$MBApiFlutterCardInfo.f63916f = this.f63921f;
                i16 |= 2;
            }
            if ((i17 & 4) != 0) {
                magicbrushBrand$MBApiFlutterCardInfo.f63917g = this.f63922g;
                i16 |= 4;
            }
            magicbrushBrand$MBApiFlutterCardInfo.f63914d = i16;
            onBuilt();
            return magicbrushBrand$MBApiFlutterCardInfo;
        }

        @Override // com.google.protobuf.q5
        public Builder clearField(b4 b4Var) {
            super.clearField(b4Var);
            return this;
        }

        @Override // com.google.protobuf.p8, com.google.protobuf.r8
        public MagicbrushBrand$MBApiFlutterCardInfo getDefaultInstanceForType() {
            return MagicbrushBrand$MBApiFlutterCardInfo.getDefaultInstance();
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
        public Builder m69clearOneof(g4 g4Var) {
            super.m69clearOneof(g4Var);
            return this;
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.a
        /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
        public final Builder m74mergeUnknownFields(wa waVar) {
            return (Builder) super.m74mergeUnknownFields(waVar);
        }

        @Override // com.google.protobuf.q5
        /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m68clear() {
            super.m68clear();
            this.f63920e = false;
            int i16 = this.f63919d & (-2);
            this.f63921f = 0;
            this.f63922g = 0;
            this.f63919d = i16 & (-3) & (-5);
            return this;
        }

        @Override // com.google.protobuf.q5
        /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m73clone() {
            return (Builder) super.m73clone();
        }

        @Override // com.google.protobuf.a, com.google.protobuf.j8
        public Builder mergeFrom(k8 k8Var) {
            if (k8Var instanceof MagicbrushBrand$MBApiFlutterCardInfo) {
                return mergeFrom((MagicbrushBrand$MBApiFlutterCardInfo) k8Var);
            }
            super.mergeFrom(k8Var);
            return this;
        }

        public Builder mergeFrom(MagicbrushBrand$MBApiFlutterCardInfo magicbrushBrand$MBApiFlutterCardInfo) {
            if (magicbrushBrand$MBApiFlutterCardInfo == MagicbrushBrand$MBApiFlutterCardInfo.getDefaultInstance()) {
                return this;
            }
            if (magicbrushBrand$MBApiFlutterCardInfo.hasIsRecCard()) {
                setIsRecCard(magicbrushBrand$MBApiFlutterCardInfo.getIsRecCard());
            }
            if (magicbrushBrand$MBApiFlutterCardInfo.hasPos()) {
                setPos(magicbrushBrand$MBApiFlutterCardInfo.getPos());
            }
            if (magicbrushBrand$MBApiFlutterCardInfo.hasSubPos()) {
                setSubPos(magicbrushBrand$MBApiFlutterCardInfo.getSubPos());
            }
            m74mergeUnknownFields(((l6) magicbrushBrand$MBApiFlutterCardInfo).unknownFields);
            onChanged();
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x001f  */
        @Override // com.google.protobuf.a, com.google.protobuf.n8
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo.Builder mergeFrom(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.google.protobuf.e9 r1 = com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo.f63913m     // Catch: java.lang.Throwable -> Lf com.google.protobuf.y6 -> L11
                java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.y6 -> L11
                com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo r3 = (com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.y6 -> L11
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
                com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo r4 = (com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo.Builder.mergeFrom(com.google.protobuf.d0, com.google.protobuf.t4):com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterCardInfo$Builder");
        }
    }

    public static Builder newBuilder(MagicbrushBrand$MBApiFlutterCardInfo magicbrushBrand$MBApiFlutterCardInfo) {
        return f63912i.toBuilder().mergeFrom(magicbrushBrand$MBApiFlutterCardInfo);
    }

    public static MagicbrushBrand$MBApiFlutterCardInfo parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (MagicbrushBrand$MBApiFlutterCardInfo) f63913m.parseFrom(byteBuffer, t4Var);
    }

    public MagicbrushBrand$MBApiFlutterCardInfo() {
        this.f63918h = (byte) -1;
    }

    public static MagicbrushBrand$MBApiFlutterCardInfo parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (MagicbrushBrand$MBApiFlutterCardInfo) l6.parseDelimitedWithIOException(f63913m, inputStream, t4Var);
    }

    public static MagicbrushBrand$MBApiFlutterCardInfo parseFrom(com.google.protobuf.y yVar) {
        return (MagicbrushBrand$MBApiFlutterCardInfo) f63913m.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public MagicbrushBrand$MBApiFlutterCardInfo getDefaultInstanceForType() {
        return f63912i;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public Builder newBuilderForType() {
        return newBuilder();
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public Builder toBuilder() {
        return this == f63912i ? new Builder(null) : new Builder(null).mergeFrom(this);
    }

    public static MagicbrushBrand$MBApiFlutterCardInfo parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (MagicbrushBrand$MBApiFlutterCardInfo) f63913m.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new Builder(r5Var, null);
    }

    public MagicbrushBrand$MBApiFlutterCardInfo(com.google.protobuf.d0 d0Var, t4 t4Var, MagicbrushBrand$1 magicbrushBrand$1) {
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
                            this.f63914d |= 1;
                            this.f63915e = d0Var.l();
                        } else if (iF == 16) {
                            this.f63914d |= 2;
                            this.f63916f = d0Var.t();
                        } else if (iF != 24) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f63914d |= 4;
                            this.f63917g = d0Var.t();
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

    public static MagicbrushBrand$MBApiFlutterCardInfo parseFrom(byte[] bArr) {
        return (MagicbrushBrand$MBApiFlutterCardInfo) f63913m.parseFrom(bArr);
    }

    public static MagicbrushBrand$MBApiFlutterCardInfo parseFrom(byte[] bArr, t4 t4Var) {
        return (MagicbrushBrand$MBApiFlutterCardInfo) f63913m.parseFrom(bArr, t4Var);
    }

    public static MagicbrushBrand$MBApiFlutterCardInfo parseFrom(InputStream inputStream) {
        return (MagicbrushBrand$MBApiFlutterCardInfo) l6.parseWithIOException(f63913m, inputStream);
    }

    public static MagicbrushBrand$MBApiFlutterCardInfo parseFrom(InputStream inputStream, t4 t4Var) {
        return (MagicbrushBrand$MBApiFlutterCardInfo) l6.parseWithIOException(f63913m, inputStream, t4Var);
    }

    public static MagicbrushBrand$MBApiFlutterCardInfo parseFrom(com.google.protobuf.d0 d0Var) {
        return (MagicbrushBrand$MBApiFlutterCardInfo) l6.parseWithIOException(f63913m, d0Var);
    }

    public static MagicbrushBrand$MBApiFlutterCardInfo parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (MagicbrushBrand$MBApiFlutterCardInfo) l6.parseWithIOException(f63913m, d0Var, t4Var);
    }
}

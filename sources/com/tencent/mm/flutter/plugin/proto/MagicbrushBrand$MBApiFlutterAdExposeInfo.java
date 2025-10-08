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
public final class MagicbrushBrand$MBApiFlutterAdExposeInfo extends l6 implements MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder {

    /* renamed from: m, reason: collision with root package name */
    public static final MagicbrushBrand$MBApiFlutterAdExposeInfo f63899m = new MagicbrushBrand$MBApiFlutterAdExposeInfo();

    /* renamed from: n, reason: collision with root package name */
    public static final e9 f63900n = new AnonymousClass1();

    /* renamed from: d, reason: collision with root package name */
    public int f63901d;

    /* renamed from: e, reason: collision with root package name */
    public int f63902e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f63903f;

    /* renamed from: g, reason: collision with root package name */
    public int f63904g;

    /* renamed from: h, reason: collision with root package name */
    public long f63905h;

    /* renamed from: i, reason: collision with root package name */
    public byte f63906i;

    /* renamed from: com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfo$1, reason: invalid class name */
    public class AnonymousClass1 extends com.google.protobuf.g {
        @Override // com.google.protobuf.e9
        public MagicbrushBrand$MBApiFlutterAdExposeInfo parsePartialFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
            return new MagicbrushBrand$MBApiFlutterAdExposeInfo(d0Var, t4Var, null);
        }
    }

    public MagicbrushBrand$MBApiFlutterAdExposeInfo(q5 q5Var, MagicbrushBrand$1 magicbrushBrand$1) {
        super(q5Var);
        this.f63906i = (byte) -1;
    }

    public static MagicbrushBrand$MBApiFlutterAdExposeInfo getDefaultInstance() {
        return f63899m;
    }

    public static final r3 getDescriptor() {
        return m0.f64055g;
    }

    public static Builder newBuilder() {
        return f63899m.toBuilder();
    }

    public static MagicbrushBrand$MBApiFlutterAdExposeInfo parseDelimitedFrom(InputStream inputStream) {
        return (MagicbrushBrand$MBApiFlutterAdExposeInfo) l6.parseDelimitedWithIOException(f63900n, inputStream);
    }

    public static MagicbrushBrand$MBApiFlutterAdExposeInfo parseFrom(ByteBuffer byteBuffer) {
        return (MagicbrushBrand$MBApiFlutterAdExposeInfo) f63900n.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return f63900n;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MagicbrushBrand$MBApiFlutterAdExposeInfo)) {
            return super.equals(obj);
        }
        MagicbrushBrand$MBApiFlutterAdExposeInfo magicbrushBrand$MBApiFlutterAdExposeInfo = (MagicbrushBrand$MBApiFlutterAdExposeInfo) obj;
        if (hasCardType() != magicbrushBrand$MBApiFlutterAdExposeInfo.hasCardType()) {
            return false;
        }
        if ((hasCardType() && getCardType() != magicbrushBrand$MBApiFlutterAdExposeInfo.getCardType()) || hasFrameSetName() != magicbrushBrand$MBApiFlutterAdExposeInfo.hasFrameSetName()) {
            return false;
        }
        if ((hasFrameSetName() && !getFrameSetName().equals(magicbrushBrand$MBApiFlutterAdExposeInfo.getFrameSetName())) || hasExposeType() != magicbrushBrand$MBApiFlutterAdExposeInfo.hasExposeType()) {
            return false;
        }
        if ((!hasExposeType() || getExposeType() == magicbrushBrand$MBApiFlutterAdExposeInfo.getExposeType()) && hasExposeTime() == magicbrushBrand$MBApiFlutterAdExposeInfo.hasExposeTime()) {
            return (!hasExposeTime() || getExposeTime() == magicbrushBrand$MBApiFlutterAdExposeInfo.getExposeTime()) && this.unknownFields.equals(magicbrushBrand$MBApiFlutterAdExposeInfo.unknownFields);
        }
        return false;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
    public int getCardType() {
        return this.f63902e;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
    public long getExposeTime() {
        return this.f63905h;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
    public int getExposeType() {
        return this.f63904g;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
    public String getFrameSetName() {
        Object obj = this.f63903f;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f63903f = strS;
        }
        return strS;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
    public com.google.protobuf.y getFrameSetNameBytes() {
        Object obj = this.f63903f;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.f63903f = yVarJ;
        return yVarJ;
    }

    public e9 getParserForType() {
        return f63900n;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iK = (this.f63901d & 1) != 0 ? 0 + com.google.protobuf.k0.k(1, this.f63902e) : 0;
        if ((this.f63901d & 2) != 0) {
            iK += l6.computeStringSize(2, this.f63903f);
        }
        if ((this.f63901d & 4) != 0) {
            iK += com.google.protobuf.k0.k(3, this.f63904g);
        }
        if ((this.f63901d & 8) != 0) {
            iK += com.google.protobuf.k0.s(4, this.f63905h);
        }
        int serializedSize = iK + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
    public boolean hasCardType() {
        return (this.f63901d & 1) != 0;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
    public boolean hasExposeTime() {
        return (this.f63901d & 8) != 0;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
    public boolean hasExposeType() {
        return (this.f63901d & 4) != 0;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
    public boolean hasFrameSetName() {
        return (this.f63901d & 2) != 0;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = i1.CTRL_INDEX + getDescriptor().hashCode();
        if (hasCardType()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getCardType();
        }
        if (hasFrameSetName()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getFrameSetName().hashCode();
        }
        if (hasExposeType()) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getExposeType();
        }
        if (hasExposeTime()) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + w6.b(getExposeTime());
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = m0.f64056h;
        j6Var.c(MagicbrushBrand$MBApiFlutterAdExposeInfo.class, Builder.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f63906i;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f63906i = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new MagicbrushBrand$MBApiFlutterAdExposeInfo();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f63901d & 1) != 0) {
            k0Var.H(1, this.f63902e);
        }
        if ((this.f63901d & 2) != 0) {
            l6.writeString(k0Var, 2, this.f63903f);
        }
        if ((this.f63901d & 4) != 0) {
            k0Var.H(3, this.f63904g);
        }
        if ((this.f63901d & 8) != 0) {
            k0Var.T(4, this.f63905h);
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static final class Builder extends q5 implements MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder {

        /* renamed from: d, reason: collision with root package name */
        public int f63907d;

        /* renamed from: e, reason: collision with root package name */
        public int f63908e;

        /* renamed from: f, reason: collision with root package name */
        public Object f63909f;

        /* renamed from: g, reason: collision with root package name */
        public int f63910g;

        /* renamed from: h, reason: collision with root package name */
        public long f63911h;

        public Builder(MagicbrushBrand$1 magicbrushBrand$1) {
            super(null);
            this.f63909f = "";
            MagicbrushBrand$MBApiFlutterAdExposeInfo magicbrushBrand$MBApiFlutterAdExposeInfo = MagicbrushBrand$MBApiFlutterAdExposeInfo.f63899m;
        }

        public static final r3 getDescriptor() {
            return m0.f64055g;
        }

        public Builder clearCardType() {
            this.f63907d &= -2;
            this.f63908e = 0;
            onChanged();
            return this;
        }

        public Builder clearExposeTime() {
            this.f63907d &= -9;
            this.f63911h = 0L;
            onChanged();
            return this;
        }

        public Builder clearExposeType() {
            this.f63907d &= -5;
            this.f63910g = 0;
            onChanged();
            return this;
        }

        public Builder clearFrameSetName() {
            this.f63907d &= -3;
            this.f63909f = MagicbrushBrand$MBApiFlutterAdExposeInfo.getDefaultInstance().getFrameSetName();
            onChanged();
            return this;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
        public int getCardType() {
            return this.f63908e;
        }

        @Override // com.google.protobuf.j8, com.google.protobuf.r8
        public r3 getDescriptorForType() {
            return m0.f64055g;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
        public long getExposeTime() {
            return this.f63911h;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
        public int getExposeType() {
            return this.f63910g;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
        public String getFrameSetName() {
            Object obj = this.f63909f;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
            String strS = yVar.s();
            if (yVar.m()) {
                this.f63909f = strS;
            }
            return strS;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
        public com.google.protobuf.y getFrameSetNameBytes() {
            Object obj = this.f63909f;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.y) obj;
            }
            com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
            this.f63909f = yVarJ;
            return yVarJ;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
        public boolean hasCardType() {
            return (this.f63907d & 1) != 0;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
        public boolean hasExposeTime() {
            return (this.f63907d & 8) != 0;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
        public boolean hasExposeType() {
            return (this.f63907d & 4) != 0;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder
        public boolean hasFrameSetName() {
            return (this.f63907d & 2) != 0;
        }

        @Override // com.google.protobuf.q5
        public j6 internalGetFieldAccessorTable() {
            j6 j6Var = m0.f64056h;
            j6Var.c(MagicbrushBrand$MBApiFlutterAdExposeInfo.class, Builder.class);
            return j6Var;
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.p8
        public final boolean isInitialized() {
            return true;
        }

        public Builder setCardType(int i16) {
            this.f63907d |= 1;
            this.f63908e = i16;
            onChanged();
            return this;
        }

        public Builder setExposeTime(long j16) {
            this.f63907d |= 8;
            this.f63911h = j16;
            onChanged();
            return this;
        }

        public Builder setExposeType(int i16) {
            this.f63907d |= 4;
            this.f63910g = i16;
            onChanged();
            return this;
        }

        public Builder setFrameSetName(String str) {
            str.getClass();
            this.f63907d |= 2;
            this.f63909f = str;
            onChanged();
            return this;
        }

        public Builder setFrameSetNameBytes(com.google.protobuf.y yVar) {
            yVar.getClass();
            this.f63907d |= 2;
            this.f63909f = yVar;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.j8
        public Builder addRepeatedField(b4 b4Var, Object obj) {
            super.addRepeatedField(b4Var, obj);
            return this;
        }

        @Override // com.google.protobuf.n8, com.google.protobuf.j8
        public MagicbrushBrand$MBApiFlutterAdExposeInfo build() {
            MagicbrushBrand$MBApiFlutterAdExposeInfo magicbrushBrand$MBApiFlutterAdExposeInfoBuildPartial = buildPartial();
            if (magicbrushBrand$MBApiFlutterAdExposeInfoBuildPartial.isInitialized()) {
                return magicbrushBrand$MBApiFlutterAdExposeInfoBuildPartial;
            }
            throw com.google.protobuf.a.newUninitializedMessageException((k8) magicbrushBrand$MBApiFlutterAdExposeInfoBuildPartial);
        }

        @Override // com.google.protobuf.n8, com.google.protobuf.j8
        public MagicbrushBrand$MBApiFlutterAdExposeInfo buildPartial() {
            int i16;
            MagicbrushBrand$MBApiFlutterAdExposeInfo magicbrushBrand$MBApiFlutterAdExposeInfo = new MagicbrushBrand$MBApiFlutterAdExposeInfo(this, null);
            int i17 = this.f63907d;
            if ((i17 & 1) != 0) {
                magicbrushBrand$MBApiFlutterAdExposeInfo.f63902e = this.f63908e;
                i16 = 1;
            } else {
                i16 = 0;
            }
            if ((i17 & 2) != 0) {
                i16 |= 2;
            }
            magicbrushBrand$MBApiFlutterAdExposeInfo.f63903f = this.f63909f;
            if ((i17 & 4) != 0) {
                magicbrushBrand$MBApiFlutterAdExposeInfo.f63904g = this.f63910g;
                i16 |= 4;
            }
            if ((i17 & 8) != 0) {
                magicbrushBrand$MBApiFlutterAdExposeInfo.f63905h = this.f63911h;
                i16 |= 8;
            }
            magicbrushBrand$MBApiFlutterAdExposeInfo.f63901d = i16;
            onBuilt();
            return magicbrushBrand$MBApiFlutterAdExposeInfo;
        }

        @Override // com.google.protobuf.q5
        public Builder clearField(b4 b4Var) {
            super.clearField(b4Var);
            return this;
        }

        @Override // com.google.protobuf.p8, com.google.protobuf.r8
        public MagicbrushBrand$MBApiFlutterAdExposeInfo getDefaultInstanceForType() {
            return MagicbrushBrand$MBApiFlutterAdExposeInfo.getDefaultInstance();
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

        public Builder(r5 r5Var, MagicbrushBrand$1 magicbrushBrand$1) {
            super(r5Var);
            this.f63909f = "";
            MagicbrushBrand$MBApiFlutterAdExposeInfo magicbrushBrand$MBApiFlutterAdExposeInfo = MagicbrushBrand$MBApiFlutterAdExposeInfo.f63899m;
        }

        @Override // com.google.protobuf.q5
        /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m61clearOneof(g4 g4Var) {
            super.m61clearOneof(g4Var);
            return this;
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.a
        /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
        public final Builder m66mergeUnknownFields(wa waVar) {
            return (Builder) super.m66mergeUnknownFields(waVar);
        }

        @Override // com.google.protobuf.q5
        /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m60clear() {
            super.m60clear();
            this.f63908e = 0;
            int i16 = this.f63907d & (-2);
            this.f63909f = "";
            this.f63910g = 0;
            this.f63911h = 0L;
            this.f63907d = i16 & (-3) & (-5) & (-9);
            return this;
        }

        @Override // com.google.protobuf.q5
        /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m65clone() {
            return (Builder) super.m65clone();
        }

        @Override // com.google.protobuf.a, com.google.protobuf.j8
        public Builder mergeFrom(k8 k8Var) {
            if (k8Var instanceof MagicbrushBrand$MBApiFlutterAdExposeInfo) {
                return mergeFrom((MagicbrushBrand$MBApiFlutterAdExposeInfo) k8Var);
            }
            super.mergeFrom(k8Var);
            return this;
        }

        public Builder mergeFrom(MagicbrushBrand$MBApiFlutterAdExposeInfo magicbrushBrand$MBApiFlutterAdExposeInfo) {
            if (magicbrushBrand$MBApiFlutterAdExposeInfo == MagicbrushBrand$MBApiFlutterAdExposeInfo.getDefaultInstance()) {
                return this;
            }
            if (magicbrushBrand$MBApiFlutterAdExposeInfo.hasCardType()) {
                setCardType(magicbrushBrand$MBApiFlutterAdExposeInfo.getCardType());
            }
            if (magicbrushBrand$MBApiFlutterAdExposeInfo.hasFrameSetName()) {
                this.f63907d |= 2;
                this.f63909f = magicbrushBrand$MBApiFlutterAdExposeInfo.f63903f;
                onChanged();
            }
            if (magicbrushBrand$MBApiFlutterAdExposeInfo.hasExposeType()) {
                setExposeType(magicbrushBrand$MBApiFlutterAdExposeInfo.getExposeType());
            }
            if (magicbrushBrand$MBApiFlutterAdExposeInfo.hasExposeTime()) {
                setExposeTime(magicbrushBrand$MBApiFlutterAdExposeInfo.getExposeTime());
            }
            m66mergeUnknownFields(((l6) magicbrushBrand$MBApiFlutterAdExposeInfo).unknownFields);
            onChanged();
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x001f  */
        @Override // com.google.protobuf.a, com.google.protobuf.n8
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfo.Builder mergeFrom(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.google.protobuf.e9 r1 = com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfo.f63900n     // Catch: java.lang.Throwable -> Lf com.google.protobuf.y6 -> L11
                java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.y6 -> L11
                com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfo r3 = (com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfo) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.y6 -> L11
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
                com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfo r4 = (com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfo) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfo.Builder.mergeFrom(com.google.protobuf.d0, com.google.protobuf.t4):com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiFlutterAdExposeInfo$Builder");
        }
    }

    public static Builder newBuilder(MagicbrushBrand$MBApiFlutterAdExposeInfo magicbrushBrand$MBApiFlutterAdExposeInfo) {
        return f63899m.toBuilder().mergeFrom(magicbrushBrand$MBApiFlutterAdExposeInfo);
    }

    public static MagicbrushBrand$MBApiFlutterAdExposeInfo parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (MagicbrushBrand$MBApiFlutterAdExposeInfo) f63900n.parseFrom(byteBuffer, t4Var);
    }

    public MagicbrushBrand$MBApiFlutterAdExposeInfo() {
        this.f63906i = (byte) -1;
        this.f63903f = "";
    }

    public static MagicbrushBrand$MBApiFlutterAdExposeInfo parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (MagicbrushBrand$MBApiFlutterAdExposeInfo) l6.parseDelimitedWithIOException(f63900n, inputStream, t4Var);
    }

    public static MagicbrushBrand$MBApiFlutterAdExposeInfo parseFrom(com.google.protobuf.y yVar) {
        return (MagicbrushBrand$MBApiFlutterAdExposeInfo) f63900n.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public MagicbrushBrand$MBApiFlutterAdExposeInfo getDefaultInstanceForType() {
        return f63899m;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public Builder newBuilderForType() {
        return newBuilder();
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public Builder toBuilder() {
        return this == f63899m ? new Builder(null) : new Builder(null).mergeFrom(this);
    }

    public static MagicbrushBrand$MBApiFlutterAdExposeInfo parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (MagicbrushBrand$MBApiFlutterAdExposeInfo) f63900n.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new Builder(r5Var, null);
    }

    public static MagicbrushBrand$MBApiFlutterAdExposeInfo parseFrom(byte[] bArr) {
        return (MagicbrushBrand$MBApiFlutterAdExposeInfo) f63900n.parseFrom(bArr);
    }

    public MagicbrushBrand$MBApiFlutterAdExposeInfo(com.google.protobuf.d0 d0Var, t4 t4Var, MagicbrushBrand$1 magicbrushBrand$1) {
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
                            this.f63901d |= 1;
                            this.f63902e = d0Var.t();
                        } else if (iF == 18) {
                            com.google.protobuf.y yVarM = d0Var.m();
                            this.f63901d |= 2;
                            this.f63903f = yVarM;
                        } else if (iF == 24) {
                            this.f63901d |= 4;
                            this.f63904g = d0Var.t();
                        } else if (iF != 32) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            this.f63901d |= 8;
                            this.f63905h = d0Var.H();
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

    public static MagicbrushBrand$MBApiFlutterAdExposeInfo parseFrom(byte[] bArr, t4 t4Var) {
        return (MagicbrushBrand$MBApiFlutterAdExposeInfo) f63900n.parseFrom(bArr, t4Var);
    }

    public static MagicbrushBrand$MBApiFlutterAdExposeInfo parseFrom(InputStream inputStream) {
        return (MagicbrushBrand$MBApiFlutterAdExposeInfo) l6.parseWithIOException(f63900n, inputStream);
    }

    public static MagicbrushBrand$MBApiFlutterAdExposeInfo parseFrom(InputStream inputStream, t4 t4Var) {
        return (MagicbrushBrand$MBApiFlutterAdExposeInfo) l6.parseWithIOException(f63900n, inputStream, t4Var);
    }

    public static MagicbrushBrand$MBApiFlutterAdExposeInfo parseFrom(com.google.protobuf.d0 d0Var) {
        return (MagicbrushBrand$MBApiFlutterAdExposeInfo) l6.parseWithIOException(f63900n, d0Var);
    }

    public static MagicbrushBrand$MBApiFlutterAdExposeInfo parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (MagicbrushBrand$MBApiFlutterAdExposeInfo) l6.parseWithIOException(f63900n, d0Var, t4Var);
    }
}

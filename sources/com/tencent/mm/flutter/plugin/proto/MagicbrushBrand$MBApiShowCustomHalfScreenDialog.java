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
import com.google.protobuf.wa;
import com.google.protobuf.y6;
import com.tencent.mm.plugin.appbrand.jsapi.share.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public final class MagicbrushBrand$MBApiShowCustomHalfScreenDialog extends l6 implements MagicbrushBrand$MBApiShowCustomHalfScreenDialogOrBuilder {

    /* renamed from: g, reason: collision with root package name */
    public static final MagicbrushBrand$MBApiShowCustomHalfScreenDialog f63932g = new MagicbrushBrand$MBApiShowCustomHalfScreenDialog();

    /* renamed from: h, reason: collision with root package name */
    public static final e9 f63933h = new AnonymousClass1();

    /* renamed from: d, reason: collision with root package name */
    public int f63934d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f63935e;

    /* renamed from: f, reason: collision with root package name */
    public byte f63936f;

    /* renamed from: com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialog$1, reason: invalid class name */
    public class AnonymousClass1 extends com.google.protobuf.g {
        @Override // com.google.protobuf.e9
        public MagicbrushBrand$MBApiShowCustomHalfScreenDialog parsePartialFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
            return new MagicbrushBrand$MBApiShowCustomHalfScreenDialog(d0Var, t4Var, null);
        }
    }

    public MagicbrushBrand$MBApiShowCustomHalfScreenDialog(q5 q5Var, MagicbrushBrand$1 magicbrushBrand$1) {
        super(q5Var);
        this.f63936f = (byte) -1;
    }

    public static MagicbrushBrand$MBApiShowCustomHalfScreenDialog getDefaultInstance() {
        return f63932g;
    }

    public static final r3 getDescriptor() {
        return m0.f64051c;
    }

    public static Builder newBuilder() {
        return f63932g.toBuilder();
    }

    public static MagicbrushBrand$MBApiShowCustomHalfScreenDialog parseDelimitedFrom(InputStream inputStream) {
        return (MagicbrushBrand$MBApiShowCustomHalfScreenDialog) l6.parseDelimitedWithIOException(f63933h, inputStream);
    }

    public static MagicbrushBrand$MBApiShowCustomHalfScreenDialog parseFrom(ByteBuffer byteBuffer) {
        return (MagicbrushBrand$MBApiShowCustomHalfScreenDialog) f63933h.parseFrom(byteBuffer);
    }

    public static e9 parser() {
        return f63933h;
    }

    @Override // com.google.protobuf.c
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MagicbrushBrand$MBApiShowCustomHalfScreenDialog)) {
            return super.equals(obj);
        }
        MagicbrushBrand$MBApiShowCustomHalfScreenDialog magicbrushBrand$MBApiShowCustomHalfScreenDialog = (MagicbrushBrand$MBApiShowCustomHalfScreenDialog) obj;
        if (hasExtra() != magicbrushBrand$MBApiShowCustomHalfScreenDialog.hasExtra()) {
            return false;
        }
        return (!hasExtra() || getExtra().equals(magicbrushBrand$MBApiShowCustomHalfScreenDialog.getExtra())) && this.unknownFields.equals(magicbrushBrand$MBApiShowCustomHalfScreenDialog.unknownFields);
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialogOrBuilder
    public String getExtra() {
        Object obj = this.f63935e;
        if (obj instanceof String) {
            return (String) obj;
        }
        com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
        String strS = yVar.s();
        if (yVar.m()) {
            this.f63935e = strS;
        }
        return strS;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialogOrBuilder
    public com.google.protobuf.y getExtraBytes() {
        Object obj = this.f63935e;
        if (!(obj instanceof String)) {
            return (com.google.protobuf.y) obj;
        }
        com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
        this.f63935e = yVarJ;
        return yVarJ;
    }

    public e9 getParserForType() {
        return f63933h;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        int iComputeStringSize = ((this.f63934d & 1) != 0 ? 0 + l6.computeStringSize(1, this.f63935e) : 0) + this.unknownFields.getSerializedSize();
        this.memoizedSize = iComputeStringSize;
        return iComputeStringSize;
    }

    @Override // com.google.protobuf.r8
    public final wa getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialogOrBuilder
    public boolean hasExtra() {
        return (this.f63934d & 1) != 0;
    }

    @Override // com.google.protobuf.c
    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        int iHashCode = i1.CTRL_INDEX + getDescriptor().hashCode();
        if (hasExtra()) {
            iHashCode = (((iHashCode * 37) + 1) * 53) + getExtra().hashCode();
        }
        int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.l6
    public j6 internalGetFieldAccessorTable() {
        j6 j6Var = m0.f64052d;
        j6Var.c(MagicbrushBrand$MBApiShowCustomHalfScreenDialog.class, Builder.class);
        return j6Var;
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.p8
    public final boolean isInitialized() {
        byte b16 = this.f63936f;
        if (b16 == 1) {
            return true;
        }
        if (b16 == 0) {
            return false;
        }
        this.f63936f = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.l6
    public Object newInstance(k6 k6Var) {
        return new MagicbrushBrand$MBApiShowCustomHalfScreenDialog();
    }

    @Override // com.google.protobuf.l6, com.google.protobuf.o8
    public void writeTo(com.google.protobuf.k0 k0Var) {
        if ((this.f63934d & 1) != 0) {
            l6.writeString(k0Var, 1, this.f63935e);
        }
        this.unknownFields.writeTo(k0Var);
    }

    public static final class Builder extends q5 implements MagicbrushBrand$MBApiShowCustomHalfScreenDialogOrBuilder {

        /* renamed from: d, reason: collision with root package name */
        public int f63937d;

        /* renamed from: e, reason: collision with root package name */
        public Object f63938e;

        public Builder(MagicbrushBrand$1 magicbrushBrand$1) {
            super(null);
            this.f63938e = "";
            MagicbrushBrand$MBApiShowCustomHalfScreenDialog magicbrushBrand$MBApiShowCustomHalfScreenDialog = MagicbrushBrand$MBApiShowCustomHalfScreenDialog.f63932g;
        }

        public static final r3 getDescriptor() {
            return m0.f64051c;
        }

        public Builder clearExtra() {
            this.f63937d &= -2;
            this.f63938e = MagicbrushBrand$MBApiShowCustomHalfScreenDialog.getDefaultInstance().getExtra();
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.j8, com.google.protobuf.r8
        public r3 getDescriptorForType() {
            return m0.f64051c;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialogOrBuilder
        public String getExtra() {
            Object obj = this.f63938e;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.y yVar = (com.google.protobuf.y) obj;
            String strS = yVar.s();
            if (yVar.m()) {
                this.f63938e = strS;
            }
            return strS;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialogOrBuilder
        public com.google.protobuf.y getExtraBytes() {
            Object obj = this.f63938e;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.y) obj;
            }
            com.google.protobuf.y yVarJ = com.google.protobuf.y.j((String) obj);
            this.f63938e = yVarJ;
            return yVarJ;
        }

        @Override // com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialogOrBuilder
        public boolean hasExtra() {
            return (this.f63937d & 1) != 0;
        }

        @Override // com.google.protobuf.q5
        public j6 internalGetFieldAccessorTable() {
            j6 j6Var = m0.f64052d;
            j6Var.c(MagicbrushBrand$MBApiShowCustomHalfScreenDialog.class, Builder.class);
            return j6Var;
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.p8
        public final boolean isInitialized() {
            return true;
        }

        public Builder setExtra(String str) {
            str.getClass();
            this.f63937d |= 1;
            this.f63938e = str;
            onChanged();
            return this;
        }

        public Builder setExtraBytes(com.google.protobuf.y yVar) {
            yVar.getClass();
            this.f63937d |= 1;
            this.f63938e = yVar;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.j8
        public Builder addRepeatedField(b4 b4Var, Object obj) {
            super.addRepeatedField(b4Var, obj);
            return this;
        }

        @Override // com.google.protobuf.n8, com.google.protobuf.j8
        public MagicbrushBrand$MBApiShowCustomHalfScreenDialog build() {
            MagicbrushBrand$MBApiShowCustomHalfScreenDialog magicbrushBrand$MBApiShowCustomHalfScreenDialogBuildPartial = buildPartial();
            if (magicbrushBrand$MBApiShowCustomHalfScreenDialogBuildPartial.isInitialized()) {
                return magicbrushBrand$MBApiShowCustomHalfScreenDialogBuildPartial;
            }
            throw com.google.protobuf.a.newUninitializedMessageException((k8) magicbrushBrand$MBApiShowCustomHalfScreenDialogBuildPartial);
        }

        @Override // com.google.protobuf.n8, com.google.protobuf.j8
        public MagicbrushBrand$MBApiShowCustomHalfScreenDialog buildPartial() {
            MagicbrushBrand$MBApiShowCustomHalfScreenDialog magicbrushBrand$MBApiShowCustomHalfScreenDialog = new MagicbrushBrand$MBApiShowCustomHalfScreenDialog(this, null);
            int i16 = (this.f63937d & 1) == 0 ? 0 : 1;
            magicbrushBrand$MBApiShowCustomHalfScreenDialog.f63935e = this.f63938e;
            magicbrushBrand$MBApiShowCustomHalfScreenDialog.f63934d = i16;
            onBuilt();
            return magicbrushBrand$MBApiShowCustomHalfScreenDialog;
        }

        @Override // com.google.protobuf.q5
        public Builder clearField(b4 b4Var) {
            super.clearField(b4Var);
            return this;
        }

        @Override // com.google.protobuf.p8, com.google.protobuf.r8
        public MagicbrushBrand$MBApiShowCustomHalfScreenDialog getDefaultInstanceForType() {
            return MagicbrushBrand$MBApiShowCustomHalfScreenDialog.getDefaultInstance();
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
            this.f63938e = "";
            MagicbrushBrand$MBApiShowCustomHalfScreenDialog magicbrushBrand$MBApiShowCustomHalfScreenDialog = MagicbrushBrand$MBApiShowCustomHalfScreenDialog.f63932g;
        }

        @Override // com.google.protobuf.q5
        /* renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m85clearOneof(g4 g4Var) {
            super.m85clearOneof(g4Var);
            return this;
        }

        @Override // com.google.protobuf.q5, com.google.protobuf.a
        /* renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
        public final Builder m90mergeUnknownFields(wa waVar) {
            return (Builder) super.m90mergeUnknownFields(waVar);
        }

        @Override // com.google.protobuf.q5
        /* renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m84clear() {
            super.m84clear();
            this.f63938e = "";
            this.f63937d &= -2;
            return this;
        }

        @Override // com.google.protobuf.q5
        /* renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m89clone() {
            return (Builder) super.m89clone();
        }

        @Override // com.google.protobuf.a, com.google.protobuf.j8
        public Builder mergeFrom(k8 k8Var) {
            if (k8Var instanceof MagicbrushBrand$MBApiShowCustomHalfScreenDialog) {
                return mergeFrom((MagicbrushBrand$MBApiShowCustomHalfScreenDialog) k8Var);
            }
            super.mergeFrom(k8Var);
            return this;
        }

        public Builder mergeFrom(MagicbrushBrand$MBApiShowCustomHalfScreenDialog magicbrushBrand$MBApiShowCustomHalfScreenDialog) {
            if (magicbrushBrand$MBApiShowCustomHalfScreenDialog == MagicbrushBrand$MBApiShowCustomHalfScreenDialog.getDefaultInstance()) {
                return this;
            }
            if (magicbrushBrand$MBApiShowCustomHalfScreenDialog.hasExtra()) {
                this.f63937d |= 1;
                this.f63938e = magicbrushBrand$MBApiShowCustomHalfScreenDialog.f63935e;
                onChanged();
            }
            m90mergeUnknownFields(((l6) magicbrushBrand$MBApiShowCustomHalfScreenDialog).unknownFields);
            onChanged();
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x001f  */
        @Override // com.google.protobuf.a, com.google.protobuf.n8
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialog.Builder mergeFrom(com.google.protobuf.d0 r3, com.google.protobuf.t4 r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.google.protobuf.e9 r1 = com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialog.f63933h     // Catch: java.lang.Throwable -> Lf com.google.protobuf.y6 -> L11
                java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> Lf com.google.protobuf.y6 -> L11
                com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialog r3 = (com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialog) r3     // Catch: java.lang.Throwable -> Lf com.google.protobuf.y6 -> L11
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
                com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialog r4 = (com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialog) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialog.Builder.mergeFrom(com.google.protobuf.d0, com.google.protobuf.t4):com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialog$Builder");
        }
    }

    public static Builder newBuilder(MagicbrushBrand$MBApiShowCustomHalfScreenDialog magicbrushBrand$MBApiShowCustomHalfScreenDialog) {
        return f63932g.toBuilder().mergeFrom(magicbrushBrand$MBApiShowCustomHalfScreenDialog);
    }

    public static MagicbrushBrand$MBApiShowCustomHalfScreenDialog parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
        return (MagicbrushBrand$MBApiShowCustomHalfScreenDialog) f63933h.parseFrom(byteBuffer, t4Var);
    }

    public MagicbrushBrand$MBApiShowCustomHalfScreenDialog() {
        this.f63936f = (byte) -1;
        this.f63935e = "";
    }

    public static MagicbrushBrand$MBApiShowCustomHalfScreenDialog parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
        return (MagicbrushBrand$MBApiShowCustomHalfScreenDialog) l6.parseDelimitedWithIOException(f63933h, inputStream, t4Var);
    }

    public static MagicbrushBrand$MBApiShowCustomHalfScreenDialog parseFrom(com.google.protobuf.y yVar) {
        return (MagicbrushBrand$MBApiShowCustomHalfScreenDialog) f63933h.parseFrom(yVar);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public MagicbrushBrand$MBApiShowCustomHalfScreenDialog getDefaultInstanceForType() {
        return f63932g;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public Builder newBuilderForType() {
        return newBuilder();
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public Builder toBuilder() {
        return this == f63932g ? new Builder(null) : new Builder(null).mergeFrom(this);
    }

    public static MagicbrushBrand$MBApiShowCustomHalfScreenDialog parseFrom(com.google.protobuf.y yVar, t4 t4Var) {
        return (MagicbrushBrand$MBApiShowCustomHalfScreenDialog) f63933h.parseFrom(yVar, t4Var);
    }

    @Override // com.google.protobuf.l6
    public j8 newBuilderForType(r5 r5Var) {
        return new Builder(r5Var, null);
    }

    public static MagicbrushBrand$MBApiShowCustomHalfScreenDialog parseFrom(byte[] bArr) {
        return (MagicbrushBrand$MBApiShowCustomHalfScreenDialog) f63933h.parseFrom(bArr);
    }

    public MagicbrushBrand$MBApiShowCustomHalfScreenDialog(com.google.protobuf.d0 d0Var, t4 t4Var, MagicbrushBrand$1 magicbrushBrand$1) {
        this();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF != 10) {
                            if (!parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        } else {
                            com.google.protobuf.y yVarM = d0Var.m();
                            this.f63934d = 1 | this.f63934d;
                            this.f63935e = yVarM;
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

    public static MagicbrushBrand$MBApiShowCustomHalfScreenDialog parseFrom(byte[] bArr, t4 t4Var) {
        return (MagicbrushBrand$MBApiShowCustomHalfScreenDialog) f63933h.parseFrom(bArr, t4Var);
    }

    public static MagicbrushBrand$MBApiShowCustomHalfScreenDialog parseFrom(InputStream inputStream) {
        return (MagicbrushBrand$MBApiShowCustomHalfScreenDialog) l6.parseWithIOException(f63933h, inputStream);
    }

    public static MagicbrushBrand$MBApiShowCustomHalfScreenDialog parseFrom(InputStream inputStream, t4 t4Var) {
        return (MagicbrushBrand$MBApiShowCustomHalfScreenDialog) l6.parseWithIOException(f63933h, inputStream, t4Var);
    }

    public static MagicbrushBrand$MBApiShowCustomHalfScreenDialog parseFrom(com.google.protobuf.d0 d0Var) {
        return (MagicbrushBrand$MBApiShowCustomHalfScreenDialog) l6.parseWithIOException(f63933h, d0Var);
    }

    public static MagicbrushBrand$MBApiShowCustomHalfScreenDialog parseFrom(com.google.protobuf.d0 d0Var, t4 t4Var) {
        return (MagicbrushBrand$MBApiShowCustomHalfScreenDialog) l6.parseWithIOException(f63933h, d0Var, t4Var);
    }
}

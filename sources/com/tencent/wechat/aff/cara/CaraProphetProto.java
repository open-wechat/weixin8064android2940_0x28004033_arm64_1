package com.tencent.wechat.aff.cara;

import com.google.protobuf.d0;
import com.google.protobuf.e9;
import com.google.protobuf.h5;
import com.google.protobuf.i5;
import com.google.protobuf.l5;
import com.google.protobuf.n5;
import com.google.protobuf.o8;
import com.google.protobuf.p8;
import com.google.protobuf.t4;
import com.google.protobuf.y;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public final class CaraProphetProto {

    /* renamed from: com.tencent.wechat.aff.cara.CaraProphetProto$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[l5.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class CaraPredictionPositive extends n5 implements CaraPredictionPositiveOrBuilder {
        private static final CaraPredictionPositive DEFAULT_INSTANCE;
        private static volatile e9 PARSER = null;
        public static final int POSITIVE_FIELD_NUMBER = 2;
        public static final int PROB_FIELD_NUMBER = 3;
        public static final int UUID_FIELD_NUMBER = 1;
        private int bitField0_;
        private boolean positive_;
        private float prob_;
        private byte memoizedIsInitialized = 2;
        private String uuid_ = "";

        public static final class Builder extends h5 implements CaraPredictionPositiveOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearPositive() {
                copyOnWrite();
                ((CaraPredictionPositive) this.instance).clearPositive();
                return this;
            }

            public Builder clearProb() {
                copyOnWrite();
                ((CaraPredictionPositive) this.instance).clearProb();
                return this;
            }

            public Builder clearUuid() {
                copyOnWrite();
                ((CaraPredictionPositive) this.instance).clearUuid();
                return this;
            }

            @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
            public boolean getPositive() {
                return ((CaraPredictionPositive) this.instance).getPositive();
            }

            @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
            public float getProb() {
                return ((CaraPredictionPositive) this.instance).getProb();
            }

            @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
            public String getUuid() {
                return ((CaraPredictionPositive) this.instance).getUuid();
            }

            @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
            public y getUuidBytes() {
                return ((CaraPredictionPositive) this.instance).getUuidBytes();
            }

            @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
            public boolean hasPositive() {
                return ((CaraPredictionPositive) this.instance).hasPositive();
            }

            @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
            public boolean hasProb() {
                return ((CaraPredictionPositive) this.instance).hasProb();
            }

            @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
            public boolean hasUuid() {
                return ((CaraPredictionPositive) this.instance).hasUuid();
            }

            public Builder setPositive(boolean z16) {
                copyOnWrite();
                ((CaraPredictionPositive) this.instance).setPositive(z16);
                return this;
            }

            public Builder setProb(float f16) {
                copyOnWrite();
                ((CaraPredictionPositive) this.instance).setProb(f16);
                return this;
            }

            public Builder setUuid(String str) {
                copyOnWrite();
                ((CaraPredictionPositive) this.instance).setUuid(str);
                return this;
            }

            public Builder setUuidBytes(y yVar) {
                copyOnWrite();
                ((CaraPredictionPositive) this.instance).setUuidBytes(yVar);
                return this;
            }

            private Builder() {
                super(CaraPredictionPositive.DEFAULT_INSTANCE);
            }
        }

        static {
            CaraPredictionPositive caraPredictionPositive = new CaraPredictionPositive();
            DEFAULT_INSTANCE = caraPredictionPositive;
            n5.registerDefaultInstance(CaraPredictionPositive.class, caraPredictionPositive);
        }

        private CaraPredictionPositive() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPositive() {
            this.bitField0_ &= -3;
            this.positive_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProb() {
            this.bitField0_ &= -5;
            this.prob_ = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUuid() {
            this.bitField0_ &= -2;
            this.uuid_ = getDefaultInstance().getUuid();
        }

        public static CaraPredictionPositive getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static CaraPredictionPositive parseDelimitedFrom(InputStream inputStream) {
            return (CaraPredictionPositive) n5.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CaraPredictionPositive parseFrom(ByteBuffer byteBuffer) {
            return (CaraPredictionPositive) n5.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static e9 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPositive(boolean z16) {
            this.bitField0_ |= 2;
            this.positive_ = z16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProb(float f16) {
            this.bitField0_ |= 4;
            this.prob_ = f16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUuid(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.uuid_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUuidBytes(y yVar) {
            this.uuid_ = yVar.s();
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.n5
        public final Object dynamicMethod(l5 l5Var, Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = null;
            switch (l5Var) {
                case GET_MEMOIZED_IS_INITIALIZED:
                    return Byte.valueOf(this.memoizedIsInitialized);
                case SET_MEMOIZED_IS_INITIALIZED:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                case BUILD_MESSAGE_INFO:
                    return n5.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001\u1508\u0000\u0002\u1007\u0001\u0003\u1001\u0002", new Object[]{"bitField0_", "uuid_", "positive_", "prob_"});
                case NEW_MUTABLE_INSTANCE:
                    return new CaraPredictionPositive();
                case NEW_BUILDER:
                    return new Builder(anonymousClass1);
                case GET_DEFAULT_INSTANCE:
                    return DEFAULT_INSTANCE;
                case GET_PARSER:
                    e9 i5Var = PARSER;
                    if (i5Var == null) {
                        synchronized (CaraPredictionPositive.class) {
                            i5Var = PARSER;
                            if (i5Var == null) {
                                i5Var = new i5(DEFAULT_INSTANCE);
                                PARSER = i5Var;
                            }
                        }
                    }
                    return i5Var;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
        public boolean getPositive() {
            return this.positive_;
        }

        @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
        public float getProb() {
            return this.prob_;
        }

        @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
        public String getUuid() {
            return this.uuid_;
        }

        @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
        public y getUuidBytes() {
            return y.j(this.uuid_);
        }

        @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
        public boolean hasPositive() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
        public boolean hasProb() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.tencent.wechat.aff.cara.CaraProphetProto.CaraPredictionPositiveOrBuilder
        public boolean hasUuid() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(CaraPredictionPositive caraPredictionPositive) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(caraPredictionPositive);
        }

        public static CaraPredictionPositive parseDelimitedFrom(InputStream inputStream, t4 t4Var) {
            return (CaraPredictionPositive) n5.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, t4Var);
        }

        public static CaraPredictionPositive parseFrom(ByteBuffer byteBuffer, t4 t4Var) {
            return (CaraPredictionPositive) n5.parseFrom(DEFAULT_INSTANCE, byteBuffer, t4Var);
        }

        public static CaraPredictionPositive parseFrom(y yVar) {
            return (CaraPredictionPositive) n5.parseFrom(DEFAULT_INSTANCE, yVar);
        }

        public static CaraPredictionPositive parseFrom(y yVar, t4 t4Var) {
            return (CaraPredictionPositive) n5.parseFrom(DEFAULT_INSTANCE, yVar, t4Var);
        }

        public static CaraPredictionPositive parseFrom(byte[] bArr) {
            return (CaraPredictionPositive) n5.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CaraPredictionPositive parseFrom(byte[] bArr, t4 t4Var) {
            return (CaraPredictionPositive) n5.parseFrom(DEFAULT_INSTANCE, bArr, t4Var);
        }

        public static CaraPredictionPositive parseFrom(InputStream inputStream) {
            return (CaraPredictionPositive) n5.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CaraPredictionPositive parseFrom(InputStream inputStream, t4 t4Var) {
            return (CaraPredictionPositive) n5.parseFrom(DEFAULT_INSTANCE, inputStream, t4Var);
        }

        public static CaraPredictionPositive parseFrom(d0 d0Var) {
            return (CaraPredictionPositive) n5.parseFrom(DEFAULT_INSTANCE, d0Var);
        }

        public static CaraPredictionPositive parseFrom(d0 d0Var, t4 t4Var) {
            return (CaraPredictionPositive) n5.parseFrom(DEFAULT_INSTANCE, d0Var, t4Var);
        }
    }

    public interface CaraPredictionPositiveOrBuilder extends p8 {
        @Override // com.google.protobuf.p8, com.google.protobuf.r8
        /* synthetic */ o8 getDefaultInstanceForType();

        boolean getPositive();

        float getProb();

        String getUuid();

        y getUuidBytes();

        boolean hasPositive();

        boolean hasProb();

        boolean hasUuid();

        @Override // com.google.protobuf.p8
        /* synthetic */ boolean isInitialized();
    }

    private CaraProphetProto() {
    }

    public static void registerAllExtensions(t4 t4Var) {
    }
}

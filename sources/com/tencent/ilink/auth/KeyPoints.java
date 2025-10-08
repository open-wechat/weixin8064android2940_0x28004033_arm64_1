package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class KeyPoints extends f {
    private static final KeyPoints DEFAULT_INSTANCE = new KeyPoints();
    private final boolean[] hasSetFields = new boolean[11];
    private float left_eye_x;
    private float left_eye_y;
    private float left_mouth_x;
    private float left_mouth_y;
    private float nose_x;
    private float nose_y;
    private float right_eye_x;
    private float right_eye_y;
    private float right_mouth_x;
    private float right_mouth_y;

    public static KeyPoints create() {
        return new KeyPoints();
    }

    public static KeyPoints getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static KeyPoints newBuilder() {
        return new KeyPoints();
    }

    public KeyPoints build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof KeyPoints)) {
            return false;
        }
        KeyPoints keyPoints = (KeyPoints) fVar;
        return oy0.f.a(Float.valueOf(this.left_eye_x), Float.valueOf(keyPoints.left_eye_x)) && oy0.f.a(Float.valueOf(this.left_eye_y), Float.valueOf(keyPoints.left_eye_y)) && oy0.f.a(Float.valueOf(this.right_eye_x), Float.valueOf(keyPoints.right_eye_x)) && oy0.f.a(Float.valueOf(this.right_eye_y), Float.valueOf(keyPoints.right_eye_y)) && oy0.f.a(Float.valueOf(this.nose_x), Float.valueOf(keyPoints.nose_x)) && oy0.f.a(Float.valueOf(this.nose_y), Float.valueOf(keyPoints.nose_y)) && oy0.f.a(Float.valueOf(this.left_mouth_x), Float.valueOf(keyPoints.left_mouth_x)) && oy0.f.a(Float.valueOf(this.left_mouth_y), Float.valueOf(keyPoints.left_mouth_y)) && oy0.f.a(Float.valueOf(this.right_mouth_x), Float.valueOf(keyPoints.right_mouth_x)) && oy0.f.a(Float.valueOf(this.right_mouth_y), Float.valueOf(keyPoints.right_mouth_y));
    }

    public float getLeftEyeX() {
        return this.left_eye_x;
    }

    public float getLeftEyeY() {
        return this.left_eye_y;
    }

    public float getLeftMouthX() {
        return this.left_mouth_x;
    }

    public float getLeftMouthY() {
        return this.left_mouth_y;
    }

    public float getNoseX() {
        return this.nose_x;
    }

    public float getNoseY() {
        return this.nose_y;
    }

    public float getRightEyeX() {
        return this.right_eye_x;
    }

    public float getRightEyeY() {
        return this.right_eye_y;
    }

    public float getRightMouthX() {
        return this.right_mouth_x;
    }

    public float getRightMouthY() {
        return this.right_mouth_y;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasLeftEyeX() {
        return hasFieldNumber(1);
    }

    public boolean hasLeftEyeY() {
        return hasFieldNumber(2);
    }

    public boolean hasLeftMouthX() {
        return hasFieldNumber(7);
    }

    public boolean hasLeftMouthY() {
        return hasFieldNumber(8);
    }

    public boolean hasNoseX() {
        return hasFieldNumber(5);
    }

    public boolean hasNoseY() {
        return hasFieldNumber(6);
    }

    public boolean hasRightEyeX() {
        return hasFieldNumber(3);
    }

    public boolean hasRightEyeY() {
        return hasFieldNumber(4);
    }

    public boolean hasRightMouthX() {
        return hasFieldNumber(9);
    }

    public boolean hasRightMouthY() {
        return hasFieldNumber(10);
    }

    public KeyPoints mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new KeyPoints();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.d(1, this.left_eye_x);
            }
            if (this.hasSetFields[2]) {
                aVar.d(2, this.left_eye_y);
            }
            if (this.hasSetFields[3]) {
                aVar.d(3, this.right_eye_x);
            }
            if (this.hasSetFields[4]) {
                aVar.d(4, this.right_eye_y);
            }
            if (this.hasSetFields[5]) {
                aVar.d(5, this.nose_x);
            }
            if (this.hasSetFields[6]) {
                aVar.d(6, this.nose_y);
            }
            if (this.hasSetFields[7]) {
                aVar.d(7, this.left_mouth_x);
            }
            if (this.hasSetFields[8]) {
                aVar.d(8, this.left_mouth_y);
            }
            if (this.hasSetFields[9]) {
                aVar.d(9, this.right_mouth_x);
            }
            if (this.hasSetFields[10]) {
                aVar.d(10, this.right_mouth_y);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = this.hasSetFields[1] ? 0 + gl5.a.d(1, this.left_eye_x) : 0;
            if (this.hasSetFields[2]) {
                iD += gl5.a.d(2, this.left_eye_y);
            }
            if (this.hasSetFields[3]) {
                iD += gl5.a.d(3, this.right_eye_x);
            }
            if (this.hasSetFields[4]) {
                iD += gl5.a.d(4, this.right_eye_y);
            }
            if (this.hasSetFields[5]) {
                iD += gl5.a.d(5, this.nose_x);
            }
            if (this.hasSetFields[6]) {
                iD += gl5.a.d(6, this.nose_y);
            }
            if (this.hasSetFields[7]) {
                iD += gl5.a.d(7, this.left_mouth_x);
            }
            if (this.hasSetFields[8]) {
                iD += gl5.a.d(8, this.left_mouth_y);
            }
            if (this.hasSetFields[9]) {
                iD += gl5.a.d(9, this.right_mouth_x);
            }
            return this.hasSetFields[10] ? iD + gl5.a.d(10, this.right_mouth_y) : iD;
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
        switch (iIntValue) {
            case 1:
                this.left_eye_x = aVar3.f(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.left_eye_y = aVar3.f(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.right_eye_x = aVar3.f(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.right_eye_y = aVar3.f(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.nose_x = aVar3.f(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.nose_y = aVar3.f(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.left_mouth_x = aVar3.f(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.left_mouth_y = aVar3.f(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            case 9:
                this.right_mouth_x = aVar3.f(iIntValue);
                this.hasSetFields[9] = true;
                return 0;
            case 10:
                this.right_mouth_y = aVar3.f(iIntValue);
                this.hasSetFields[10] = true;
                return 0;
            default:
                return -1;
        }
    }

    public KeyPoints setLeftEyeX(float f16) {
        this.left_eye_x = f16;
        this.hasSetFields[1] = true;
        return this;
    }

    public KeyPoints setLeftEyeY(float f16) {
        this.left_eye_y = f16;
        this.hasSetFields[2] = true;
        return this;
    }

    public KeyPoints setLeftMouthX(float f16) {
        this.left_mouth_x = f16;
        this.hasSetFields[7] = true;
        return this;
    }

    public KeyPoints setLeftMouthY(float f16) {
        this.left_mouth_y = f16;
        this.hasSetFields[8] = true;
        return this;
    }

    public KeyPoints setNoseX(float f16) {
        this.nose_x = f16;
        this.hasSetFields[5] = true;
        return this;
    }

    public KeyPoints setNoseY(float f16) {
        this.nose_y = f16;
        this.hasSetFields[6] = true;
        return this;
    }

    public KeyPoints setRightEyeX(float f16) {
        this.right_eye_x = f16;
        this.hasSetFields[3] = true;
        return this;
    }

    public KeyPoints setRightEyeY(float f16) {
        this.right_eye_y = f16;
        this.hasSetFields[4] = true;
        return this;
    }

    public KeyPoints setRightMouthX(float f16) {
        this.right_mouth_x = f16;
        this.hasSetFields[9] = true;
        return this;
    }

    public KeyPoints setRightMouthY(float f16) {
        this.right_mouth_y = f16;
        this.hasSetFields[10] = true;
        return this;
    }

    public KeyPoints mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public KeyPoints parseFrom(byte[] bArr) {
        return (KeyPoints) super.parseFrom(bArr);
    }
}

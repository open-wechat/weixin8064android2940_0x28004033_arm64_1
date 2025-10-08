package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class FaceRect extends f {
    private static final FaceRect DEFAULT_INSTANCE = new FaceRect();
    private int face_height;
    private int face_width;
    private int face_x;
    private int face_y;
    private final boolean[] hasSetFields = new boolean[5];

    public static FaceRect create() {
        return new FaceRect();
    }

    public static FaceRect getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FaceRect newBuilder() {
        return new FaceRect();
    }

    public FaceRect build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FaceRect)) {
            return false;
        }
        FaceRect faceRect = (FaceRect) fVar;
        return oy0.f.a(Integer.valueOf(this.face_x), Integer.valueOf(faceRect.face_x)) && oy0.f.a(Integer.valueOf(this.face_y), Integer.valueOf(faceRect.face_y)) && oy0.f.a(Integer.valueOf(this.face_width), Integer.valueOf(faceRect.face_width)) && oy0.f.a(Integer.valueOf(this.face_height), Integer.valueOf(faceRect.face_height));
    }

    public int getFaceHeight() {
        return this.face_height;
    }

    public int getFaceWidth() {
        return this.face_width;
    }

    public int getFaceX() {
        return this.face_x;
    }

    public int getFaceY() {
        return this.face_y;
    }

    public boolean hasFaceHeight() {
        return hasFieldNumber(4);
    }

    public boolean hasFaceWidth() {
        return hasFieldNumber(3);
    }

    public boolean hasFaceX() {
        return hasFieldNumber(1);
    }

    public boolean hasFaceY() {
        return hasFieldNumber(2);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public FaceRect mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FaceRect();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.face_x);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.face_y);
            }
            if (this.hasSetFields[3]) {
                aVar.e(3, this.face_width);
            }
            if (this.hasSetFields[4]) {
                aVar.e(4, this.face_height);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.face_x) : 0;
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.face_y);
            }
            if (this.hasSetFields[3]) {
                iE += gl5.a.e(3, this.face_width);
            }
            return this.hasSetFields[4] ? iE + gl5.a.e(4, this.face_height) : iE;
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
            this.face_x = aVar3.g(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.face_y = aVar3.g(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.face_width = aVar3.g(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.face_height = aVar3.g(iIntValue);
        this.hasSetFields[4] = true;
        return 0;
    }

    public FaceRect setFaceHeight(int i16) {
        this.face_height = i16;
        this.hasSetFields[4] = true;
        return this;
    }

    public FaceRect setFaceWidth(int i16) {
        this.face_width = i16;
        this.hasSetFields[3] = true;
        return this;
    }

    public FaceRect setFaceX(int i16) {
        this.face_x = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public FaceRect setFaceY(int i16) {
        this.face_y = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public FaceRect mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FaceRect parseFrom(byte[] bArr) {
        return (FaceRect) super.parseFrom(bArr);
    }
}

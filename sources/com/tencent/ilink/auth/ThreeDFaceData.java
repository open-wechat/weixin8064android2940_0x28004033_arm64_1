package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class ThreeDFaceData extends f {
    private static final ThreeDFaceData DEFAULT_INSTANCE = new ThreeDFaceData();
    private g color_image;
    private g depth_image;
    private FaceRect face_rect;
    private final boolean[] hasSetFields = new boolean[6];
    private g infrared_image;
    private KeyPoints key_points;

    public static ThreeDFaceData create() {
        return new ThreeDFaceData();
    }

    public static ThreeDFaceData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static ThreeDFaceData newBuilder() {
        return new ThreeDFaceData();
    }

    public ThreeDFaceData build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ThreeDFaceData)) {
            return false;
        }
        ThreeDFaceData threeDFaceData = (ThreeDFaceData) fVar;
        return oy0.f.a(this.color_image, threeDFaceData.color_image) && oy0.f.a(this.depth_image, threeDFaceData.depth_image) && oy0.f.a(this.infrared_image, threeDFaceData.infrared_image) && oy0.f.a(this.key_points, threeDFaceData.key_points) && oy0.f.a(this.face_rect, threeDFaceData.face_rect);
    }

    public g getColorImage() {
        return this.hasSetFields[1] ? this.color_image : g.f181695b;
    }

    public g getDepthImage() {
        return this.hasSetFields[2] ? this.depth_image : g.f181695b;
    }

    public FaceRect getFaceRect() {
        return this.hasSetFields[5] ? this.face_rect : FaceRect.create();
    }

    public g getInfraredImage() {
        return this.hasSetFields[3] ? this.infrared_image : g.f181695b;
    }

    public KeyPoints getKeyPoints() {
        return this.hasSetFields[4] ? this.key_points : KeyPoints.create();
    }

    public boolean hasColorImage() {
        return hasFieldNumber(1);
    }

    public boolean hasDepthImage() {
        return hasFieldNumber(2);
    }

    public boolean hasFaceRect() {
        return hasFieldNumber(5);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasInfraredImage() {
        return hasFieldNumber(3);
    }

    public boolean hasKeyPoints() {
        return hasFieldNumber(4);
    }

    public ThreeDFaceData mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new ThreeDFaceData();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            g gVar = this.color_image;
            if (gVar != null && this.hasSetFields[1]) {
                aVar.b(1, gVar);
            }
            g gVar2 = this.depth_image;
            if (gVar2 != null && this.hasSetFields[2]) {
                aVar.b(2, gVar2);
            }
            g gVar3 = this.infrared_image;
            if (gVar3 != null && this.hasSetFields[3]) {
                aVar.b(3, gVar3);
            }
            KeyPoints keyPoints = this.key_points;
            if (keyPoints != null && this.hasSetFields[4]) {
                aVar.i(4, keyPoints.computeSize());
                this.key_points.writeFields(aVar);
            }
            FaceRect faceRect = this.face_rect;
            if (faceRect != null && this.hasSetFields[5]) {
                aVar.i(5, faceRect.computeSize());
                this.face_rect.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar4 = this.color_image;
            if (gVar4 != null && this.hasSetFields[1]) {
                i17 = 0 + gl5.a.b(1, gVar4);
            }
            g gVar5 = this.depth_image;
            if (gVar5 != null && this.hasSetFields[2]) {
                i17 += gl5.a.b(2, gVar5);
            }
            g gVar6 = this.infrared_image;
            if (gVar6 != null && this.hasSetFields[3]) {
                i17 += gl5.a.b(3, gVar6);
            }
            KeyPoints keyPoints2 = this.key_points;
            if (keyPoints2 != null && this.hasSetFields[4]) {
                i17 += gl5.a.i(4, keyPoints2.computeSize());
            }
            FaceRect faceRect2 = this.face_rect;
            return (faceRect2 == null || !this.hasSetFields[5]) ? i17 : i17 + gl5.a.i(5, faceRect2.computeSize());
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
            this.color_image = aVar3.d(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.depth_image = aVar3.d(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.infrared_image = aVar3.d(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                KeyPoints keyPoints3 = new KeyPoints();
                if (bArr != null && bArr.length > 0) {
                    keyPoints3.parseFrom(bArr);
                }
                this.key_points = keyPoints3;
            }
            this.hasSetFields[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            FaceRect faceRect3 = new FaceRect();
            if (bArr2 != null && bArr2.length > 0) {
                faceRect3.parseFrom(bArr2);
            }
            this.face_rect = faceRect3;
        }
        this.hasSetFields[5] = true;
        return 0;
    }

    public ThreeDFaceData setColorImage(g gVar) {
        this.color_image = gVar;
        this.hasSetFields[1] = true;
        return this;
    }

    public ThreeDFaceData setDepthImage(g gVar) {
        this.depth_image = gVar;
        this.hasSetFields[2] = true;
        return this;
    }

    public ThreeDFaceData setFaceRect(FaceRect faceRect) {
        this.face_rect = faceRect;
        this.hasSetFields[5] = true;
        return this;
    }

    public ThreeDFaceData setInfraredImage(g gVar) {
        this.infrared_image = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public ThreeDFaceData setKeyPoints(KeyPoints keyPoints) {
        this.key_points = keyPoints;
        this.hasSetFields[4] = true;
        return this;
    }

    public ThreeDFaceData mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public ThreeDFaceData parseFrom(byte[] bArr) {
        return (ThreeDFaceData) super.parseFrom(bArr);
    }
}

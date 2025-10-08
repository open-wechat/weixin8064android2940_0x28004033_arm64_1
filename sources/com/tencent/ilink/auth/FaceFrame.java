package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class FaceFrame extends f {
    private static final FaceFrame DEFAULT_INSTANCE = new FaceFrame();
    private g image;
    private LinkedList<Float> x_coordinates = new LinkedList<>();
    private LinkedList<Float> y_coordinates = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[4];

    public static FaceFrame create() {
        return new FaceFrame();
    }

    public static FaceFrame getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FaceFrame newBuilder() {
        return new FaceFrame();
    }

    public FaceFrame addAllElementXCoordinates(Collection<Float> collection) {
        this.x_coordinates.addAll(collection);
        this.hasSetFields[1] = true;
        return this;
    }

    public FaceFrame addAllElementYCoordinates(Collection<Float> collection) {
        this.y_coordinates.addAll(collection);
        this.hasSetFields[2] = true;
        return this;
    }

    public FaceFrame addElementXCoordinates(float f16) {
        this.x_coordinates.add(Float.valueOf(f16));
        this.hasSetFields[1] = true;
        return this;
    }

    public FaceFrame addElementYCoordinates(float f16) {
        this.y_coordinates.add(Float.valueOf(f16));
        this.hasSetFields[2] = true;
        return this;
    }

    public FaceFrame build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FaceFrame)) {
            return false;
        }
        FaceFrame faceFrame = (FaceFrame) fVar;
        return oy0.f.a(this.x_coordinates, faceFrame.x_coordinates) && oy0.f.a(this.y_coordinates, faceFrame.y_coordinates) && oy0.f.a(this.image, faceFrame.image);
    }

    public g getImage() {
        return this.hasSetFields[3] ? this.image : g.f181695b;
    }

    public LinkedList<Float> getXCoordinates() {
        return this.x_coordinates;
    }

    public LinkedList<Float> getYCoordinates() {
        return this.y_coordinates;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasImage() {
        return hasFieldNumber(3);
    }

    public boolean hasXCoordinates() {
        return hasFieldNumber(1);
    }

    public boolean hasYCoordinates() {
        return hasFieldNumber(2);
    }

    public FaceFrame mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FaceFrame();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.g(1, 5, this.x_coordinates);
            aVar.g(2, 5, this.y_coordinates);
            g gVar = this.image;
            if (gVar != null && this.hasSetFields[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 5, this.x_coordinates) + 0 + gl5.a.g(2, 5, this.y_coordinates);
            g gVar2 = this.image;
            return (gVar2 == null || !this.hasSetFields[3]) ? iG : iG + gl5.a.b(3, gVar2);
        }
        if (i16 == 2) {
            this.x_coordinates.clear();
            this.y_coordinates.clear();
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
            this.x_coordinates.add(Float.valueOf(aVar3.f(iIntValue)));
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.y_coordinates.add(Float.valueOf(aVar3.f(iIntValue)));
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.image = aVar3.d(iIntValue);
        this.hasSetFields[3] = true;
        return 0;
    }

    public FaceFrame setImage(g gVar) {
        this.image = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public FaceFrame setXCoordinates(LinkedList<Float> linkedList) {
        this.x_coordinates = linkedList;
        this.hasSetFields[1] = true;
        return this;
    }

    public FaceFrame setYCoordinates(LinkedList<Float> linkedList) {
        this.y_coordinates = linkedList;
        this.hasSetFields[2] = true;
        return this;
    }

    public FaceFrame mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FaceFrame parseFrom(byte[] bArr) {
        return (FaceFrame) super.parseFrom(bArr);
    }
}

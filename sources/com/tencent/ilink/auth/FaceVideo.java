package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class FaceVideo extends f {
    private static final FaceVideo DEFAULT_INSTANCE = new FaceVideo();
    private LiveActionType action;
    private LinkedList<FaceFrame> frames = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[3];

    public static FaceVideo create() {
        return new FaceVideo();
    }

    public static FaceVideo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FaceVideo newBuilder() {
        return new FaceVideo();
    }

    public FaceVideo addAllElementFrames(Collection<FaceFrame> collection) {
        this.frames.addAll(collection);
        this.hasSetFields[1] = true;
        return this;
    }

    public FaceVideo addElementFrames(FaceFrame faceFrame) {
        this.frames.add(faceFrame);
        this.hasSetFields[1] = true;
        return this;
    }

    public FaceVideo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FaceVideo)) {
            return false;
        }
        FaceVideo faceVideo = (FaceVideo) fVar;
        return oy0.f.a(this.frames, faceVideo.frames) && oy0.f.a(this.action, faceVideo.action);
    }

    public LiveActionType getAction() {
        return this.hasSetFields[2] ? this.action : LiveActionType.ENUM_EYE_BLINK;
    }

    public LinkedList<FaceFrame> getFrames() {
        return this.frames;
    }

    public boolean hasAction() {
        return hasFieldNumber(2);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasFrames() {
        return hasFieldNumber(1);
    }

    public FaceVideo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FaceVideo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.g(1, 8, this.frames);
            if (this.hasSetFields[2]) {
                aVar.e(2, this.action.value);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.frames) + 0;
            return this.hasSetFields[2] ? iG + gl5.a.e(2, this.action.value) : iG;
        }
        if (i16 == 2) {
            this.frames.clear();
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
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            this.action = LiveActionType.forNumber(aVar3.g(iIntValue));
            this.hasSetFields[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            FaceFrame faceFrame = new FaceFrame();
            if (bArr != null && bArr.length > 0) {
                faceFrame.parseFrom(bArr);
            }
            this.frames.add(faceFrame);
        }
        this.hasSetFields[1] = true;
        return 0;
    }

    public FaceVideo setAction(LiveActionType liveActionType) {
        this.action = liveActionType;
        this.hasSetFields[2] = true;
        return this;
    }

    public FaceVideo setFrames(LinkedList<FaceFrame> linkedList) {
        this.frames = linkedList;
        this.hasSetFields[1] = true;
        return this;
    }

    public FaceVideo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FaceVideo parseFrom(byte[] bArr) {
        return (FaceVideo) super.parseFrom(bArr);
    }
}

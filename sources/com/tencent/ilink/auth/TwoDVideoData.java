package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class TwoDVideoData extends f {
    private static final TwoDVideoData DEFAULT_INSTANCE = new TwoDVideoData();
    private EncryptInfo encrypt;

    /* renamed from: vs, reason: collision with root package name */
    private LinkedList<FaceVideo> f27479vs = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[3];

    public static TwoDVideoData create() {
        return new TwoDVideoData();
    }

    public static TwoDVideoData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static TwoDVideoData newBuilder() {
        return new TwoDVideoData();
    }

    public TwoDVideoData addAllElementVs(Collection<FaceVideo> collection) {
        this.f27479vs.addAll(collection);
        this.hasSetFields[1] = true;
        return this;
    }

    public TwoDVideoData addElementVs(FaceVideo faceVideo) {
        this.f27479vs.add(faceVideo);
        this.hasSetFields[1] = true;
        return this;
    }

    public TwoDVideoData build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof TwoDVideoData)) {
            return false;
        }
        TwoDVideoData twoDVideoData = (TwoDVideoData) fVar;
        return oy0.f.a(this.f27479vs, twoDVideoData.f27479vs) && oy0.f.a(this.encrypt, twoDVideoData.encrypt);
    }

    public EncryptInfo getEncrypt() {
        return this.hasSetFields[2] ? this.encrypt : EncryptInfo.create();
    }

    public LinkedList<FaceVideo> getVs() {
        return this.f27479vs;
    }

    public boolean hasEncrypt() {
        return hasFieldNumber(2);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasVs() {
        return hasFieldNumber(1);
    }

    public TwoDVideoData mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new TwoDVideoData();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.g(1, 8, this.f27479vs);
            EncryptInfo encryptInfo = this.encrypt;
            if (encryptInfo != null && this.hasSetFields[2]) {
                aVar.i(2, encryptInfo.computeSize());
                this.encrypt.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f27479vs) + 0;
            EncryptInfo encryptInfo2 = this.encrypt;
            return (encryptInfo2 == null || !this.hasSetFields[2]) ? iG : iG + gl5.a.i(2, encryptInfo2.computeSize());
        }
        if (i16 == 2) {
            this.f27479vs.clear();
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                FaceVideo faceVideo = new FaceVideo();
                if (bArr != null && bArr.length > 0) {
                    faceVideo.parseFrom(bArr);
                }
                this.f27479vs.add(faceVideo);
            }
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            EncryptInfo encryptInfo3 = new EncryptInfo();
            if (bArr2 != null && bArr2.length > 0) {
                encryptInfo3.parseFrom(bArr2);
            }
            this.encrypt = encryptInfo3;
        }
        this.hasSetFields[2] = true;
        return 0;
    }

    public TwoDVideoData setEncrypt(EncryptInfo encryptInfo) {
        this.encrypt = encryptInfo;
        this.hasSetFields[2] = true;
        return this;
    }

    public TwoDVideoData setVs(LinkedList<FaceVideo> linkedList) {
        this.f27479vs = linkedList;
        this.hasSetFields[1] = true;
        return this;
    }

    public TwoDVideoData mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public TwoDVideoData parseFrom(byte[] bArr) {
        return (TwoDVideoData) super.parseFrom(bArr);
    }
}

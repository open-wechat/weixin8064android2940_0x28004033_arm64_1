package gf5;

/* loaded from: classes14.dex */
public enum cd0 implements com.tencent.mm.protobuf.h {
    CLUSTER_DES_NONE(0),
    CLUSTER_DES_ONLY_ME_TYPE(1),
    CLUSTER_DES_WITH_ME_TYPE(2),
    CLUSTER_DES_OTHER_TYPE(3),
    CLUSTER_DES_FRIEND_SAME_TYPE(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f238961d;

    cd0(int i16) {
        this.f238961d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f238961d;
    }
}

package gf5;

/* loaded from: classes4.dex */
public enum p70 implements com.tencent.mm.protobuf.h {
    ONLY_CREATETIME_DESC(0),
    CLUSTER_CONTENT_DESC(1),
    CLUSTER_CREATETIME_DESC(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f243304d;

    p70(int i16) {
        this.f243304d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f243304d;
    }
}

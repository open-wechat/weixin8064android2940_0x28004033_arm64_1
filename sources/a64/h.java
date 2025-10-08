package a64;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class h implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f1457d;

    /* renamed from: e, reason: collision with root package name */
    public final String f1458e;

    /* renamed from: f, reason: collision with root package name */
    public final String f1459f;

    public h(String name, String desc, String topicId, String statusId, String headImgUrl) {
        o.g(name, "name");
        o.g(desc, "desc");
        o.g(topicId, "topicId");
        o.g(statusId, "statusId");
        o.g(headImgUrl, "headImgUrl");
        this.f1457d = name;
        this.f1458e = topicId;
        this.f1459f = statusId;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}

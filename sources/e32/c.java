package e32;

import wq4.sm;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final sm f218146a;

    public c(sm bulletCommentInfo) {
        kotlin.jvm.internal.o.g(bulletCommentInfo, "bulletCommentInfo");
        this.f218146a = bulletCommentInfo;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("[id=");
        sm smVar = this.f218146a;
        sb6.append(ah0.v.t(smVar.getLong(0)));
        sb6.append(", content=");
        sb6.append(smVar.getString(2));
        sb6.append(", videoTimestamp=");
        sb6.append(smVar.getLong(3));
        sb6.append(", identity=");
        sb6.append(smVar.getInteger(6));
        sb6.append(']');
        return sb6.toString();
    }
}

package hc2;

import c75.c;
import kotlin.jvm.internal.o;
import wq4.rz3;

/* loaded from: classes3.dex */
public final class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final String f260515d;

    /* renamed from: e, reason: collision with root package name */
    public final String f260516e;

    /* renamed from: f, reason: collision with root package name */
    public final rz3 f260517f;

    public a(String coverUrl, String playUrl, rz3 rz3Var) {
        o.g(coverUrl, "coverUrl");
        o.g(playUrl, "playUrl");
        this.f260515d = coverUrl;
        this.f260516e = playUrl;
        this.f260517f = rz3Var;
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

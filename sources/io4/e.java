package io4;

import ho4.i0;
import ho4.j0;
import kotlin.jvm.internal.o;
import v4.f;

/* loaded from: classes12.dex */
public final class e implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f271782a;

    /* renamed from: b, reason: collision with root package name */
    public final i0 f271783b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f271784c;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f271785d;

    /* renamed from: e, reason: collision with root package name */
    public final f f271786e;

    /* renamed from: f, reason: collision with root package name */
    public final ho4.f f271787f;

    public e(long j16, i0 requestScene, boolean z16, i0 i0Var, f focusRequestCompat, ho4.f fVar) {
        o.g(requestScene, "requestScene");
        o.g(focusRequestCompat, "focusRequestCompat");
        this.f271782a = j16;
        this.f271783b = requestScene;
        this.f271784c = z16;
        this.f271785d = i0Var;
        this.f271786e = focusRequestCompat;
        this.f271787f = fVar;
    }

    public String toString() {
        return "IAudioFocusService.Session(id:" + this.f271782a + ",requestScene:" + this.f271783b + ",gain:" + this.f271784c + ')';
    }
}

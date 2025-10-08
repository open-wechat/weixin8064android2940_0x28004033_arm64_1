package sy;

import com.tencent.mm.sdk.platformtools.m2;
import j11.v0;

/* loaded from: classes8.dex */
public final class b implements v0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jy.c f359527a;

    public b(jy.c cVar) {
        this.f359527a = cVar;
    }

    @Override // j11.v0
    public void a(int i16, String str) {
        m2.j("ECS_O.Router.Wxa", "silent launch failed(" + i16 + "): " + str, null);
        this.f359527a.b(str);
    }

    @Override // j11.v0
    public void onSuccess() {
        this.f359527a.c();
    }
}

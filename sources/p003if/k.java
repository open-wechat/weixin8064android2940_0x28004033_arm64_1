package p003if;

import com.tencent.mm.sdk.platformtools.m2;
import ze.e;

/* loaded from: classes8.dex */
public class k implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f269701a;

    public k(f fVar) {
        this.f269701a = fVar;
    }

    @Override // ze.e
    public void a(int i16) {
        f fVar = this.f269701a;
        m2.j(fVar.B(), "onBackground, type: " + i16, null);
        fVar.getClass();
        fVar.Q(new n(fVar, i16));
    }

    @Override // ze.e
    public void b() {
        f fVar = this.f269701a;
        m2.j(fVar.B(), "onForeground", null);
        fVar.getClass();
        fVar.Q(new l(fVar));
    }

    @Override // ze.e
    public void onDestroy() {
        f fVar = this.f269701a;
        fVar.getClass();
        fVar.Q(new q(fVar));
    }
}

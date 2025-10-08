package p003if;

import com.tencent.mm.plugin.appbrand.jsapi.media.p1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class p implements p1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f269713a;

    public p(f fVar) {
        this.f269713a = fVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onPause() {
        f fVar = this.f269713a;
        m2.j(fVar.B(), "onPause", null);
        fVar.Q(new f$$c(fVar, true));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onResume() {
        f fVar = this.f269713a;
        m2.j(fVar.B(), "onResume", null);
        fVar.Q(new t(fVar));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onStop() {
        f fVar = this.f269713a;
        m2.j(fVar.B(), "onStop", null);
        fVar.Q(new f$$b(fVar));
    }
}

package df;

import com.tencent.mm.plugin.appbrand.jsapi.media.p1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class i implements p1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f210882a;

    public i(b bVar) {
        this.f210882a = bVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onPause() {
        b bVar = this.f210882a;
        m2.j(bVar.w(), "onPause", null);
        b.r(bVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onResume() {
        b bVar = this.f210882a;
        m2.j(bVar.w(), "onResume", null);
        bVar.P();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onStop() {
        b bVar = this.f210882a;
        m2.j(bVar.w(), "onStop", null);
        b.r(bVar);
    }
}

package h81;

import com.tencent.mm.plugin.appbrand.jsapi.media.p1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class j implements p1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f259808a;

    public j(i iVar) {
        this.f259808a = iVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onPause() {
        m2.j("MicroMsg.AppBrand.BackgroundPlayAudioFocusHelper", "audio focus lossTransient", null);
        this.f259808a.f259805a.v(null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onResume() {
        m2.j("MicroMsg.AppBrand.BackgroundPlayAudioFocusHelper", "audio focus gain", null);
        f fVar = this.f259808a.f259805a;
        if (fVar.f259792r) {
            fVar.x(null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.p1
    public void onStop() {
        m2.j("MicroMsg.AppBrand.BackgroundPlayAudioFocusHelper", "audio focus loss, passive pause", null);
        i iVar = this.f259808a;
        iVar.f259805a.y();
        iVar.a();
    }
}

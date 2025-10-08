package m81;

import android.graphics.Point;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class o implements l61.j {

    /* renamed from: a */
    public final df.b f303329a;

    /* renamed from: b */
    public final n f303330b = new n(this, null);

    public o(df.b bVar) {
        this.f303329a = bVar;
    }

    public boolean a() {
        return this.f303329a.T.get();
    }

    public boolean b(int i16, int i17) {
        df.b bVar = this.f303329a;
        bVar.w();
        if (i16 == 0 || i17 == 0 || bVar.f210833i == null) {
            m2.s(bVar.w(), "setSurfaceSize, Adapter is null", null);
            return false;
        }
        if (bVar.T.get()) {
            m2.j(bVar.w(), "setSurfaceSize, JustPlayAudio", null);
        } else {
            bVar.f210833i.setSurfaceSize(i16, i17);
        }
        return true;
    }

    @Override // l61.j
    public void e(p5 p5Var, l61.i iVar) {
        t f139120e = p5Var.getF139120e();
        df.b bVar = this.f303329a;
        if (f139120e == null) {
            m2.s("MicroMsg.AppBrand.XWebLivePlayerOriginVideoContainer", "getVideoPositionAsync, null == jsRuntime", null);
            iVar.a(bVar.f210840s, bVar.f210841t);
            return;
        }
        String str = "document.querySelector('embed[embed-id=\"" + bVar.f298014d + "\"]').getBoundingClientRect().toJSON()";
        m2.j("MicroMsg.AppBrand.XWebLivePlayerOriginVideoContainer", "getVideoPositionAsync, jsScript: " + str, null);
        f139120e.evaluateJavascript(str, new l(this, iVar));
    }

    @Override // l61.j
    public int h() {
        return this.f303329a.f210838q;
    }

    @Override // l61.j
    public boolean isPlaying() {
        df.a aVar = this.f303329a.f210833i;
        if (aVar == null) {
            return false;
        }
        return aVar.isPlaying();
    }

    @Override // l61.j
    public int k() {
        return this.f303329a.f210839r;
    }

    @Override // l61.j
    public Point m() {
        df.b bVar = this.f303329a;
        return new Point(bVar.f210840s, bVar.f210841t);
    }

    @Override // l61.j
    public l61.o n() {
        return this.f303330b;
    }
}

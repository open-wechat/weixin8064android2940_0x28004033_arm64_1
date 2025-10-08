package v64;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class p implements d74.v {

    /* renamed from: a */
    public final /* synthetic */ x f379497a;

    public p(x xVar) {
        this.f379497a = xVar;
    }

    @Override // d74.v
    public void a(r64.a aVar, long j16) {
        x xVar = this.f379497a;
        long j17 = xVar.f379514r;
        long j18 = xVar.f379510n;
        boolean z16 = false;
        if (1 <= j18 && j18 <= j17) {
            z16 = true;
        }
        if ((!z16 || j16 < j18) && j16 < j17) {
            di5.p pVar = xVar.f379450g;
            if (pVar != null) {
                pVar.invoke(Long.valueOf(j16), this.f379497a);
            }
            if (this.f379497a.f379516t) {
                return;
            }
            x.r(this.f379497a);
            m2.j(this.f379497a.f379507k, "onProgress try invoke play start, video size:[" + this.f379497a.f379511o + ", " + this.f379497a.f379512p + "], rotate:" + this.f379497a.f379513q, null);
            x.q(this.f379497a);
            return;
        }
        m2.j(xVar.f379507k, "reach playRange end timeMs:" + j16 + ", playRange:[" + this.f379497a.f379509m + ',' + this.f379497a.f379510n + "], isLoop:" + this.f379497a.f379518v, null);
        x xVar2 = this.f379497a;
        if (xVar2.f379518v) {
            long j19 = xVar2.f379509m;
            if (j19 >= 0) {
                y64.b.g(xVar2.f379508l, (int) j19, true, null, 4, null);
                return;
            }
        }
        xVar2.f379508l.stop();
        x.p(this.f379497a);
    }
}

package dc4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class l0 extends ki3.a implements p65.a {

    /* renamed from: f */
    public final VideoCompositionPlayView f210032f;

    /* renamed from: g */
    public final LinkedList f210033g;

    /* renamed from: h */
    public final k0 f210034h;

    /* renamed from: i */
    public tb4.c0 f210035i;

    /* renamed from: m */
    public l65.w f210036m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(VideoCompositionPlayView playView, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(playView, "playView");
        kotlin.jvm.internal.o.g(status, "status");
        this.f210032f = playView;
        this.f210033g = new LinkedList();
        this.f210034h = new k0(this, status);
        playView.setPlayerCallback(this);
    }

    public static void C(l0 l0Var, l65.w wVar, boolean z16, boolean z17, long j16, int i16, Object obj) {
        boolean z18 = (i16 & 2) != 0 ? true : z16;
        boolean z19 = (i16 & 4) != 0 ? true : z17;
        if ((i16 & 8) != 0) {
            j16 = -1;
        }
        long j17 = j16;
        if (wVar == null) {
            l0Var.getClass();
        } else {
            l0Var.f210036m = wVar;
            l0Var.f210032f.n(wVar, z18, z19, j17);
        }
    }

    public final void A(long j16) {
        m2.j("MicroMsg.TimelineEditorPreviewPlugin", "seek to " + j16, null);
        this.f210032f.j(j16);
    }

    public final void B(long j16, long j17) {
        this.f210032f.k(j16, j17);
    }

    @Override // p65.a
    public void a(long j16) {
        for (tb4.z zVar : this.f210033g) {
            if (zVar instanceof tb4.a0) {
                ((tb4.a0) zVar).c(j16);
            }
        }
    }

    @Override // p65.a
    public void f() {
    }

    @Override // p65.a
    public void g() {
        for (tb4.z zVar : this.f210033g) {
            if (zVar instanceof tb4.a0) {
                ((tb4.a0) zVar).onFinish();
            }
        }
    }

    @Override // p65.a
    public void j() {
    }

    @Override // p65.a
    public void r() {
        for (tb4.z zVar : this.f210033g) {
            if (zVar instanceof tb4.a0) {
                ((tb4.a0) zVar).h(this.f210034h);
            }
        }
        long position = this.f210032f.getPosition();
        l65.w wVar = this.f210036m;
        long j16 = position - ((wVar != null ? wVar.j() : 0L) / 1000);
        tb4.c0 c0Var = this.f210035i;
        if (c0Var != null) {
            tb4.c0.b(c0Var, j16, null, 2, null);
        }
    }

    @Override // ki3.r2
    public void release() {
        this.f210033g.clear();
    }

    @Override // p65.a
    public void x() {
        ui3.z.p(this.f289929d, ui3.y.H2, null, 2, null);
    }

    public final void z(tb4.z callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        LinkedList linkedList = this.f210033g;
        if (linkedList.contains(callback)) {
            return;
        }
        linkedList.add(callback);
    }
}

package st2;

import com.tencent.mm.plugin.gallery.view.AlbumScrollBarContainer;
import com.tencent.mm.plugin.gallery.view.TouchableGalleryScrollBar;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.s2;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final t f358950d;

    /* renamed from: e, reason: collision with root package name */
    public final long f358951e;

    /* renamed from: f, reason: collision with root package name */
    public final long f358952f;

    /* renamed from: g, reason: collision with root package name */
    public di5.a f358953g;

    /* renamed from: h, reason: collision with root package name */
    public di5.a f358954h;

    /* renamed from: i, reason: collision with root package name */
    public final WeakReference f358955i;

    /* renamed from: m, reason: collision with root package name */
    public final String f358956m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f358957n;

    public z(AlbumScrollBarContainer albumScrollBarContainer, t tVar, long j16, long j17, di5.a aVar, di5.a aVar2, int i16, kotlin.jvm.internal.i iVar) {
        tVar = (i16 & 2) != 0 ? null : tVar;
        j16 = (i16 & 4) != 0 ? 100L : j16;
        j17 = (i16 & 8) != 0 ? 100L : j17;
        aVar = (i16 & 16) != 0 ? null : aVar;
        aVar2 = (i16 & 32) != 0 ? null : aVar2;
        this.f358950d = tVar;
        this.f358951e = j16;
        this.f358952f = j17;
        this.f358953g = aVar;
        this.f358954h = aVar2;
        this.f358955i = new WeakReference(albumScrollBarContainer);
        this.f358956m = "MicroMsg.AlbumScrollBarUIC.ScrollbarAnimChangeVisibilityTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar;
        AlbumScrollBarContainer albumScrollBarContainer = (AlbumScrollBarContainer) this.f358955i.get();
        String str = this.f358956m;
        if (albumScrollBarContainer == null) {
            m2.e(str, "scrollBarView null", null);
            return;
        }
        tt2.d uICore = albumScrollBarContainer.getUICore();
        if (albumScrollBarContainer.getVisibility() == 0) {
            s2 f130265e = uICore.getF130265e();
            s2 s2Var = s2.NORMAL;
            if (f130265e == s2Var) {
                m2.j(str, "normal fade start", null);
                this.f358957n = true;
                di5.a aVar = this.f358953g;
                if (aVar != null) {
                    aVar.invoke();
                }
                kw4.a.c(albumScrollBarContainer, 0, this.f358952f, new v(this), 1, null);
                return;
            }
            t tVar = this.f358950d;
            if (tVar != null) {
                float translationY = albumScrollBarContainer.getTranslationY();
                wVar = new w(albumScrollBarContainer, translationY, tVar.a(((TouchableGalleryScrollBar) uICore).c(tVar.b(), s2Var)) - translationY);
            } else {
                wVar = null;
            }
            this.f358957n = true;
            di5.a aVar2 = this.f358953g;
            if (aVar2 != null) {
                aVar2.invoke();
            }
            y yVar = new y(this, albumScrollBarContainer);
            m2.j(str, "focus to normal anim start", null);
            ((TouchableGalleryScrollBar) uICore).b(s2Var, this.f358951e, wVar, yVar);
        }
    }
}

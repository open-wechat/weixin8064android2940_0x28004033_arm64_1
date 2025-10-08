package az0;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class p extends x {

    /* renamed from: f, reason: collision with root package name */
    public FrameLayout f10413f;

    /* renamed from: g, reason: collision with root package name */
    public ThumbPlayerViewContainer f10414g;

    /* renamed from: h, reason: collision with root package name */
    public q2 f10415h;

    /* renamed from: i, reason: collision with root package name */
    public q2 f10416i;

    /* renamed from: j, reason: collision with root package name */
    public zy0.d f10417j;

    /* renamed from: k, reason: collision with root package name */
    public bz0.c f10418k;

    /* renamed from: l, reason: collision with root package name */
    public bz0.d f10419l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10420m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f10421n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f10422o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(zy0.a pcContext) {
        super(pcContext);
        kotlin.jvm.internal.o.g(pcContext, "pcContext");
    }

    @Override // az0.x
    public String c() {
        return "MicroMsg.LivePhotoTPPlayerViewPc";
    }

    @Override // az0.x
    public void d(bz0.a config) {
        kotlin.jvm.internal.o.g(config, "config");
        super.d(config);
        bz0.c cVar = config.f18680b;
        this.f10418k = cVar;
        this.f10419l = config.f18679a;
        this.f10420m = cVar.f18682b;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("sourceConfig");
            throw null;
        }
        this.f10417j = cVar.f18685e;
        f("init isParsed " + this.f10420m);
    }

    @Override // az0.x
    public void h() {
        f("pausePlay isBitmapLoadFinish: " + this.f10422o + " isParseFinish: " + this.f10420m + " isPlaying: " + k());
        this.f10421n = true;
        if (k()) {
            ((g) a(g.class)).k();
            ThumbPlayerViewContainer thumbPlayerViewContainer = this.f10414g;
            if (thumbPlayerViewContainer != null) {
                thumbPlayerViewContainer.stop();
            } else {
                kotlin.jvm.internal.o.o("tpPlayerView");
                throw null;
            }
        }
    }

    @Override // az0.x
    public void i() {
        boolean zK = k();
        if (zK) {
            g("go to play but isPlaying to return");
            return;
        }
        f("startPlay parseFinish: " + this.f10420m + " isPause: " + this.f10421n + " isBitmapLoadFinish: " + this.f10422o + " isPlaying: " + zK);
        boolean z16 = false;
        this.f10421n = false;
        boolean z17 = this.f10420m;
        x0 x0Var = this.f10449c;
        if (!z17) {
            q2 q2Var = this.f10415h;
            if (q2Var != null && q2Var.a()) {
                z16 = true;
            }
            if (z16) {
                g("waitParseJob is active return");
                return;
            } else {
                this.f10415h = kotlinx.coroutines.l.d(x0Var, null, null, new m(this, null), 3, null);
                return;
            }
        }
        boolean z18 = ((c) a(c.class)).f10390h;
        f("parsed finish case >> parseIsSuccess: " + z18);
        if (z18) {
            if (!this.f10422o) {
                this.f10416i = kotlinx.coroutines.l.d(x0Var, null, null, new o(this, null), 3, null);
                return;
            }
            ThumbPlayerViewContainer thumbPlayerViewContainer = this.f10414g;
            if (thumbPlayerViewContainer == null) {
                kotlin.jvm.internal.o.o("tpPlayerView");
                throw null;
            }
            bz0.c cVar = this.f10418k;
            if (cVar != null) {
                thumbPlayerViewContainer.setVideoPath(cVar.f18683c);
            } else {
                kotlin.jvm.internal.o.o("sourceConfig");
                throw null;
            }
        }
    }

    @Override // az0.x
    public void j() {
        q2 q2Var = this.f10415h;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        q2 q2Var2 = this.f10416i;
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
        ThumbPlayerViewContainer thumbPlayerViewContainer = this.f10414g;
        if (thumbPlayerViewContainer == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        thumbPlayerViewContainer.stop();
        ThumbPlayerViewContainer thumbPlayerViewContainer2 = this.f10414g;
        if (thumbPlayerViewContainer2 == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        thumbPlayerViewContainer2.onDetach();
        super.j();
    }

    public final boolean k() {
        ThumbPlayerViewContainer thumbPlayerViewContainer = this.f10414g;
        if (thumbPlayerViewContainer != null) {
            return thumbPlayerViewContainer.isPlaying();
        }
        kotlin.jvm.internal.o.o("tpPlayerView");
        throw null;
    }
}

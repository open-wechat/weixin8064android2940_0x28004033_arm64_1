package j24;

import ah0.v;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.autogen.events.OnlineVideoEvent;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoViewMgr$onlineVideoEventListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import dl.jn;
import j24.h2;
import j24.j2;
import java.util.UUID;
import kotlin.jvm.internal.o;
import z14.h;

/* loaded from: classes4.dex */
public final class j2 {

    /* renamed from: a */
    public StoryVideoView f276331a;

    /* renamed from: b */
    public f2 f276332b;

    /* renamed from: c */
    public boolean f276333c;

    /* renamed from: d */
    public String f276334d;

    /* renamed from: e */
    public boolean f276335e;

    /* renamed from: f */
    public z14.h f276336f;

    /* renamed from: g */
    public boolean f276337g;

    /* renamed from: i */
    public boolean f276339i;

    /* renamed from: k */
    public int f276341k;

    /* renamed from: l */
    public final StoryVideoViewMgr$onlineVideoEventListener$1 f276342l;

    /* renamed from: m */
    public final i2 f276343m;

    /* renamed from: h */
    public final eo.e f276338h = new eo.e(a3.f181960a);

    /* renamed from: j */
    public final long f276340j = 987;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoViewMgr$onlineVideoEventListener$1, com.tencent.mm.sdk.event.IListener] */
    public j2() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        ?? r16 = new IListener<OnlineVideoEvent>(b0Var) { // from class: com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoViewMgr$onlineVideoEventListener$1
            {
                this.__eventId = -2133747774;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                OnlineVideoEvent event = (OnlineVideoEvent) iEvent;
                o.g(event, "event");
                j2 j2Var = this.f162216d;
                j2Var.getClass();
                StringBuilder sb6 = new StringBuilder("onelinevideo event callback, retcode:");
                jn jnVar = event.f51936g;
                sb6.append(jnVar != null ? Integer.valueOf(jnVar.f213291b) : null);
                sb6.append(", currVideoItem:");
                sb6.append(j2Var.f276336f);
                m2.j("MicroMsg.Gallery.StoryVideoViewMgr", sb6.toString(), null);
                h hVar = j2Var.f276336f;
                if (hVar != null) {
                    if (!(hVar.f441075a == 0) && jnVar.f213291b == -21112) {
                        v.V(new h2(j2Var, event));
                    }
                }
                return false;
            }
        };
        this.f276342l = r16;
        m2.j("MicroMsg.Gallery.StoryVideoViewMgr", "init create StoryVideoViewMgr " + hashCode(), null);
        r16.alive();
        this.f276343m = new i2(this);
    }

    public final void a(ViewGroup parent, ViewGroup.LayoutParams layoutParams) {
        StoryVideoView storyVideoView;
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f276341k = 0;
        StoryVideoView storyVideoView2 = this.f276331a;
        boolean zB = kotlin.jvm.internal.o.b(storyVideoView2 != null ? storyVideoView2.getParent() : null, parent);
        StringBuilder sb6 = new StringBuilder("attachVideoView, parent:");
        sb6.append(parent.hashCode());
        sb6.append(", isVideoPause:false, currentSessionId:");
        sb6.append(this.f276334d);
        sb6.append(", isPlayingVideoItem:");
        sb6.append(this.f276335e);
        sb6.append(" videoView ");
        StoryVideoView storyVideoView3 = this.f276331a;
        sb6.append(storyVideoView3 != null ? Integer.valueOf(storyVideoView3.hashCode()) : null);
        sb6.append(" sameParent ");
        sb6.append(zB);
        sb6.append(" this:");
        sb6.append(hashCode());
        m2.o("MicroMsg.Gallery.StoryVideoViewMgr", sb6.toString(), new Object[0]);
        c(parent, true);
        if (this.f276331a == null) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            StoryVideoView storyVideoView4 = new StoryVideoView(context, null);
            this.f276331a = storyVideoView4;
            f2 f2Var = new f2(this);
            this.f276332b = f2Var;
            storyVideoView4.setIOnlineVideoProxy(f2Var);
            StoryVideoView storyVideoView5 = this.f276331a;
            if (storyVideoView5 != null) {
                storyVideoView5.setIMMVideoViewCallback(this.f276343m);
            }
            StoryVideoView storyVideoView6 = this.f276331a;
            if (storyVideoView6 != null) {
                storyVideoView6.setReporter(new g2(this));
            }
            this.f276335e = false;
        }
        if (zB) {
            if (layoutParams == null || (storyVideoView = this.f276331a) == null) {
                return;
            }
            storyVideoView.setLayoutParams(layoutParams);
            return;
        }
        if (layoutParams == null) {
            parent.addView(this.f276331a);
        } else {
            parent.addView(this.f276331a, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(z14.h r8, boolean r9) {
        /*
            r7 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r8, r0)
            r0 = 1
            r1 = 0
            r2 = 0
            int r3 = r8.f441075a
            z14.i r4 = r8.f441079e
            if (r3 == 0) goto L25
            z14.h r5 = r7.f276336f
            if (r5 == 0) goto L19
            int r6 = r5.f441075a
            if (r6 != r3) goto L19
            r3 = r0
            goto L1a
        L19:
            r3 = r2
        L1a:
            if (r3 == 0) goto L25
            if (r5 == 0) goto L21
            z14.i r3 = r5.f441079e
            goto L22
        L21:
            r3 = r1
        L22:
            if (r4 != r3) goto L25
            goto L55
        L25:
            wq4.x16 r3 = r8.f441080f
            java.lang.String r3 = r3.f413919f
            if (r3 == 0) goto L34
            int r3 = r3.length()
            if (r3 != 0) goto L32
            goto L34
        L32:
            r3 = r2
            goto L35
        L34:
            r3 = r0
        L35:
            if (r3 != 0) goto L57
            z14.h r3 = r7.f276336f
            if (r3 == 0) goto L42
            wq4.x16 r3 = r3.f441080f
            if (r3 == 0) goto L42
            java.lang.String r3 = r3.f413919f
            goto L43
        L42:
            r3 = r1
        L43:
            wq4.x16 r5 = r8.f441080f
            java.lang.String r5 = r5.f413919f
            boolean r3 = kotlin.jvm.internal.o.b(r3, r5)
            if (r3 == 0) goto L57
            z14.h r3 = r7.f276336f
            if (r3 == 0) goto L53
            z14.i r1 = r3.f441079e
        L53:
            if (r4 != r1) goto L57
        L55:
            r1 = r0
            goto L58
        L57:
            r1 = r2
        L58:
            r1 = r1 ^ r0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "change:"
            r3.<init>(r4)
            r3.append(r1)
            r4 = 32
            r3.append(r4)
            boolean r4 = r7.f276337g
            r3.append(r4)
            java.lang.String r4 = ", "
            r3.append(r4)
            r3.append(r9)
            java.lang.String r4 = ", changeVideoItem: origin: "
            r3.append(r4)
            z14.h r4 = r7.f276336f
            r3.append(r4)
            java.lang.String r4 = ", new: "
            r3.append(r4)
            r3.append(r8)
            java.lang.String r4 = ",  change:"
            r3.append(r4)
            r3.append(r1)
            java.lang.String r4 = " this:"
            r3.append(r4)
            int r4 = r7.hashCode()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.String r5 = "MicroMsg.Gallery.StoryVideoViewMgr"
            com.tencent.mm.sdk.platformtools.m2.o(r5, r3, r4)
            if (r1 == 0) goto Lb6
            r7.f276336f = r8
            boolean r8 = r7.f276337g
            if (r8 != 0) goto Lb0
            if (r9 == 0) goto Lb6
        Lb0:
            r7.e(r2, r0)
            r7.d()
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j24.j2.b(z14.h, boolean):void");
    }

    public final void c(ViewGroup viewGroup, boolean z16) {
        StringBuilder sb6 = new StringBuilder("checkDetachVideoView, videoView:");
        StoryVideoView storyVideoView = this.f276331a;
        sb6.append(storyVideoView != null ? storyVideoView.hashCode() : 0);
        sb6.append(", isPlay:");
        StoryVideoView storyVideoView2 = this.f276331a;
        sb6.append(storyVideoView2 != null ? storyVideoView2.isPlaying() : false);
        sb6.append(", parent:");
        StoryVideoView storyVideoView3 = this.f276331a;
        ViewParent parent = storyVideoView3 != null ? storyVideoView3.getParent() : null;
        sb6.append(parent != null ? parent.hashCode() : 0);
        sb6.append(", newParent:");
        sb6.append(viewGroup != null ? viewGroup.hashCode() : 0);
        sb6.append(", isPlayingVideoItem:");
        sb6.append(this.f276335e);
        m2.o("MicroMsg.Gallery.StoryVideoViewMgr", sb6.toString(), new Object[0]);
        StoryVideoView storyVideoView4 = this.f276331a;
        if ((storyVideoView4 != null ? storyVideoView4.getParent() : null) != null) {
            StoryVideoView storyVideoView5 = this.f276331a;
            if (kotlin.jvm.internal.o.b(storyVideoView5 != null ? storyVideoView5.getParent() : null, viewGroup)) {
                return;
            }
            e(false, true);
            StoryVideoView storyVideoView6 = this.f276331a;
            ViewParent parent2 = storyVideoView6 != null ? storyVideoView6.getParent() : null;
            kotlin.jvm.internal.o.e(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent2).removeView(this.f276331a);
            this.f276336f = null;
        }
    }

    public final void d() {
        m2.o("MicroMsg.Gallery.StoryVideoViewMgr", "playVideo, false " + this.f276337g + ", " + this.f276336f, new Object[0]);
        StringBuilder sb6 = new StringBuilder("setVideoViewProp, isMute:");
        sb6.append(this.f276333c);
        m2.j("MicroMsg.Gallery.StoryVideoViewMgr", sb6.toString(), null);
        StoryVideoView storyVideoView = this.f276331a;
        if (storyVideoView != null) {
            storyVideoView.setMute(this.f276333c);
        }
        this.f276337g = true;
        z14.h hVar = this.f276336f;
        if (hVar != null) {
            this.f276334d = UUID.randomUUID().toString();
            f2 f2Var = this.f276332b;
            if (f2Var != null) {
                f2Var.f276307f = hVar;
                f2Var.f276305d = v14.k0.f377867a.b(hVar);
                m2.j("MicroMsg.VideoPlayProxy", "setStoryVideoItem " + hVar + " videoCache " + f2Var.f276305d, null);
            }
            StoryVideoView storyVideoView2 = this.f276331a;
            if (storyVideoView2 != null) {
                storyVideoView2.l0(hVar, this.f276334d);
            }
            if (hVar.f441079e != z14.i.f441082d) {
                this.f276335e = true;
            }
            if (!this.f276339i) {
                this.f276338h.b();
                this.f276339i = true;
            }
        }
        d24.d.f207630d.f57997d = w4.d(this.f276331a != null ? r1.getContext() : null);
    }

    public final void e(boolean z16, boolean z17) {
        m2.o("MicroMsg.Gallery.StoryVideoViewMgr", "stopVideo, detach: " + z16, new Object[0]);
        if (this.f276335e) {
            this.f276334d = null;
            StoryVideoView storyVideoView = this.f276331a;
            if (storyVideoView != null) {
                storyVideoView.stop();
            }
            if (this.f276339i) {
                this.f276338h.a();
                this.f276339i = false;
            }
            this.f276335e = false;
        }
        if (z16) {
            this.f276337g = false;
            c(null, z17);
            d24.d dVar = d24.d.f207627a;
            d24.d.f207630d.f58004k = System.currentTimeMillis();
            if (z17) {
                dVar.c();
            }
        }
    }
}

package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.MegaVideoSeeLaterDeletedEvent;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoGreenSeekBar;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import org.json.JSONException;
import wq4.ku0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class tl implements xm2.x3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lm f98920a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98921b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f98922c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoGreenSeekBar f98923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f98924e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f98925f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f98926g;

    public tl(lm lmVar, c75.s0 s0Var, FinderVideoLayout finderVideoLayout, FinderVideoGreenSeekBar finderVideoGreenSeekBar, boolean z16, long j16, sf2.r1 r1Var) {
        this.f98920a = lmVar;
        this.f98921b = s0Var;
        this.f98922c = finderVideoLayout;
        this.f98923d = finderVideoGreenSeekBar;
        this.f98924e = z16;
        this.f98925f = j16;
        this.f98926g = r1Var;
    }

    @Override // xm2.x3
    public void a(int i16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x003a  */
    @Override // xm2.x3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(float r4) {
        /*
            r3 = this;
            r0 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r1 = 1
            r2 = 0
            if (r0 != 0) goto La
            r0 = r1
            goto Lb
        La:
            r0 = r2
        Lb:
            if (r0 == 0) goto L11
            r4 = 2131691124(0x7f0f0674, float:1.901131E38)
            goto L3d
        L11:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L19
            r0 = r1
            goto L1a
        L19:
            r0 = r2
        L1a:
            if (r0 == 0) goto L1d
            goto L3a
        L1d:
            r0 = 1069547520(0x3fc00000, float:1.5)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L25
            r0 = r1
            goto L26
        L25:
            r0 = r2
        L26:
            if (r0 == 0) goto L2c
            r4 = 2131691126(0x7f0f0676, float:1.9011315E38)
            goto L3d
        L2c:
            r0 = 1073741824(0x40000000, float:2.0)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L33
            goto L34
        L33:
            r1 = r2
        L34:
            if (r1 == 0) goto L3a
            r4 = 2131691127(0x7f0f0677, float:1.9011317E38)
            goto L3d
        L3a:
            r4 = 2131691125(0x7f0f0675, float:1.9011313E38)
        L3d:
            c75.s0 r0 = r3.f98921b
            r1 = 2131312062(0x7f093dbe, float:1.8242482E38)
            android.view.View r0 = r0.n(r1)
            com.tencent.mm.ui.widget.imageview.WeImageView r0 = (com.tencent.mm.ui.widget.imageview.WeImageView) r0
            if (r0 == 0) goto L4d
            r0.setImageResource(r4)
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.tl.b(float):void");
    }

    @Override // xm2.x3
    public void c(long j16) {
        FinderVideoLayout finderVideoLayout = this.f98922c;
        if (finderVideoLayout.K()) {
            this.f98923d.setIsPlay(true);
        }
        if (this.f98924e) {
            long videoDurationMs = this.f98925f;
            if (videoDurationMs <= 0) {
                xm2.o9 videoView = finderVideoLayout.getVideoView();
                FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
                videoDurationMs = finderThumbPlayerProxy != null ? finderThumbPlayerProxy.getVideoDurationMs() : 0L;
            }
            if (j16 <= 0 || videoDurationMs <= 0) {
                return;
            }
            lm lmVar = this.f98920a;
            long j17 = lmVar.f98281l1;
            sf2.r1 r1Var = this.f98926g;
            if (j17 != r1Var.getItemId()) {
                oh5.g gVar = com.tencent.mm.plugin.finder.feed.model.fa.f102003d;
                if (videoDurationMs - j16 <= ((Number) ((oh5.n) com.tencent.mm.plugin.finder.feed.model.fa.f102003d).getValue()).longValue() * 1000) {
                    lmVar.f98281l1 = r1Var.getItemId();
                    Context context = this.f98921b.f20431e;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    com.tencent.mm.plugin.finder.viewmodel.component.yq yqVar = (com.tencent.mm.plugin.finder.viewmodel.component.yq) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.yq.class);
                    if (yqVar != null) {
                        com.tencent.mm.plugin.finder.feed.zk zkVar = yqVar.f128411d;
                        zkVar.getClass();
                        com.tencent.mm.plugin.finder.feed.model.fa faVar = zkVar.f105447s;
                        faVar.getClass();
                        faVar.a(r1Var.getItemId(), r1Var.getFeedObject().getObjectNonceId(), (60 & 4) != 0 ? null : null, (60 & 8) != 0 ? null : null, (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? null : null);
                    }
                }
            }
        }
    }

    @Override // xm2.x3
    public void d() {
    }

    @Override // xm2.x3
    public void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoConvert", "onPlayStatusChange: isPlay=" + z16, null);
        lm lmVar = this.f98920a;
        if (!z16) {
            Runnable runnable = lmVar.f98284y0;
            if (runnable != null) {
                lmVar.K1().removeCallbacks(runnable);
                lmVar.f98284y0 = null;
                return;
            }
            return;
        }
        Runnable runnable2 = lmVar.f98284y0;
        if (runnable2 != null) {
            lmVar.K1().removeCallbacks(runnable2);
            lmVar.f98284y0 = null;
        }
        lmVar.f98284y0 = new ol(this.f98921b, lmVar);
        lmVar.K1().postDelayed(lmVar.f98284y0, 5000L);
    }

    @Override // xm2.x3
    public void onVideoEnded() throws JSONException {
        ku0 ku0Var;
        c75.s0 s0Var = this.f98921b;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.yq yqVar = (com.tencent.mm.plugin.finder.viewmodel.component.yq) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.viewmodel.component.yq.class);
        if (yqVar != null) {
            sf2.r1 item = this.f98926g;
            kotlin.jvm.internal.o.g(item, "item");
            com.tencent.mm.plugin.finder.feed.zk zkVar = yqVar.f128411d;
            zkVar.getClass();
            zd2 object_extend = item.getFeedObject().getFinderObject().getObject_extend();
            int integer = 0;
            if (object_extend != null && (ku0Var = (ku0) object_extend.getCustom(38)) != null) {
                integer = ku0Var.getInteger(0);
            }
            if (integer == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "try delete see later on video play end id:" + item.getItemId(), null);
                if (com.tencent.mm.sdk.event.d.f181880d.c(MegaVideoSeeLaterDeletedEvent.class)) {
                    MegaVideoSeeLaterDeletedEvent megaVideoSeeLaterDeletedEvent = new MegaVideoSeeLaterDeletedEvent();
                    megaVideoSeeLaterDeletedEvent.f51840g.f213996a = item;
                    megaVideoSeeLaterDeletedEvent.e();
                } else {
                    we2.u0.f391426a.e(zkVar.f105435d, item.getItemId(), item.c0(), (24 & 8) != 0 ? false : true, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : new com.tencent.mm.plugin.finder.feed.pk(item, null), (24 & 64) != 0 ? null : new com.tencent.mm.plugin.finder.feed.qk(null));
                }
            }
            yqVar.C3(s0Var);
        }
    }
}

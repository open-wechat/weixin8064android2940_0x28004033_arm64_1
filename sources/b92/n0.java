package b92;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.th1;

/* loaded from: classes3.dex */
public final class n0 extends FrameLayout {

    /* renamed from: d */
    public final wa2.m0 f13331d;

    /* renamed from: e */
    public final wa2.o0 f13332e;

    /* renamed from: f */
    public final oh5.g f13333f;

    /* renamed from: g */
    public final oh5.g f13334g;

    /* renamed from: h */
    public Boolean f13335h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Context context, wa2.m0 pluginAbility, wa2.o0 service) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        this.f13331d = pluginAbility;
        this.f13332e = service;
        this.f13333f = oh5.h.a(new m0(context, this));
        this.f13334g = oh5.h.a(new l0(context, this));
        setClipChildren(false);
        getAnchorCoverWidget().setVisibility(0);
        getAudioCoverWidget().setVisibility(0);
    }

    private final f92.d getAnchorCoverWidget() {
        return (f92.d) ((oh5.n) this.f13334g).getValue();
    }

    private final f92.i getAudioCoverWidget() {
        return (f92.i) ((oh5.n) this.f13333f).getValue();
    }

    public final void a(String sdkUserId, th1 finderLiveContact) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        ViewGroup.LayoutParams layoutParams6;
        ViewGroup.LayoutParams layoutParams7;
        ViewGroup.LayoutParams layoutParams8;
        kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
        kotlin.jvm.internal.o.g(finderLiveContact, "finderLiveContact");
        this.f13335h = null;
        wa2.m0 m0Var = this.f13331d;
        if (x8.D0(m0Var.Y().o(), sdkUserId)) {
            b(getAnchorCoverWidget(), sdkUserId, finderLiveContact);
        } else {
            b(getAudioCoverWidget(), sdkUserId, finderLiveContact);
        }
        boolean zT = m0Var.Y().t();
        if (!kotlin.jvm.internal.o.b(this.f13335h, Boolean.valueOf(zT))) {
            this.f13335h = Boolean.valueOf(zT);
            f92.i audioCoverWidget = getAudioCoverWidget();
            if (zT) {
                RipperAnimateView ripperAnimateView = audioCoverWidget.D;
                if (ripperAnimateView != null && (layoutParams8 = ripperAnimateView.getLayoutParams()) != null) {
                    int iB = is4.a.b(audioCoverWidget.getContext(), 96);
                    layoutParams8.width = iB;
                    layoutParams8.height = iB;
                    RipperAnimateView ripperAnimateView2 = audioCoverWidget.D;
                    if (ripperAnimateView2 != null) {
                        ripperAnimateView2.setInitRadius(is4.a.b(audioCoverWidget.getContext(), 32));
                    }
                }
                ImageView finderLiveMicUserAvatar = audioCoverWidget.getFinderLiveMicUserAvatar();
                if (finderLiveMicUserAvatar != null && (layoutParams7 = finderLiveMicUserAvatar.getLayoutParams()) != null) {
                    int iB2 = is4.a.b(audioCoverWidget.getContext(), 64);
                    layoutParams7.width = iB2;
                    layoutParams7.height = iB2;
                }
            } else {
                RipperAnimateView ripperAnimateView3 = audioCoverWidget.D;
                if (ripperAnimateView3 != null && (layoutParams2 = ripperAnimateView3.getLayoutParams()) != null) {
                    int iB3 = is4.a.b(audioCoverWidget.getContext(), 116);
                    layoutParams2.width = iB3;
                    layoutParams2.height = iB3;
                    RipperAnimateView ripperAnimateView4 = audioCoverWidget.D;
                    if (ripperAnimateView4 != null) {
                        ripperAnimateView4.setInitRadius(is4.a.b(audioCoverWidget.getContext(), 40));
                    }
                }
                ImageView finderLiveMicUserAvatar2 = audioCoverWidget.getFinderLiveMicUserAvatar();
                if (finderLiveMicUserAvatar2 != null && (layoutParams = finderLiveMicUserAvatar2.getLayoutParams()) != null) {
                    int iB4 = is4.a.b(audioCoverWidget.getContext(), 80);
                    layoutParams.width = iB4;
                    layoutParams.height = iB4;
                }
            }
            f92.d anchorCoverWidget = getAnchorCoverWidget();
            if (zT) {
                RipperAnimateView waveView = anchorCoverWidget.getWaveView();
                if (waveView != null && (layoutParams6 = waveView.getLayoutParams()) != null) {
                    int iB5 = is4.a.b(anchorCoverWidget.getContext(), 96);
                    layoutParams6.width = iB5;
                    layoutParams6.height = iB5;
                    RipperAnimateView waveView2 = anchorCoverWidget.getWaveView();
                    if (waveView2 != null) {
                        waveView2.setInitRadius(is4.a.b(anchorCoverWidget.getContext(), 32));
                    }
                }
                ImageView finderLiveMicUserAvatar3 = anchorCoverWidget.getFinderLiveMicUserAvatar();
                if (finderLiveMicUserAvatar3 != null && (layoutParams5 = finderLiveMicUserAvatar3.getLayoutParams()) != null) {
                    int iB6 = is4.a.b(anchorCoverWidget.getContext(), 64);
                    layoutParams5.width = iB6;
                    layoutParams5.height = iB6;
                }
            } else {
                RipperAnimateView waveView3 = anchorCoverWidget.getWaveView();
                if (waveView3 != null && (layoutParams4 = waveView3.getLayoutParams()) != null) {
                    int iB7 = is4.a.b(anchorCoverWidget.getContext(), 114);
                    layoutParams4.width = iB7;
                    layoutParams4.height = iB7;
                    RipperAnimateView waveView4 = anchorCoverWidget.getWaveView();
                    if (waveView4 != null) {
                        waveView4.setInitRadius(is4.a.b(anchorCoverWidget.getContext(), 40));
                    }
                }
                ImageView finderLiveMicUserAvatar4 = anchorCoverWidget.getFinderLiveMicUserAvatar();
                if (finderLiveMicUserAvatar4 != null && (layoutParams3 = finderLiveMicUserAvatar4.getLayoutParams()) != null) {
                    int iB8 = is4.a.b(anchorCoverWidget.getContext(), 80);
                    layoutParams3.width = iB8;
                    layoutParams3.height = iB8;
                }
            }
        }
        m2.j("KTVSingerLayout", "bindData sdkUserId: ".concat(sdkUserId), null);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 l92.a, still in use, count: 2, list:
          (r2v0 l92.a) from 0x00b1: MOVE (r40v0 l92.a) = (r2v0 l92.a)
          (r2v0 l92.a) from 0x003f: MOVE (r40v2 l92.a) = (r2v0 l92.a)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public final void b(gb2.m r43, java.lang.String r44, wq4.th1 r45) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b92.n0.b(gb2.m, java.lang.String, wq4.th1):void");
    }

    public final void c() {
        xd2.p pVar;
        f92.i audioCoverWidget = getAudioCoverWidget();
        l92.a finderLiveMicCoverData = audioCoverWidget.getFinderLiveMicCoverData();
        if (finderLiveMicCoverData == null || (pVar = finderLiveMicCoverData.f296806a) == null) {
            return;
        }
        audioCoverWidget.f(pVar.f422732n, pVar.f422740v, false);
    }

    public final wa2.m0 getPluginAbility() {
        return this.f13331d;
    }

    public final wa2.o0 getService() {
        return this.f13332e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2.j("KTVSingerLayout", "onAttachedToWindow", null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2.j("KTVSingerLayout", "onDetachedFromWindow", null);
    }
}

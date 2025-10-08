package f92;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import cb2.m;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import v72.d0;
import wa2.m0;
import wa2.n0;
import wa2.o0;
import xd2.p;

/* loaded from: classes14.dex */
public final class d extends za2.c {

    /* renamed from: y, reason: collision with root package name */
    public ViewGroup f227501y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f227502z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
        if (pluginAbility.K() == n0.f390170d) {
            getRoot().setOnClickListener(new a(this, service, pluginAbility));
        }
    }

    @Override // za2.c, gb2.m
    public void L() {
        g72.a aVar;
        super.L();
        v(this.f227502z);
        RipperAnimateView waveView = getWaveView();
        if (waveView != null) {
            waveView.b(getService().a());
        }
        p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser != null) {
            if (d3.L3(bindLinkMicUser.f422721c)) {
                RipperAnimateView waveView2 = getWaveView();
                if (waveView2 != null) {
                    waveView2.setAnimateMode(ua2.e.f371652d);
                }
            } else {
                RipperAnimateView waveView3 = getWaveView();
                if (waveView3 != null) {
                    waveView3.setAnimateMode(ua2.e.f371653e);
                }
            }
        }
        getFinderLiveMicGiftItemLayout().setVisibility(8);
        if (!E() || (aVar = (g72.a) getPluginAbility().l(g72.a.class)) == null) {
            return;
        }
        aVar.N3(1, 4);
    }

    @Override // za2.c
    public void S() {
        View viewInflate = ad.b(getContext()).inflate(R.layout.drc, (ViewGroup) this, false);
        int i16 = R.id.auj;
        if (((LinearLayout) q5.b.a(viewInflate, R.id.auj)) != null) {
            i16 = R.id.fa_;
            FinderFixedTextView finderFixedTextView = (FinderFixedTextView) q5.b.a(viewInflate, R.id.fa_);
            if (finderFixedTextView != null) {
                i16 = R.id.fag;
                if (((FrameLayout) q5.b.a(viewInflate, R.id.fag)) != null) {
                    i16 = R.id.fah;
                    if (((WeImageView) q5.b.a(viewInflate, R.id.fah)) != null) {
                        i16 = R.id.fak;
                        View viewA = q5.b.a(viewInflate, R.id.fak);
                        if (viewA != null) {
                            d0 d0VarA = d0.a(viewA);
                            FinderFixedTextView finderFixedTextView2 = (FinderFixedTextView) q5.b.a(viewInflate, R.id.qrk);
                            if (finderFixedTextView2 != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                int i17 = R.id.qrn;
                                ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.qrn);
                                if (imageView != null) {
                                    i17 = R.id.qxy;
                                    RipperAnimateView ripperAnimateView = (RipperAnimateView) q5.b.a(viewInflate, R.id.qxy);
                                    if (ripperAnimateView != null) {
                                        setWaveView(ripperAnimateView);
                                        getPluginAbility().Y().b(new c(this));
                                        setFinderLiveMicUserAvatar(imageView);
                                        this.f227502z = finderFixedTextView2;
                                        setFinderLiveMicHeartText(finderFixedTextView);
                                        RelativeLayout relativeLayout = d0VarA.f379672a;
                                        o.f(relativeLayout, "getRoot(...)");
                                        setFinderLiveMicGiftItemLayout(relativeLayout);
                                        getFinderLiveMicGiftItemLayout().setTranslationY(-is4.a.b(getContext(), 10));
                                        getFinderLiveMicGiftItemLayout().setTranslationX(is4.a.b(getContext(), 32));
                                        o.f(constraintLayout, "getRoot(...)");
                                        setRoot(constraintLayout);
                                        return;
                                    }
                                }
                                i16 = i17;
                            } else {
                                i16 = R.id.qrk;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    public final ViewGroup getFinderLiveMicGiftItemLayout() {
        ViewGroup viewGroup = this.f227501y;
        if (viewGroup != null) {
            return viewGroup;
        }
        o.o("finderLiveMicGiftItemLayout");
        throw null;
    }

    @Override // za2.c, gb2.m, cb2.m
    public ValueAnimator getGiftInAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(this));
        return valueAnimatorOfFloat;
    }

    @Override // za2.c, gb2.m, cb2.m
    public ViewGroup getGiftRootView() {
        return getFinderLiveMicGiftItemLayout();
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    public final TextView getNickTextView() {
        return this.f227502z;
    }

    @Override // wa2.i
    public String getTagString() {
        return "KTVSingMicAnchorCoverWidget";
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    public final void setFinderLiveMicGiftItemLayout(ViewGroup viewGroup) {
        o.g(viewGroup, "<set-?>");
        this.f227501y = viewGroup;
    }

    public final void setNickTextView(TextView textView) {
        this.f227502z = textView;
    }

    @Override // wa2.i
    public void t(ImageView imageView) {
        p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser == null || imageView == null) {
            return;
        }
        imageView.setVisibility(0);
        boolean zL3 = d3.L3(bindLinkMicUser.f422721c);
        p1 p1Var = p1.f319052a;
        if (zL3) {
            p1Var.a().c(new z3(bindLinkMicUser.f422720b, f40.f119622f), imageView, p1Var.h(o1.f319037s));
        } else {
            p1Var.l().c(new z3(bindLinkMicUser.f422720b, f40.f119622f), imageView, p1Var.h(o1.f319037s));
        }
    }
}

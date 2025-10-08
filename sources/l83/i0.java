package l83;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.model.a2;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.mt_render.mt_render_impl.render.VideoView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import nt0.x1;
import p53.u0;

/* loaded from: classes12.dex */
public final class i0 extends FrameLayout {

    /* renamed from: d */
    public final oh5.g f296617d;

    /* renamed from: e */
    public final oh5.g f296618e;

    /* renamed from: f */
    public final oh5.g f296619f;

    /* renamed from: g */
    public final oh5.g f296620g;

    /* renamed from: h */
    public final oh5.g f296621h;

    /* renamed from: i */
    public final oh5.g f296622i;

    /* renamed from: m */
    public String f296623m;

    /* renamed from: n */
    public Boolean f296624n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f296617d = oh5.h.a(new z(this));
        this.f296618e = oh5.h.a(new h0(this));
        this.f296619f = oh5.h.a(new c0(this));
        this.f296620g = oh5.h.a(new b0(this));
        this.f296621h = oh5.h.a(new y(this));
        this.f296622i = oh5.h.a(a0.f296596d);
        LayoutInflater.from(context).inflate(R.layout.c31, (ViewGroup) this, true);
        this.f296623m = "";
    }

    private final TextView getAvatarLayoutInfo() {
        return (TextView) ((oh5.n) this.f296621h).getValue();
    }

    public final ImageView getAvatarView() {
        return (ImageView) ((oh5.n) this.f296617d).getValue();
    }

    private final ImageView getLoadingView() {
        return (ImageView) ((oh5.n) this.f296620g).getValue();
    }

    private final ImageView getMaskView() {
        return (ImageView) ((oh5.n) this.f296619f).getValue();
    }

    public final VideoView getVideoView() {
        return (VideoView) ((oh5.n) this.f296618e).getValue();
    }

    public final void c() {
        m2.j("MicroMsg.MT.MultiTalkAvatarView", "close " + this.f296623m, null);
        a2 a2VarN = e3.sa().n();
        if (a2VarN != null) {
            VideoView videoView = getVideoView();
            kotlin.jvm.internal.o.f(videoView, "<get-videoView>(...)");
            a2VarN.l(videoView, this.f296623m);
        }
    }

    public final void d(com.tencent.mm.plugin.multitalk.ui.t memberInfo) {
        String str;
        kotlin.jvm.internal.o.g(memberInfo, "memberInfo");
        Boolean bool = this.f296624n;
        boolean z16 = memberInfo.f141490d;
        boolean zB = kotlin.jvm.internal.o.b(bool, Boolean.valueOf(z16));
        String str2 = memberInfo.f141488b;
        if (!zB) {
            this.f296624n = Boolean.valueOf(z16);
            ((o53.a) ((u0) n0.c(u0.class))).getClass();
            String strC = x1.c(str2);
            if (z16) {
                String string = getContext().getString(R.string.h13);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                str = String.format(string, Arrays.copyOf(new Object[]{strC}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
            } else {
                String string2 = getContext().getString(R.string.h12);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                str = String.format(string2, Arrays.copyOf(new Object[]{strC}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
            }
            getVideoView().setContentDescription(str);
            getAvatarView().setContentDescription(str);
        }
        if (z16 || memberInfo.a()) {
            this.f296623m = str2;
            a2 a2VarN = e3.sa().n();
            if (a2VarN != null) {
                VideoView videoView = getVideoView();
                kotlin.jvm.internal.o.f(videoView, "<get-videoView>(...)");
                a2VarN.a(videoView, str2);
            }
            if (indexOfChild(getVideoView()) == -1) {
                addView(getVideoView(), 0);
            }
            if (getAvatarView().getVisibility() == 0) {
                m2.j("MicroMsg.MT.MultiTalkAvatarView", "refreshVideoState: show video view", null);
                getVideoView().setOnFrame(new f0(this));
            }
        } else {
            a2 a2VarN2 = e3.sa().n();
            if (a2VarN2 != null) {
                VideoView videoView2 = getVideoView();
                kotlin.jvm.internal.o.f(videoView2, "<get-videoView>(...)");
                a2VarN2.l(videoView2, str2);
            }
            ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).fa(getAvatarView(), str2);
            getAvatarView().setBackgroundColor(-16776961);
            getVideoView().setOnFrame(g0.f296609d);
            getAvatarView().setVisibility(0);
            removeView(getVideoView());
        }
        if (getAvatarLayoutInfo().getVisibility() == 0) {
            getAvatarLayoutInfo().setText("isILink: " + ((Boolean) ((oh5.n) this.f296622i).getValue()).booleanValue() + "\nmid:" + memberInfo.f141487a);
        }
    }

    public final void e(com.tencent.mm.plugin.multitalk.ui.t memberInfo) {
        AnimationDrawable animationDrawable;
        kotlin.jvm.internal.o.g(memberInfo, "memberInfo");
        if (memberInfo.f141489c || memberInfo.f141494h == 102) {
            getMaskView().setVisibility(0);
            getLoadingView().setVisibility(0);
            Drawable background = getLoadingView().getBackground();
            animationDrawable = background instanceof AnimationDrawable ? (AnimationDrawable) background : null;
            if (animationDrawable != null) {
                animationDrawable.start();
                return;
            }
            return;
        }
        getMaskView().setVisibility(8);
        getLoadingView().setVisibility(8);
        Drawable background2 = getLoadingView().getBackground();
        animationDrawable = background2 instanceof AnimationDrawable ? (AnimationDrawable) background2 : null;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }
}

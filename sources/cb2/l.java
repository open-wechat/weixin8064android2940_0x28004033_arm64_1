package cb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import gb2.z;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import md2.k4;
import org.json.JSONException;
import v72.d0;
import v72.n0;
import v72.q0;
import v72.w;
import wa2.m0;
import wa2.o0;
import wa2.y;
import xd2.p;

/* loaded from: classes3.dex */
public final class l extends i {

    /* renamed from: x, reason: collision with root package name */
    public final n0 f21757x;

    /* renamed from: y, reason: collision with root package name */
    public final z f21758y;

    /* renamed from: z, reason: collision with root package name */
    public z f21759z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 2);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
        View viewInflate = ad.b(context).inflate(R.layout.f45007av1, (ViewGroup) this, false);
        int i16 = R.id.f8q;
        View viewA = q5.b.a(viewInflate, R.id.f8q);
        if (viewA != null) {
            w wVarA = w.a(viewA);
            i16 = R.id.fa_;
            TextView textView = (TextView) q5.b.a(viewInflate, R.id.fa_);
            if (textView != null) {
                i16 = R.id.fag;
                FrameLayout frameLayout = (FrameLayout) q5.b.a(viewInflate, R.id.fag);
                if (frameLayout != null) {
                    i16 = R.id.faj;
                    View viewA2 = q5.b.a(viewInflate, R.id.faj);
                    if (viewA2 != null) {
                        d0 d0VarA = d0.a(viewA2);
                        i16 = R.id.rmf;
                        View viewA3 = q5.b.a(viewInflate, R.id.rmf);
                        if (viewA3 != null) {
                            q0 q0VarA = q0.a(viewA3);
                            RoundCornerConstraintLayout roundCornerConstraintLayout = (RoundCornerConstraintLayout) viewInflate;
                            int i17 = R.id.jj8;
                            TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.jj8);
                            if (textView2 != null) {
                                i17 = R.id.jja;
                                View viewA4 = q5.b.a(viewInflate, R.id.jja);
                                if (viewA4 != null) {
                                    i17 = R.id.n0k;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(viewInflate, R.id.n0k);
                                    if (constraintLayout != null) {
                                        this.f21757x = new n0(roundCornerConstraintLayout, wVarA, textView, frameLayout, d0VarA, q0VarA, roundCornerConstraintLayout, textView2, viewA4, constraintLayout);
                                        addView(roundCornerConstraintLayout);
                                        roundCornerConstraintLayout.setOnClickListener(this);
                                        LinearLayout linearLayout = q0VarA.f379929a;
                                        o.f(linearLayout, "getRoot(...)");
                                        this.f21758y = new z(linearLayout, pluginAbility, service);
                                        frameLayout.setOnClickListener(this);
                                        return;
                                    }
                                }
                            }
                            i16 = i17;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    private final TextView getMicHeartText() {
        if (!this.f21754w) {
            return this.f21757x.f379888c;
        }
        ViewGroup viewGroupT = getPluginAbility().T();
        if (viewGroupT != null) {
            return (TextView) viewGroupT.findViewById(R.id.fa_);
        }
        return null;
    }

    private final View getVideoFocusMuteView() {
        ViewGroup viewGroupT;
        m0 pluginAbility = getPluginAbility();
        if (pluginAbility == null || (viewGroupT = pluginAbility.T()) == null) {
            return null;
        }
        return viewGroupT.findViewById(R.id.fag);
    }

    @Override // gb2.m
    public void M(TextView textView) {
        super.M(textView);
        if (!getPluginAbility().Y().m() || textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // cb2.i
    public void U(boolean z16) {
        TextView micHeartText;
        ViewGroup viewGroupT;
        ViewGroup viewGroupT2;
        View viewFindViewById;
        float fB = is4.a.b(getContext(), 8);
        if (!(C() ? k4.f304092a.B1() : !S())) {
            fB = 0.0f;
        }
        n0 n0Var = this.f21757x;
        Drawable background = n0Var.f379892g.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(fB);
        }
        if (z16) {
            n0Var.f379886a.setRadius(0.0f);
        } else {
            n0Var.f379886a.setRadius(fB);
        }
        l92.a bindMicData = getBindMicData();
        if (bindMicData != null) {
            if (z16) {
                m0 pluginAbility = getPluginAbility();
                if (pluginAbility != null && (viewGroupT2 = pluginAbility.T()) != null && (viewFindViewById = viewGroupT2.findViewById(R.id.rmf)) != null) {
                    this.f21759z = new z(viewFindViewById, getPluginAbility(), getService());
                }
                z zVar = this.f21759z;
                if (zVar != null) {
                    zVar.b(bindMicData, new y(zVar.f237134a, wa2.z.f390199e));
                }
            } else {
                z zVar2 = this.f21758y;
                if (zVar2 != null) {
                    zVar2.b(bindMicData, new y(this, wa2.z.f390199e));
                }
            }
        }
        if (getBindLinkMicUser() != null) {
            if (z16) {
                n0Var.f379893h.setVisibility(8);
                View videoFocusMuteView = getVideoFocusMuteView();
                if (videoFocusMuteView != null) {
                    videoFocusMuteView.setOnClickListener(new k(this));
                }
            } else {
                n0Var.f379893h.setVisibility(0);
                v(n0Var.f379891f);
            }
        }
        m0 pluginAbility2 = getPluginAbility();
        if (pluginAbility2 != null && (viewGroupT = pluginAbility2.T()) != null && this.f21754w && !C()) {
            ImageView imageView = (ImageView) viewGroupT.findViewById(R.id.u5b);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            viewGroupT.setVisibility(0);
            viewGroupT.setOnClickListener(new j(this));
            p bindLinkMicUser = getBindLinkMicUser();
            View viewFindViewById2 = viewGroupT.findViewById(R.id.jj8);
            if (bindLinkMicUser != null && viewFindViewById2 != null) {
                ((TextView) viewFindViewById2).setText(getContext().getResources().getString(R.string.f47556nl2, k4.G0(k4.f304092a, bindLinkMicUser.f422721c, bindLinkMicUser.f422722d, false, 4, null)));
            }
        }
        M(getMicHeartText());
        if (!z() || (micHeartText = getMicHeartText()) == null) {
            return;
        }
        setTouchDelegate(micHeartText);
        micHeartText.setOnClickListener(this);
    }

    @Override // cb2.m
    public void a() {
    }

    @Override // cb2.m
    public void d() {
    }

    @Override // wa2.l0
    public void e() {
        M(getMicHeartText());
    }

    @Override // gb2.m, wa2.l0
    public void f(boolean z16, int i16, boolean z17) {
        View videoFocusMuteView;
        super.f(z16, i16, z17);
        boolean zA = A();
        n0 n0Var = this.f21757x;
        if (!zA && (!E() || !getPluginAbility().Y().C())) {
            if (this.f21754w && (videoFocusMuteView = getVideoFocusMuteView()) != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(videoFocusMuteView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/focus/FinderLiveMicFocusVideoCoverWidget", "notifyMicUserTalkingStateChange", "(ZIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                videoFocusMuteView.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(videoFocusMuteView, "com/tencent/mm/plugin/finder/live/mic/widget/focus/FinderLiveMicFocusVideoCoverWidget", "notifyMicUserTalkingStateChange", "(ZIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            n0Var.f379889d.setVisibility(8);
            return;
        }
        if (!this.f21754w) {
            n0Var.f379889d.setVisibility(0);
            return;
        }
        View videoFocusMuteView2 = getVideoFocusMuteView();
        if (videoFocusMuteView2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(videoFocusMuteView2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/focus/FinderLiveMicFocusVideoCoverWidget", "notifyMicUserTalkingStateChange", "(ZIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        videoFocusMuteView2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(videoFocusMuteView2, "com/tencent/mm/plugin/finder/live/mic/widget/focus/FinderLiveMicFocusVideoCoverWidget", "notifyMicUserTalkingStateChange", "(ZIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // cb2.i, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // cb2.i, gb2.m, cb2.m
    public ViewGroup getGiftRootView() {
        RelativeLayout relativeLayout = this.f21757x.f379890e.f379672a;
        o.f(relativeLayout, "getRoot(...)");
        return relativeLayout;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public ViewGroup getLuckyMoneyRootView() {
        RelativeLayout relativeLayout = this.f21757x.f379887b.f379976a;
        o.f(relativeLayout, "getRoot(...)");
        return relativeLayout;
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    @Override // cb2.i
    public RoundCornerConstraintLayout getRoundCornerConstraintLayout() {
        RoundCornerConstraintLayout roundCornerConstraintLayout = this.f21757x.f379886a;
        o.f(roundCornerConstraintLayout, "getRoot(...)");
        return roundCornerConstraintLayout;
    }

    @Override // wa2.i
    public String getTagString() {
        return "FocusVideoCoverWidget";
    }

    @Override // cb2.i, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        n0 n0Var = this.f21757x;
        int id6 = n0Var.f379886a.getId();
        boolean z16 = false;
        if (numValueOf != null && numValueOf.intValue() == id6) {
            if (this.f21754w && !D()) {
                T();
                return;
            } else if (E()) {
                gb2.m.O(this, 0, 1, null);
                return;
            } else {
                R();
                return;
            }
        }
        int id7 = n0Var.f379889d.getId();
        if (numValueOf != null && numValueOf.intValue() == id7) {
            J();
            return;
        }
        TextView micHeartText = getMicHeartText();
        if (o.b(numValueOf, micHeartText != null ? Integer.valueOf(micHeartText.getId()) : null)) {
            TextView micHeartText2 = getMicHeartText();
            if (micHeartText2 != null) {
                if (micHeartText2.getVisibility() == 0) {
                    z16 = true;
                }
            }
            if (z16) {
                F();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z zVar = this.f21758y;
        if (zVar != null) {
            zVar.c();
        }
        z zVar2 = this.f21759z;
        if (zVar2 != null) {
            zVar2.c();
        }
    }
}

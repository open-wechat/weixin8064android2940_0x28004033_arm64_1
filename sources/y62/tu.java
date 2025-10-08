package y62;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.hu1;

/* loaded from: classes3.dex */
public final class tu extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f431849m;

    /* renamed from: n, reason: collision with root package name */
    public View f431850n;

    /* renamed from: o, reason: collision with root package name */
    public LiveVoiceRoomLayoutView f431851o;

    /* renamed from: p, reason: collision with root package name */
    public final WeImageView f431852p;

    /* renamed from: q, reason: collision with root package name */
    public final ka2.y f431853q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f431854r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f431855s;

    /* renamed from: t, reason: collision with root package name */
    public final pu f431856t;

    /* renamed from: u, reason: collision with root package name */
    public final su f431857u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f431858v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f431859w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f431860x;

    /* renamed from: y, reason: collision with root package name */
    public int f431861y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431849m = "LiveVoiceMorePreviewController";
        WeImageView weImageView = new WeImageView(com.tencent.mm.sdk.platformtools.a3.f181960a);
        weImageView.setImageResource(R.raw.microphone_note_filled);
        weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.f35935q1));
        this.f431852p = weImageView;
        this.f431853q = new ka2.y(store.getLiveRoomData());
        this.f431854r = oh5.h.a(new qu(this));
        this.f431855s = oh5.h.a(new lu(this));
        this.f431856t = new pu(this);
        this.f431857u = new su();
        this.f431858v = oh5.h.a(new ru(this));
        this.f431859w = oh5.h.a(new mu(this));
        this.f431860x = oh5.h.a(new ku(this));
        this.f431861y = -1;
    }

    public static final void N3(tu tuVar, hu1 hu1Var) {
        int i16 = 8;
        if (((zd2.v0) tuVar.business(zd2.v0.class)).W4()) {
            View view = tuVar.f431850n;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveVoiceModePreviewController", "onModeChange", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveModeInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/LiveVoiceModePreviewController", "onModeChange", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveModeInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = tuVar.f431850n;
        if (view2 == null) {
            return;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        if (k4Var.p2(hu1Var)) {
            if (!ah0.v.y(((zd2.v0) tuVar.business(zd2.v0.class)).f444195p, 64)) {
                ((zd2.v0) tuVar.business(zd2.v0.class)).n5(64 | ((zd2.v0) tuVar.business(zd2.v0.class)).f444195p);
            }
            ((zd2.v0) tuVar.business(zd2.v0.class)).n5(((zd2.v0) tuVar.business(zd2.v0.class)).f444195p & (-16385));
            if (tuVar.f431861y == -1) {
                tuVar.f431861y = com.tencent.mm.ui.nk.c(tuVar.B3());
            }
            View view3 = tuVar.f431850n;
            if (view3 != null) {
                k4Var.g(tuVar.f431849m, view3, false, false, tuVar.f431861y);
            }
            b32.s1 s1VarB = b32.h.f11556a.b(((zd2.v0) tuVar.business(zd2.v0.class)).f444185n);
            if (s1VarB != null) {
                String strI0 = s1VarB.I0();
                LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = tuVar.f431851o;
                if (liveVoiceRoomLayoutView != null) {
                    k4Var.l(liveVoiceRoomLayoutView, strI0);
                }
            }
            Integer numValueOf = hu1Var != null ? Integer.valueOf(hu1Var.getInteger(1)) : null;
            if (numValueOf != null && numValueOf.intValue() == 1) {
                LiveVoiceRoomLayoutView liveVoiceRoomLayoutView2 = tuVar.f431851o;
                oh5.g gVar = tuVar.f431858v;
                if (liveVoiceRoomLayoutView2 != null) {
                    liveVoiceRoomLayoutView2.setAdapter((r92.e) ((oh5.n) gVar).getValue());
                }
                ((r92.e) ((oh5.n) gVar).getValue()).h((LinkedList) ((oh5.n) tuVar.f431854r).getValue(), new Rect());
            } else {
                oh5.g gVar2 = tuVar.f431855s;
                if (numValueOf != null && numValueOf.intValue() == 2) {
                    LiveVoiceRoomLayoutView liveVoiceRoomLayoutView3 = tuVar.f431851o;
                    oh5.g gVar3 = tuVar.f431859w;
                    if (liveVoiceRoomLayoutView3 != null) {
                        liveVoiceRoomLayoutView3.setAdapter((r92.e) ((oh5.n) gVar3).getValue());
                    }
                    ((r92.e) ((oh5.n) gVar3).getValue()).h((LinkedList) ((oh5.n) gVar2).getValue(), new Rect());
                } else if (numValueOf != null && numValueOf.intValue() == 8) {
                    LiveVoiceRoomLayoutView liveVoiceRoomLayoutView4 = tuVar.f431851o;
                    oh5.g gVar4 = tuVar.f431860x;
                    if (liveVoiceRoomLayoutView4 != null) {
                        liveVoiceRoomLayoutView4.setAdapter((r92.e) ((oh5.n) gVar4).getValue());
                    }
                    ((r92.e) ((oh5.n) gVar4).getValue()).h((LinkedList) ((oh5.n) gVar2).getValue(), new Rect());
                }
            }
            i16 = 0;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveVoiceModePreviewController", "onModeChange", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveModeInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/LiveVoiceModePreviewController", "onModeChange", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveModeInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = (LiveVoiceRoomLayoutView) F3(R.id.qrt);
        this.f431851o = liveVoiceRoomLayoutView;
        if (liveVoiceRoomLayoutView != null) {
            FrameLayout singContentLayout = liveVoiceRoomLayoutView.getSingContentLayout();
            WeImageView weImageView = this.f431852p;
            singContentLayout.removeView(weImageView);
            ViewParent parent = weImageView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(weImageView);
            }
            FrameLayout singContentLayout2 = liveVoiceRoomLayoutView.getSingContentLayout();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(is4.a.b(liveVoiceRoomLayoutView.getContext(), 112), is4.a.b(liveVoiceRoomLayoutView.getContext(), 112));
            layoutParams.gravity = 1;
            singContentLayout2.addView(weImageView, layoutParams);
            liveVoiceRoomLayoutView.getContentScrollLayout().setTranslationY(-is4.a.b(liveVoiceRoomLayoutView.getContext(), 96));
        }
        ld2.u.p(this, null, null, new ou(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        FrameLayout singContentLayout;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f431850n = null;
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f431851o;
        if (liveVoiceRoomLayoutView != null && (singContentLayout = liveVoiceRoomLayoutView.getSingContentLayout()) != null) {
            singContentLayout.removeView(this.f431852p);
        }
        this.f431851o = null;
    }
}

package com.tencent.mm.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class LiveTalkRoomTipsBar extends LinearLayout {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f185297v = 0;

    /* renamed from: d, reason: collision with root package name */
    public RelativeLayout f185298d;

    /* renamed from: e, reason: collision with root package name */
    public RelativeLayout f185299e;

    /* renamed from: f, reason: collision with root package name */
    public RelativeLayout f185300f;

    /* renamed from: g, reason: collision with root package name */
    public View f185301g;

    /* renamed from: h, reason: collision with root package name */
    public ListView f185302h;

    /* renamed from: i, reason: collision with root package name */
    public View f185303i;

    /* renamed from: m, reason: collision with root package name */
    public View f185304m;

    /* renamed from: n, reason: collision with root package name */
    public nx4.c f185305n;

    /* renamed from: o, reason: collision with root package name */
    public final Context f185306o;

    /* renamed from: p, reason: collision with root package name */
    public View f185307p;

    /* renamed from: q, reason: collision with root package name */
    public WeImageView f185308q;

    /* renamed from: r, reason: collision with root package name */
    public View f185309r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f185310s;

    /* renamed from: t, reason: collision with root package name */
    public String f185311t;

    /* renamed from: u, reason: collision with root package name */
    public m00.m0 f185312u;

    public LiveTalkRoomTipsBar(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f185306o = context;
        a();
    }

    public static void b(yi0.a aVar, Context context) {
        ph0.g gVar = new ph0.g();
        ((o40.i) bv4.n0.c(o40.i.class)).getClass();
        ((o40.i) bv4.n0.c(o40.i.class)).getClass();
        if (gp.b.g(context) || gp.b.C(context) || gp.b.v(context) || gp.b.e(context)) {
            return;
        }
        gVar.f327125a = !((yi0.d) aVar).field_isSender ? 1 : 0;
        yi0.d dVar = (yi0.d) aVar;
        gVar.f327129e = dVar.field_thumbUrl;
        gVar.f327126b = dVar.field_hostRoomId;
        gVar.f327127c = dVar.field_liveId;
        gVar.f327128d = dVar.field_liveName;
        gVar.f327132h = 1;
        gVar.f327130f = dVar.field_anchorUsername;
        gVar.a();
        if (dVar.field_isSender) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveVisitorIDKeyStat", "markVisitorClickTipbarEnterLive", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1381L, 1L, 1L);
    }

    public final void a() throws Resources.NotFoundException {
        View.inflate(getContext(), R.layout.brn, this);
        this.f185298d = (RelativeLayout) findViewById(R.id.ifj);
        this.f185300f = (RelativeLayout) findViewById(R.id.ifh);
        this.f185307p = findViewById(R.id.aun);
        this.f185308q = (WeImageView) findViewById(R.id.a4f);
        this.f185309r = findViewById(R.id.ifg);
        this.f185299e = (RelativeLayout) findViewById(R.id.ifq);
        this.f185302h = (ListView) findViewById(R.id.ifl);
        View viewInflate = ad.b(this.f185306o).inflate(R.layout.bro, (ViewGroup) null);
        this.f185303i = viewInflate;
        this.f185302h.addFooterView(viewInflate);
        this.f185301g = findViewById(R.id.ifk);
        this.f185312u = (m00.m0) findViewById(R.id.ifn);
        c(true, false);
        this.f185298d.setOnClickListener(new d9(this));
        this.f185300f.setVisibility(8);
        this.f185300f.setOnClickListener(new e9(this));
        this.f185301g.setOnClickListener(new f9(this));
    }

    public final void c(boolean z16, boolean z17) throws Resources.NotFoundException {
        if (z16) {
            if (this.f185299e.getVisibility() == 0 && z17) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.f34705dg);
                animationLoadAnimation.setAnimationListener(new g9(this));
                this.f185299e.startAnimation(animationLoadAnimation);
            } else {
                this.f185299e.setVisibility(8);
                if (!this.f185310s) {
                    this.f185299e.setVisibility(8);
                    setVisibility(8);
                    setRootTipsBarBackground(false);
                    boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_chat_room_live_bar_flashing, false);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveExptConfig", "ChatRoomBarFlashingSwitch: " + zNa, null);
                    if (zNa) {
                        ((FinderLiveOnliveWidget) this.f185312u).e();
                    }
                }
            }
            setRootTipsBarBackground(false);
            return;
        }
        if (this.f185299e.getVisibility() != 0) {
            this.f185299e.setVisibility(0);
            setRootTipsBarBackground(true);
            if (z17) {
                this.f185299e.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.f34701dc));
                View view = this.f185304m;
                if (view != null) {
                    view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.f34630bc));
                }
            }
        }
        if (!this.f185310s) {
            this.f185299e.setVisibility(8);
            setVisibility(8);
            setRootTipsBarBackground(false);
            boolean zNa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_chat_room_live_bar_flashing, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveExptConfig", "ChatRoomBarFlashingSwitch: " + zNa2, null);
            if (zNa2) {
                ((FinderLiveOnliveWidget) this.f185312u).e();
            }
        }
        nx4.c cVar = this.f185305n;
        if (cVar != null) {
            cVar.w();
        }
    }

    public void setChattingContext(nx4.c cVar) {
        this.f185305n = cVar;
    }

    public void setChattingUserName(String str) {
        this.f185311t = str;
    }

    public void setInChatRoom(boolean z16) {
        this.f185310s = z16;
    }

    public void setRootTipsBarBackground(View view) {
        this.f185304m = view;
    }

    public void setRootTipsBarBackground(boolean z16) {
        View view = this.f185304m;
        if (view != null) {
            if (!z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/LiveTalkRoomTipsBar", "setRootTipsBarBackground", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/LiveTalkRoomTipsBar", "setRootTipsBarBackground", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.f185307p;
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/LiveTalkRoomTipsBar", "setRootTipsBarBackground", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/ui/LiveTalkRoomTipsBar", "setRootTipsBarBackground", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                WeImageView weImageView = this.f185308q;
                if (weImageView != null) {
                    weImageView.setVisibility(0);
                }
                View view3 = this.f185309r;
                if (view3 != null) {
                    view3.setBackgroundResource(R.drawable.b7a);
                    return;
                }
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/ui/LiveTalkRoomTipsBar", "setRootTipsBarBackground", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/LiveTalkRoomTipsBar", "setRootTipsBarBackground", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f185304m.setOnClickListener(new h9(this));
            View view4 = this.f185307p;
            if (view4 != null) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/LiveTalkRoomTipsBar", "setRootTipsBarBackground", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/ui/LiveTalkRoomTipsBar", "setRootTipsBarBackground", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            WeImageView weImageView2 = this.f185308q;
            if (weImageView2 != null) {
                weImageView2.setVisibility(4);
            }
            View view5 = this.f185309r;
            if (view5 != null) {
                view5.setBackgroundColor(0);
            }
        }
    }

    public LiveTalkRoomTipsBar(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f185306o = context;
        a();
    }
}

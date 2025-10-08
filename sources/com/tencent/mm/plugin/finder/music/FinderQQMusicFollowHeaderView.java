package com.tencent.mm.plugin.finder.music;

import ah0.v;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.finder.profile.uic.y5;
import com.tencent.mm.plugin.finder.storage.h70;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d05.z;
import dl.ik;
import f74.k8;
import gf5.vc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;
import tf2.j0;
import vj.i9;
import wq4.bb2;
import wq4.rh4;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/finder/music/FinderQQMusicFollowHeaderView;", "Landroid/widget/FrameLayout;", "Ltf2/j0;", "topicFollowHelper", "Loh5/f0;", "setTopicFollowHelper", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderQQMusicFollowHeaderView extends FrameLayout {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f114527n = 0;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f114528d;

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f114529e;

    /* renamed from: f, reason: collision with root package name */
    public String f114530f;

    /* renamed from: g, reason: collision with root package name */
    public View f114531g;

    /* renamed from: h, reason: collision with root package name */
    public FinderObject f114532h;

    /* renamed from: i, reason: collision with root package name */
    public j0 f114533i;

    /* renamed from: m, reason: collision with root package name */
    public final FinderQQMusicFollowHeaderView$musicPlayEventListener$1 f114534m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.music.FinderQQMusicFollowHeaderView$musicPlayEventListener$1] */
    public FinderQQMusicFollowHeaderView(Context context) {
        super(context);
        o.g(context, "context");
        this.f114530f = "";
        final b0 b0Var = b0.f50648d;
        this.f114534m = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.music.FinderQQMusicFollowHeaderView$musicPlayEventListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WeImageView weImageView;
                WeImageView weImageView2;
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("event :");
                ik ikVar = event.f51857g;
                sb6.append(ikVar != null ? Integer.valueOf(ikVar.f213155a) : null);
                m2.j("Finder.QQMusicFollowHeaderView", sb6.toString(), null);
                Integer numValueOf = ikVar != null ? Integer.valueOf(ikVar.f213155a) : null;
                FinderQQMusicFollowHeaderView finderQQMusicFollowHeaderView = this.f114535d;
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    String playId = finderQQMusicFollowHeaderView.f114530f;
                    o.g(playId, "playId");
                    if (((k8) ((i9) n0.c(i9.class))).hb(playId) && (weImageView2 = finderQQMusicFollowHeaderView.f114529e) != null) {
                        weImageView2.setImageResource(R.raw.icons_outlined_pause2);
                    }
                } else {
                    boolean z16 = true;
                    if (!((numValueOf != null && numValueOf.intValue() == 2) || (numValueOf != null && numValueOf.intValue() == 3)) && (numValueOf == null || numValueOf.intValue() != 4)) {
                        z16 = false;
                    }
                    if (z16 && (weImageView = finderQQMusicFollowHeaderView.f114529e) != null) {
                        weImageView.setImageResource(R.raw.icons_outlined_play2);
                    }
                }
                return false;
            }
        };
        a(context);
    }

    public final void a(Context context) {
        ad.b(context).inflate(R.layout.b7w, (ViewGroup) this, true);
        this.f114528d = (ImageView) findViewById(R.id.egn);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.f41533gb4);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new tf2.b0(this));
        } else {
            linearLayout = null;
        }
        this.f114531g = linearLayout;
        oj.o0(((TextView) findViewById(R.id.f41534gb5)).getPaint(), 0.8f);
        this.f114533i = new j0(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e7 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.music.FinderQQMusicFollowHeaderView.b():void");
    }

    public final void c(FinderObject finderObject, bb2 bb2Var) {
        String strT;
        String objectNonceId;
        if (finderObject != null) {
            strT = v.t(finderObject.getId());
            this.f114530f = strT;
        } else {
            strT = v.t(kc.c());
            this.f114530f = strT;
        }
        String str = strT;
        rh4 rh4Var = new rh4();
        rh4Var.set(0, v.t(finderObject != null ? finderObject.getId() : 0L));
        if (finderObject == null || (objectNonceId = finderObject.getObjectNonceId()) == null) {
            objectNonceId = "";
        }
        rh4Var.set(1, objectNonceId);
        rh4Var.set(2, bb2Var.getString(1));
        rh4Var.set(3, "");
        rh4Var.set(4, "");
        rh4Var.set(5, bb2Var.getString(4));
        rh4Var.set(10, Integer.valueOf(bb2Var.getInteger(9)));
        rh4Var.set(14, bb2Var.getString(2));
        rh4Var.set(16, bb2Var.getString(1));
        rh4Var.set(13, bb2Var.getString(1));
        Context context = getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((y5) zVar.a((AppCompatActivity) context).a(y5.class)).B3();
        h70 h70Var = h70.f119756a;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        h70Var.i(context2, bb2Var, str, 0, rh4Var, (96 & 32) != 0, (96 & 64) != 0 ? vc0.TingScene_FinderProfileMusic : null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        alive();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dead();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
    }

    public final void setTopicFollowHelper(j0 topicFollowHelper) {
        o.g(topicFollowHelper, "topicFollowHelper");
        this.f114533i = topicFollowHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.music.FinderQQMusicFollowHeaderView$musicPlayEventListener$1] */
    public FinderQQMusicFollowHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f114530f = "";
        final b0 b0Var = b0.f50648d;
        this.f114534m = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.music.FinderQQMusicFollowHeaderView$musicPlayEventListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WeImageView weImageView;
                WeImageView weImageView2;
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("event :");
                ik ikVar = event.f51857g;
                sb6.append(ikVar != null ? Integer.valueOf(ikVar.f213155a) : null);
                m2.j("Finder.QQMusicFollowHeaderView", sb6.toString(), null);
                Integer numValueOf = ikVar != null ? Integer.valueOf(ikVar.f213155a) : null;
                FinderQQMusicFollowHeaderView finderQQMusicFollowHeaderView = this.f114535d;
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    String playId = finderQQMusicFollowHeaderView.f114530f;
                    o.g(playId, "playId");
                    if (((k8) ((i9) n0.c(i9.class))).hb(playId) && (weImageView2 = finderQQMusicFollowHeaderView.f114529e) != null) {
                        weImageView2.setImageResource(R.raw.icons_outlined_pause2);
                    }
                } else {
                    boolean z16 = true;
                    if (!((numValueOf != null && numValueOf.intValue() == 2) || (numValueOf != null && numValueOf.intValue() == 3)) && (numValueOf == null || numValueOf.intValue() != 4)) {
                        z16 = false;
                    }
                    if (z16 && (weImageView = finderQQMusicFollowHeaderView.f114529e) != null) {
                        weImageView.setImageResource(R.raw.icons_outlined_play2);
                    }
                }
                return false;
            }
        };
        a(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.tencent.mm.plugin.finder.music.FinderQQMusicFollowHeaderView$musicPlayEventListener$1] */
    public FinderQQMusicFollowHeaderView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f114530f = "";
        final b0 b0Var = b0.f50648d;
        this.f114534m = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.music.FinderQQMusicFollowHeaderView$musicPlayEventListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WeImageView weImageView;
                WeImageView weImageView2;
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("event :");
                ik ikVar = event.f51857g;
                sb6.append(ikVar != null ? Integer.valueOf(ikVar.f213155a) : null);
                m2.j("Finder.QQMusicFollowHeaderView", sb6.toString(), null);
                Integer numValueOf = ikVar != null ? Integer.valueOf(ikVar.f213155a) : null;
                FinderQQMusicFollowHeaderView finderQQMusicFollowHeaderView = this.f114535d;
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    String playId = finderQQMusicFollowHeaderView.f114530f;
                    o.g(playId, "playId");
                    if (((k8) ((i9) n0.c(i9.class))).hb(playId) && (weImageView2 = finderQQMusicFollowHeaderView.f114529e) != null) {
                        weImageView2.setImageResource(R.raw.icons_outlined_pause2);
                    }
                } else {
                    boolean z16 = true;
                    if (!((numValueOf != null && numValueOf.intValue() == 2) || (numValueOf != null && numValueOf.intValue() == 3)) && (numValueOf == null || numValueOf.intValue() != 4)) {
                        z16 = false;
                    }
                    if (z16 && (weImageView = finderQQMusicFollowHeaderView.f114529e) != null) {
                        weImageView.setImageResource(R.raw.icons_outlined_play2);
                    }
                }
                return false;
            }
        };
        a(context);
    }
}

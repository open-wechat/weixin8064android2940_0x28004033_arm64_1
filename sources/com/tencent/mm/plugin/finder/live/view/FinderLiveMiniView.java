package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.live.core.mini.AbsLiveMiniView;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.plugin.finder.live.plugin.view.audio.FinderLiveAudioWaveRootView;
import com.tencent.mm.plugin.finder.live.view.mini.FinderMiniWindowFloatLayout;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;
import org.json.JSONException;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010\"\u001a\u00020\u0002\u00a2\u0006\u0004\b#\u0010$J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fJ\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u0002H\u0016R\u001a\u0010\u0016\u001a\u00020\u00068\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R(\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u001aR(\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u001a\u00a8\u0006%"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveMiniView;", "Lcom/tencent/mm/live/core/mini/AbsLiveMiniView;", "", "visibility", "Loh5/f0;", "setLiveFloatUpperView", "", "coverUrl", "setBgCoverUrl", "Landroid/graphics/Bitmap;", "bitmap", "setFloatBitmapCover", "Lcom/tencent/mm/plugin/finder/live/view/jc;", "callback", "setupClickListener", "newState", "setState", "getCurrentState", "e", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "value", BaseSwitches.V, "setCoverUrl", "(Ljava/lang/String;)V", "w", "setAnchorUsername", "anchorUsername", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class FinderLiveMiniView extends AbsLiveMiniView {

    /* renamed from: e, reason: from kotlin metadata */
    public final String TAG;

    /* renamed from: f */
    public int f109665f;

    /* renamed from: g */
    public final TextView f109666g;

    /* renamed from: h */
    public final View f109667h;

    /* renamed from: i */
    public final ImageView f109668i;

    /* renamed from: m */
    public final ImageView f109669m;

    /* renamed from: n */
    public final WeImageView f109670n;

    /* renamed from: o */
    public final sd2.a0 f109671o;

    /* renamed from: p */
    public final FinderMiniWindowFloatLayout f109672p;

    /* renamed from: q */
    public final LiveVoiceRoomLayoutView f109673q;

    /* renamed from: r */
    public final ViewGroup f109674r;

    /* renamed from: s */
    public boolean f109675s;

    /* renamed from: t */
    public jc f109676t;

    /* renamed from: u */
    public final kotlinx.coroutines.flow.i2 f109677u;

    /* renamed from: v */
    public String coverUrl;

    /* renamed from: w, reason: from kotlin metadata */
    public String anchorUsername;

    /* renamed from: x */
    public final View.OnClickListener f109680x;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveMiniView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public static /* synthetic */ void h(FinderLiveMiniView finderLiveMiniView, ImageView imageView, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadBackgroundImage");
        }
        if ((i16 & 1) != 0) {
            imageView = finderLiveMiniView.f109668i;
        }
        finderLiveMiniView.g(imageView);
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void j(com.tencent.mm.plugin.finder.live.view.FinderLiveMiniView r18, boolean r19, tb2.e r20, int r21, org.json.JSONObject r22, org.json.JSONObject r23, org.json.JSONObject r24, android.graphics.Point r25, int r26, java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveMiniView.j(com.tencent.mm.plugin.finder.live.view.FinderLiveMiniView, boolean, tb2.e, int, org.json.JSONObject, org.json.JSONObject, org.json.JSONObject, android.graphics.Point, int, java.lang.Object):void");
    }

    private final void setAnchorUsername(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "set anchorUsername:" + str, null);
        this.anchorUsername = str;
    }

    private final void setCoverUrl(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "set coverUrl:" + str, null);
        this.coverUrl = str;
    }

    @Override // com.tencent.mm.live.core.mini.AbsLiveMiniView
    public void a(int i16) throws Resources.NotFoundException {
        int i17 = this.f109665f;
        Pattern pattern = ah0.v.f3296a;
        this.f109665f = i17 | i16;
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "applyState applyState:" + i16 + ", state:" + this.f109665f, null);
        m();
    }

    @Override // com.tencent.mm.live.core.mini.AbsLiveMiniView
    public void b(boolean z16, boolean z17) {
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.kif);
        if (z16) {
            FinderLiveAudioWaveRootView finderLiveAudioWaveRootView = (FinderLiveAudioWaveRootView) findViewById(R.id.kig);
            finderLiveAudioWaveRootView.getTitleTxt().setText(getContext().getResources().getString(R.string.e2c));
            finderLiveAudioWaveRootView.titleTxt.setTextSize(1, 12.0f);
            int iH = is4.a.h(finderLiveAudioWaveRootView.getContext(), R.dimen.cn);
            int iH2 = is4.a.h(finderLiveAudioWaveRootView.getContext(), R.dimen.ca);
            is4.a.h(finderLiveAudioWaveRootView.getContext(), R.dimen.bl);
            float fB = is4.a.b(finderLiveAudioWaveRootView.getContext(), 2);
            finderLiveAudioWaveRootView.leftWave.setLayoutParams(new LinearLayout.LayoutParams(iH2, iH));
            finderLiveAudioWaveRootView.rightWave.setLayoutParams(new LinearLayout.LayoutParams(iH2, iH));
            finderLiveAudioWaveRootView.leftWave.setTranslationX(is4.a.b(finderLiveAudioWaveRootView.getContext(), 2));
            finderLiveAudioWaveRootView.rightWave.setTranslationX(-is4.a.b(finderLiveAudioWaveRootView.getContext(), 2));
            float f16 = iH2;
            finderLiveAudioWaveRootView.leftWave.setArcWidth(f16);
            finderLiveAudioWaveRootView.rightWave.setArcWidth(f16);
            finderLiveAudioWaveRootView.leftWave.setWaveWidth(fB);
            finderLiveAudioWaveRootView.rightWave.setWaveWidth(fB);
            finderLiveAudioWaveRootView.leftWave.setWaveStart(true, false);
            finderLiveAudioWaveRootView.rightWave.setWaveStart(true, true);
            ImageView imageView = (ImageView) findViewById(R.id.kie);
            kotlin.jvm.internal.o.d(imageView);
            g(imageView);
            frameLayout.setVisibility(0);
        } else {
            frameLayout.setVisibility(8);
        }
        if (z17) {
            ((kotlinx.coroutines.flow.g3) this.f109677u).i(Boolean.valueOf(z16));
        }
    }

    @Override // com.tencent.mm.live.core.mini.AbsLiveMiniView
    public int c() {
        return 15;
    }

    @Override // com.tencent.mm.live.core.mini.AbsLiveMiniView
    public void d() throws JSONException {
        View.OnClickListener onClickListenerA;
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        qb2.nc ncVar = qb2.nc.f334681a;
        yc2.p0.Vc(p0Var, 8, null, null, Boolean.valueOf(qb2.nc.f334691f.f354898b.f354906b == 0), qb2.nc.B, 6, null);
        jc jcVar = this.f109676t;
        if (jcVar == null || (onClickListenerA = jcVar.a()) == null) {
            return;
        }
        onClickListenerA.onClick(this);
    }

    @Override // com.tencent.mm.live.core.mini.AbsLiveMiniView
    public void e(boolean z16) throws JSONException {
        int i16 = z16 ? 1 : 2;
        qb2.nc ncVar = qb2.nc.f334681a;
        sd2.r rVar = qb2.nc.f334691f;
        sd2.t tVar = rVar.f354898b;
        if (z16) {
            if (tVar.f354911g > 0) {
                tVar.f354910f += nt0.kc.c() - tVar.f354911g;
            }
            tVar.f354911g = 0L;
        } else {
            tVar.getClass();
            tVar.f354911g = nt0.kc.c();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveMiniWindowReporter", "onPlayBtnClick resume:" + z16 + ", lastPauseTime:" + tVar.f354911g + ", totalPauseTime:" + tVar.f354910f, null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Vc((yc2.p0) mVarC, 7, null, Integer.valueOf(i16), Boolean.valueOf(rVar.f354898b.f354906b == 0), qb2.nc.B, 2, null);
    }

    @Override // com.tencent.mm.live.core.mini.AbsLiveMiniView
    public void f(int i16) throws Resources.NotFoundException {
        int i17 = this.f109665f;
        Pattern pattern = ah0.v.f3296a;
        this.f109665f = i17 & (~i16);
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "releaseState releaseState:" + i16 + ", state:" + this.f109665f, null);
        m();
    }

    public final void g(ImageView imageView) {
        String str;
        String str2 = this.coverUrl;
        if (str2 == null || str2.length() == 0) {
            b32.s1 s1VarB = b32.h.f11556a.b(this.anchorUsername);
            str = s1VarB != null ? s1VarB.field_liveCoverImg : null;
        } else {
            str = this.coverUrl;
        }
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "loadBackgroundImage backgroundUrl is empty!", null);
            return;
        }
        gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(str, f40.f119622f));
        y7 y7Var = new y7(imageView, this);
        cVarA.getClass();
        cVarA.f247285d = y7Var;
        cVarA.f();
    }

    @Override // com.tencent.mm.live.core.mini.AbsLiveMiniView
    /* renamed from: getCurrentState, reason: from getter */
    public int getF109665f() {
        return this.f109665f;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void i(boolean z16) {
        sd2.a0 a0Var = this.f109671o;
        if (a0Var.f354840s == 0) {
            sd2.b0 b0Var = (sd2.b0) ((oh5.n) a0Var.f354825d).getValue();
            if (!(b0Var.f13006a != null)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FloatLayoutRatioAdapter", "onAnchorAudioChange layout isInitialized = false", null);
                return;
            }
            int childCount = b0Var.d().getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                if (b0Var.d().getChildAt(i16) instanceof ib2.e) {
                    View childAt = b0Var.d().getChildAt(i16);
                    kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.widget.preview.FinderLiveMicCommonPreviewWidget");
                    ((ib2.e) childAt).f(z16);
                }
            }
        }
    }

    public final void k(String str, String str2, boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "setupMiniView isAnchor:" + z16, null);
        this.f109675s = z16;
        FinderMiniWindowFloatLayout finderMiniWindowFloatLayout = this.f109672p;
        if (z16) {
            finderMiniWindowFloatLayout.setVisibility(8);
        } else {
            finderMiniWindowFloatLayout.setRadius(is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8));
            finderMiniWindowFloatLayout.setVisibility(8);
        }
        LiveVoiceRoomLayoutView liveVoiceRoomLayoutView = this.f109673q;
        liveVoiceRoomLayoutView.setVisibility(8);
        ViewGroup viewGroup = this.f109674r;
        viewGroup.setVisibility(8);
        sd2.a0 a0Var = this.f109671o;
        a0Var.getClass();
        a0Var.f354845x = this;
        a0Var.f354844w = finderMiniWindowFloatLayout;
        a0Var.f354846y = liveVoiceRoomLayoutView;
        a0Var.f354847z = viewGroup;
        if (finderMiniWindowFloatLayout != null) {
            finderMiniWindowFloatLayout.setAdapter((sd2.b0) ((oh5.n) a0Var.f354825d).getValue());
        }
        if (finderMiniWindowFloatLayout != null) {
            finderMiniWindowFloatLayout.setLayoutManager(new com.tencent.mm.view.ratio.a());
        }
        ((sd2.g) ((oh5.n) a0Var.f354826e).getValue()).b(liveVoiceRoomLayoutView);
        setAnchorUsername(str);
        setCoverUrl(str2);
        this.f109668i.setImageDrawable(null);
        if (z17) {
            WeImageView weImageView = this.f109670n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(weImageView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView", "setupMiniView", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(weImageView, "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView", "setupMiniView", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (z16) {
            return;
        }
        WeImageView weImageView2 = this.f109670n;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(weImageView2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView", "setupMiniView", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        weImageView2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(weImageView2, "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView", "setupMiniView", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f109670n.setOnClickListener(this.f109680x);
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new c8(this, null), 3, null);
    }

    public final void l(boolean z16) {
        ImageView imageView = this.f109668i;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(imageView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView", "switchStateViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(imageView, "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView", "switchStateViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view = this.f109667h;
        int i17 = z16 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView", "switchStateViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView", "switchStateViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f109670n.setOnClickListener(z16 ? null : this.f109680x);
    }

    public final void m() throws Resources.NotFoundException {
        tb2.e eVar;
        int i16;
        boolean zY = ah0.v.y(this.f109665f, 4);
        ImageView imageView = this.f109669m;
        TextView textView = this.f109666g;
        if (zY) {
            com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "showFinishView", null);
            setLiveFloatUpperView(0);
            textView.setText(getContext().getResources().getString(R.string.gdy));
            l(true);
            h(this, null, 1, null);
            imageView.setVisibility(0);
            int childCount = getChildCount();
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = getChildAt(i17);
                if (!(childAt.getId() != R.id.fb9)) {
                    childAt = null;
                }
                if (childAt != null) {
                    childAt.getVisibility();
                }
            }
            setContentDescription(getContext().getResources().getString(R.string.jpa));
            sendAccessibilityEvent(128);
            if (!this.f109675s || (eVar = qb2.nc.E) == null) {
                return;
            }
            com.tencent.mm.plugin.finder.assist.z8 z8Var = com.tencent.mm.plugin.finder.assist.z8.f97262a;
            if (com.tencent.mm.plugin.finder.assist.z8.f97263b <= 0 || (i16 = com.tencent.mm.plugin.finder.assist.z8.f97269h) != 0) {
                return;
            }
            com.tencent.mm.plugin.finder.assist.z8.f97269h = i16 + 1;
            z8Var.b(eVar, com.tencent.mm.plugin.finder.assist.z8.f97267f > 0 ? 1 : 0, 0, "anchorEndInMiniView", "0-vBitrate:" + sh0.w.f356156c);
            return;
        }
        if (ah0.v.y(this.f109665f, 2)) {
            textView.setText(getContext().getResources().getString(R.string.gdz));
            l(true);
            imageView.setVisibility(8);
            h(this, null, 1, null);
            setContentDescription(getContext().getResources().getString(R.string.jpd));
            return;
        }
        if (ah0.v.y(this.f109665f, 1)) {
            textView.setText(getContext().getResources().getString(R.string.gdv));
            l(true);
            imageView.setVisibility(0);
            h(this, null, 1, null);
            setContentDescription(getContext().getResources().getString(R.string.jpc));
            sendAccessibilityEvent(128);
            return;
        }
        if (!ah0.v.y(this.f109665f, 8)) {
            l(false);
            setContentDescription(getContext().getResources().getString(R.string.jp_));
            return;
        }
        String string = getContext().getResources().getString(R.string.gdx);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = getContext().getResources().getString(R.string.jpb);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        l(true);
        imageView.setVisibility(8);
        textView.setText(string);
        h(this, null, 1, null);
        setContentDescription(string2);
        sendAccessibilityEvent(128);
    }

    @Override // com.tencent.mm.live.core.mini.AbsLiveMiniView
    public void setBgCoverUrl(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "setCoverUrl:" + str, null);
        setCoverUrl(str);
    }

    @Override // com.tencent.mm.live.core.mini.AbsLiveMiniView
    public void setFloatBitmapCover(Bitmap bitmap) {
        if (bitmap != null) {
            ah0.v.V(new a8(this, bitmap));
        }
    }

    @Override // com.tencent.mm.live.core.mini.AbsLiveMiniView
    public void setLiveFloatUpperView(int i16) {
        View viewFindViewById = findViewById(R.id.fb9);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView", "setLiveFloatUpperView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/view/FinderLiveMiniView", "setLiveFloatUpperView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.live.core.mini.AbsLiveMiniView
    public void setState(int i16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j(this.TAG, "setState newState:" + i16 + ", state:" + this.f109665f, null);
        this.f109665f = i16;
        m();
    }

    public final void setupClickListener(jc callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f109676t = callback;
        setOnClickListener(callback.b());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveMiniView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.TAG = "FinderLiveMiniView";
        this.f109671o = new sd2.a0(context, 0, 2, null);
        this.f109677u = kotlinx.coroutines.flow.h3.a(Boolean.FALSE);
        this.coverUrl = "";
        this.anchorUsername = "";
        View.inflate(context, R.layout.avk, this);
        setBackgroundColor(-16777216);
        View viewFindViewById = findViewById(R.id.fbo);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109672p = (FinderMiniWindowFloatLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.qrr);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f109673q = (LiveVoiceRoomLayoutView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.rt3);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109674r = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.fbc);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f109666g = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.fb_);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f109667h = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.fbb);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById6;
        this.f109668i = imageView;
        View viewFindViewById7 = findViewById(R.id.fba);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f109669m = (ImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.qu0);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f109670n = (WeImageView) viewFindViewById8;
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(new qi0.p(is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8)));
        l(false);
        setContentDescription(context.getResources().getString(R.string.jp_));
        this.f109680x = new v7(this, context);
    }

    public /* synthetic */ FinderLiveMiniView(Context context, AttributeSet attributeSet, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }
}

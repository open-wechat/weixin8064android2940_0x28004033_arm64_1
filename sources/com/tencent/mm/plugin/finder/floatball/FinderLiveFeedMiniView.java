package com.tencent.mm.plugin.finder.floatball;

import ah0.v;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import b32.h;
import b32.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import ij0.e;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l52.g0;
import l52.h0;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import oh5.n;
import pp2.f5;
import qi0.p;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0004\b\u001e\u0010\u001fB#\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010 \u001a\u00020\u0002\u00a2\u0006\u0004\b\u001e\u0010!J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0002J\u0006\u0010\u000e\u001a\u00020\u0002J\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010\u0011\u001a\u00020\u0001R(\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniView;", "Landroid/widget/FrameLayout;", "", "visibility", "Loh5/f0;", "setLiveFloatUpperView", "", "coverUrl", "setBgCoverUrl", "Landroid/graphics/Bitmap;", "bitmap", "setFloatBitmapCover", "newState", "setState", "getCurrentState", "Lcom/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniPlayerProxy;", "getPlayerView", "getMiniLayoutVideoContainer", "value", "o", "Ljava/lang/String;", "setCoverUrl", "(Ljava/lang/String;)V", "p", "setAnchorUsername", "anchorUsername", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveFeedMiniView extends FrameLayout {

    /* renamed from: d */
    public final FrameLayout f105483d;

    /* renamed from: e */
    public FinderLiveFeedMiniPlayerProxy f105484e;

    /* renamed from: f */
    public ViewGroup f105485f;

    /* renamed from: g */
    public int f105486g;

    /* renamed from: h */
    public final TextView f105487h;

    /* renamed from: i */
    public final View f105488i;

    /* renamed from: m */
    public final ImageView f105489m;

    /* renamed from: n */
    public final ImageView f105490n;

    /* renamed from: o, reason: from kotlin metadata */
    public String coverUrl;

    /* renamed from: p, reason: from kotlin metadata */
    public String anchorUsername;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedMiniView(Context context) {
        super(context);
        o.g(context, "context");
        this.coverUrl = "";
        this.anchorUsername = "";
        View.inflate(getContext(), R.layout.e4h, this);
        setBackgroundColor(-16777216);
        p pVar = new p(a.b(a3.f181960a, 8));
        View viewFindViewById = findViewById(R.id.t17);
        o.f(viewFindViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        this.f105483d = frameLayout;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(pVar);
        View viewFindViewById2 = findViewById(R.id.fbc);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f105487h = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.fb_);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f105488i = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.fbb);
        o.f(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.f105489m = imageView;
        View viewFindViewById5 = findViewById(R.id.fba);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f105490n = (ImageView) viewFindViewById5;
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(pVar);
        a();
    }

    private final void setAnchorUsername(String str) {
        m2.j("FinderLiveFeedMiniView", "set anchorUsername:" + str, null);
        this.anchorUsername = str;
    }

    private final void setCoverUrl(String str) {
        m2.j("FinderLiveFeedMiniView", "set coverUrl:" + str, null);
        this.coverUrl = str;
    }

    private final void setLiveFloatUpperView(int i16) {
        View viewFindViewById = findViewById(R.id.szk);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniView", "setLiveFloatUpperView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniView", "setLiveFloatUpperView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void a() {
        c(false);
        this.f105489m.setImageDrawable(null);
        this.f105487h.setText((CharSequence) null);
        setContentDescription(getContext().getResources().getString(R.string.jp_));
    }

    public final void b(String str, String str2) {
        m2.j("FinderLiveFeedMiniView", "setupMiniView", null);
        setAnchorUsername(str);
        setCoverUrl(str2);
        a();
    }

    public final void c(boolean z16) {
        ImageView imageView = this.f105489m;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(imageView, arrayList.toArray(), "com/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniView", "switchStateViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(imageView, "com/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniView", "switchStateViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view = this.f105488i;
        int i17 = z16 ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniView", "switchStateViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniView", "switchStateViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (z16) {
            return;
        }
        ImageView imageView2 = this.f105490n;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(imageView2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniView", "switchStateViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(imageView2, "com/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniView", "switchStateViewVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* renamed from: getCurrentState, reason: from getter */
    public final int getF105486g() {
        return this.f105486g;
    }

    /* renamed from: getMiniLayoutVideoContainer, reason: from getter */
    public final FrameLayout getF105483d() {
        return this.f105483d;
    }

    /* renamed from: getPlayerView, reason: from getter */
    public final FinderLiveFeedMiniPlayerProxy getF105484e() {
        return this.f105484e;
    }

    public final void setBgCoverUrl(String str) {
        m2.j("FinderLiveFeedMiniView", "setCoverUrl:" + str, null);
        setCoverUrl(str);
    }

    public final void setFloatBitmapCover(Bitmap bitmap) {
        if (bitmap != null) {
            v.V(new h0(this, bitmap));
        }
    }

    public final void setState(int i16) {
        String str;
        m2.j("FinderLiveFeedMiniView", "setState newState:" + i16 + ", state:" + this.f105486g, null);
        this.f105486g = i16;
        if (!v.y(i16, 4)) {
            if (v.y(this.f105486g, 2)) {
                return;
            }
            v.y(this.f105486g, 1);
            return;
        }
        m2.j("FinderLiveFeedMiniView", "showFinishView", null);
        setLiveFloatUpperView(0);
        this.f105487h.setText(getContext().getResources().getString(R.string.gdy));
        c(true);
        String str2 = this.coverUrl;
        if (str2 == null || str2.length() == 0) {
            s1 s1VarB = h.f11556a.b(this.anchorUsername);
            str = s1VarB != null ? s1VarB.field_liveCoverImg : null;
        } else {
            str = this.coverUrl;
        }
        if (str == null || str.length() == 0) {
            m2.j("FinderLiveFeedMiniView", "loadBackgroundImage backgroundUrl is empty!", null);
        } else {
            gj0.c cVarA = new m1((e) ((n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(str, f40.f119622f));
            cVarA.f247285d = new g0(this.f105489m, this);
            cVarA.f();
        }
        this.f105490n.setVisibility(0);
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (!(childAt.getId() != R.id.szk)) {
                childAt = null;
            }
            if (childAt != null) {
                childAt.getVisibility();
            }
        }
        setContentDescription(getContext().getResources().getString(R.string.jpa));
        sendAccessibilityEvent(128);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedMiniView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.coverUrl = "";
        this.anchorUsername = "";
        View.inflate(getContext(), R.layout.e4h, this);
        setBackgroundColor(-16777216);
        p pVar = new p(a.b(a3.f181960a, 8));
        View viewFindViewById = findViewById(R.id.t17);
        o.f(viewFindViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        this.f105483d = frameLayout;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(pVar);
        View viewFindViewById2 = findViewById(R.id.fbc);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f105487h = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.fb_);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f105488i = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.fbb);
        o.f(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.f105489m = imageView;
        View viewFindViewById5 = findViewById(R.id.fba);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f105490n = (ImageView) viewFindViewById5;
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(pVar);
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedMiniView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.coverUrl = "";
        this.anchorUsername = "";
        View.inflate(getContext(), R.layout.e4h, this);
        setBackgroundColor(-16777216);
        p pVar = new p(a.b(a3.f181960a, 8));
        View viewFindViewById = findViewById(R.id.t17);
        o.f(viewFindViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        this.f105483d = frameLayout;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(pVar);
        View viewFindViewById2 = findViewById(R.id.fbc);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f105487h = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.fb_);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f105488i = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.fbb);
        o.f(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.f105489m = imageView;
        View viewFindViewById5 = findViewById(R.id.fba);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f105490n = (ImageView) viewFindViewById5;
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(pVar);
        a();
    }
}

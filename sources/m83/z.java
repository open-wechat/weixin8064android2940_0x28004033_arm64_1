package m83;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderTextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2helper;

/* loaded from: classes13.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f303549a;

    /* renamed from: b, reason: collision with root package name */
    public final b f303550b;

    /* renamed from: c, reason: collision with root package name */
    public final VoIPRenderTextureView f303551c;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f303552d;

    /* renamed from: e, reason: collision with root package name */
    public int f303553e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f303554f;

    /* renamed from: g, reason: collision with root package name */
    public String f303555g;

    /* renamed from: h, reason: collision with root package name */
    public String f303556h;

    /* renamed from: i, reason: collision with root package name */
    public Long f303557i;

    /* renamed from: j, reason: collision with root package name */
    public final Context f303558j;

    /* renamed from: k, reason: collision with root package name */
    public final ImageView f303559k;

    /* renamed from: l, reason: collision with root package name */
    public final View f303560l;

    /* renamed from: m, reason: collision with root package name */
    public final RelativeLayout f303561m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f303562n;

    public z(RelativeLayout rootView, b statusManager) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(statusManager, "statusManager");
        this.f303549a = rootView;
        this.f303550b = statusManager;
        Context context = rootView.getContext();
        this.f303558j = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c3k, rootView);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
        this.f303561m = relativeLayout;
        this.f303551c = (VoIPRenderTextureView) relativeLayout.findViewById(R.id.jx7);
        Paint paint = new Paint();
        this.f303554f = paint;
        paint.setColor(-16777216);
        paint.setFilterBitmap(true);
        paint.setTextSize(40.0f);
        this.f303552d = (ImageView) relativeLayout.findViewById(R.id.a9z);
        this.f303559k = (ImageView) relativeLayout.findViewById(R.id.p5h);
        this.f303560l = relativeLayout.findViewById(R.id.p5i);
    }

    public final void a(int i16) {
        RelativeLayout relativeLayout;
        String str;
        b bVar = this.f303550b;
        if (bVar.a() != 0 || (relativeLayout = this.f303561m) == null) {
            return;
        }
        if (i16 != 180) {
            RelativeLayout relativeLayout2 = this.f303549a;
            View view = this.f303560l;
            if (i16 == 0) {
                ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.removeRule(21);
                layoutParams2.removeRule(20);
                layoutParams2.removeRule(10);
                layoutParams2.removeRule(12);
                layoutParams2.addRule(10, -1);
                layoutParams2.addRule(21, -1);
                relativeLayout.setLayoutParams(layoutParams2);
                relativeLayout.requestLayout();
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                    layoutParams4.removeRule(21);
                    layoutParams4.removeRule(20);
                    layoutParams4.removeRule(10);
                    layoutParams4.removeRule(12);
                    layoutParams4.addRule(12, -1);
                    layoutParams4.addRule(21, -1);
                    layoutParams4.setMarginEnd(k83.i1.f287431c / 2);
                    view.setLayoutParams(layoutParams4);
                    view.requestLayout();
                }
                if (bVar.a() == 0) {
                    ViewGroup.LayoutParams layoutParams5 = relativeLayout2.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
                    layoutParams6.removeRule(21);
                    layoutParams6.removeRule(20);
                    layoutParams6.removeRule(10);
                    layoutParams6.removeRule(12);
                    layoutParams6.addRule(21, -1);
                    layoutParams6.addRule(10, -1);
                    layoutParams6.bottomMargin = 0;
                    layoutParams6.setMarginEnd(k83.i1.f287434f);
                    relativeLayout2.setLayoutParams(layoutParams6);
                    relativeLayout2.requestLayout();
                }
            } else if (i16 == 90) {
                ViewGroup.LayoutParams layoutParams7 = relativeLayout.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams7, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
                layoutParams8.removeRule(21);
                layoutParams8.removeRule(20);
                layoutParams8.removeRule(10);
                layoutParams8.removeRule(12);
                layoutParams8.addRule(20, -1);
                layoutParams8.addRule(10, -1);
                relativeLayout.setLayoutParams(layoutParams8);
                relativeLayout.requestLayout();
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams9 = view.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams9, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) layoutParams9;
                    layoutParams10.removeRule(21);
                    layoutParams10.removeRule(20);
                    layoutParams10.removeRule(10);
                    layoutParams10.removeRule(12);
                    layoutParams10.addRule(10, -1);
                    layoutParams10.addRule(21, -1);
                    layoutParams10.setMarginEnd(k83.i1.f287431c / 2);
                    view.setLayoutParams(layoutParams10);
                    view.requestLayout();
                }
                if (bVar.a() == 0) {
                    ViewGroup.LayoutParams layoutParams11 = relativeLayout2.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams11, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams12 = (RelativeLayout.LayoutParams) layoutParams11;
                    layoutParams12.removeRule(21);
                    layoutParams12.removeRule(20);
                    layoutParams12.removeRule(10);
                    layoutParams12.removeRule(12);
                    layoutParams12.setMarginStart(k83.i1.f287434f);
                    layoutParams12.bottomMargin = 0;
                    layoutParams12.addRule(20, -1);
                    layoutParams12.addRule(10, -1);
                    relativeLayout2.setLayoutParams(layoutParams12);
                    relativeLayout2.requestLayout();
                }
            } else if (i16 == 270) {
                ViewGroup.LayoutParams layoutParams13 = relativeLayout.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams13, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams14 = (RelativeLayout.LayoutParams) layoutParams13;
                layoutParams14.removeRule(21);
                layoutParams14.removeRule(20);
                layoutParams14.removeRule(10);
                layoutParams14.removeRule(12);
                layoutParams14.addRule(21, -1);
                layoutParams14.addRule(12, -1);
                relativeLayout.setLayoutParams(layoutParams14);
                relativeLayout.requestLayout();
                if (bVar.a() == 0) {
                    ViewGroup.LayoutParams layoutParams15 = relativeLayout2.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams15, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams16 = (RelativeLayout.LayoutParams) layoutParams15;
                    layoutParams16.removeRule(21);
                    layoutParams16.removeRule(20);
                    layoutParams16.removeRule(10);
                    layoutParams16.removeRule(12);
                    layoutParams16.bottomMargin = k83.i1.f287442n;
                    layoutParams16.addRule(21, -1);
                    layoutParams16.addRule(12, -1);
                    relativeLayout2.setLayoutParams(layoutParams16);
                    relativeLayout2.requestLayout();
                }
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams17 = view.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams17, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams18 = (RelativeLayout.LayoutParams) layoutParams17;
                    layoutParams18.removeRule(21);
                    layoutParams18.removeRule(20);
                    layoutParams18.removeRule(10);
                    layoutParams18.removeRule(12);
                    layoutParams18.addRule(12, -1);
                    layoutParams18.addRule(20, -1);
                    layoutParams18.setMarginStart(k83.i1.f287431c / 2);
                    view.setLayoutParams(layoutParams18);
                    view.requestLayout();
                }
            }
        }
        if (this.f303553e != 1 && (str = this.f303555g) != null) {
            d(str);
        }
        if (i16 != 180) {
            ImageView imageView = this.f303552d;
            if (imageView != null) {
                imageView.setRotation(v2helper.VOIP_ENC_HEIGHT_LV1 - i16);
            }
            ImageView imageView2 = this.f303559k;
            if (imageView2 == null) {
                return;
            }
            imageView2.setRotation(v2helper.VOIP_ENC_HEIGHT_LV1 - i16);
        }
    }

    public final boolean b(String str) {
        Long lValueOf;
        m2.j("MicroMsg.ScreenProjectAvatarCellLayout", "changeRenderAnimation %s ", str);
        if (kotlin.jvm.internal.o.b(this.f303556h, str) || this.f303551c == null || this.f303553e == 0) {
            return false;
        }
        if (str == null) {
            lValueOf = null;
        } else {
            boolean z16 = x8.f182599a;
            lValueOf = Long.valueOf(SystemClock.elapsedRealtime());
        }
        this.f303557i = lValueOf;
        this.f303555g = str;
        this.f303556h = str;
        this.f303562n = true;
        ((rd5.t0) rd5.t0.f344539d).B(new s(this, str));
        this.f303553e = 0;
        return true;
    }

    public final boolean c(String str, Bitmap bitmap, int i16, int i17, int i18) {
        Long lValueOf;
        m2.j("MicroMsg.ScreenProjectAvatarCellLayout", "changeRenderAnimation %s and target is %s", str, Integer.valueOf(i18));
        if (kotlin.jvm.internal.o.b(this.f303556h, str) || this.f303551c == null || this.f303553e == 1) {
            return false;
        }
        if (str == null) {
            lValueOf = null;
        } else {
            boolean z16 = x8.f182599a;
            lValueOf = Long.valueOf(SystemClock.elapsedRealtime());
        }
        this.f303557i = lValueOf;
        this.f303555g = str;
        this.f303556h = str;
        this.f303562n = true;
        ((rd5.t0) rd5.t0.f344539d).B(new v(this, bitmap, i16, i17, str));
        return true;
    }

    public final synchronized boolean d(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        if (this.f303551c == null) {
            m2.e("MicroMsg.ScreenProjectAvatarCellLayout", "drawAvatar view is null", null);
            return false;
        }
        if (this.f303562n) {
            m2.e("MicroMsg.ScreenProjectAvatarCellLayout", "renderVideoBitmap img false cause isDoingAnimationChange", null);
            return false;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).fa(this.f303552d, userName);
        if (!b(userName)) {
            ImageView imageView = this.f303552d;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            VoIPRenderTextureView voIPRenderTextureView = this.f303551c;
            if (voIPRenderTextureView != null) {
                voIPRenderTextureView.setVisibility(8);
            }
            ((rd5.t0) rd5.t0.f344539d).B(new w(this, userName));
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce A[Catch: Exception -> 0x00d2, all -> 0x00f3, TRY_LEAVE, TryCatch #2 {Exception -> 0x00d2, blocks: (B:44:0x00ca, B:46:0x00ce), top: B:61:0x00ca, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void e(android.graphics.Bitmap r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m83.z.e(android.graphics.Bitmap, int, int, int):void");
    }

    public final void f() {
        b bVar = this.f303550b;
        if (bVar.f() == 90 || bVar.f() == 270) {
            int i16 = k83.i1.f287444p;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i16, i16);
            if (bVar.b()) {
                layoutParams.setMarginEnd(k83.i1.f287442n);
            } else {
                layoutParams.setMarginEnd(k83.i1.f287434f);
            }
            layoutParams.addRule(21);
            this.f303549a.setLayoutParams(layoutParams);
        }
    }
}

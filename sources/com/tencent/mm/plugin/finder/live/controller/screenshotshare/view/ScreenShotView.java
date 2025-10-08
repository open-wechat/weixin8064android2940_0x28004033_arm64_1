package com.tencent.mm.plugin.finder.live.controller.screenshotshare.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.sj;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00028BX\u0082\u0004\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028BX\u0082\u0004\u00a2\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\"\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/controller/screenshotshare/view/ScreenShotView;", "Landroid/widget/RelativeLayout;", "", "d", "I", "getScreenWidth", "()I", "screenWidth", "e", "getScreenHeight", "screenHeight", "", "w", "Z", "isLandscape", "()Z", "setLandscape", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ScreenShotView extends RelativeLayout {

    /* renamed from: d, reason: from kotlin metadata */
    public final int screenWidth;

    /* renamed from: e, reason: from kotlin metadata */
    public final int screenHeight;

    /* renamed from: f */
    public final View f105731f;

    /* renamed from: g */
    public final ImageView f105732g;

    /* renamed from: h */
    public final ImageView f105733h;

    /* renamed from: i */
    public final ImageView f105734i;

    /* renamed from: m */
    public final ImageView f105735m;

    /* renamed from: n */
    public final ImageView f105736n;

    /* renamed from: o */
    public final ImageView f105737o;

    /* renamed from: p */
    public final ImageView f105738p;

    /* renamed from: q */
    public final TextView f105739q;

    /* renamed from: r */
    public final TextView f105740r;

    /* renamed from: s */
    public final ImageView f105741s;

    /* renamed from: t */
    public final ImageView f105742t;

    /* renamed from: u */
    public final RelativeLayout f105743u;

    /* renamed from: v */
    public final LinearLayout f105744v;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean isLandscape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenShotView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        j8 j8Var = j8.f96799a;
        this.screenWidth = j8Var.c();
        this.screenHeight = j8Var.a();
        View viewInflate = View.inflate(getContext(), R.layout.ayt, this);
        View viewFindViewById = viewInflate.findViewById(R.id.m7y);
        o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(R.id.m6d);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f105731f = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.hmv);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f105733h = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.hn4);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f105734i = (ImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.hni);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f105732g = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.hlc);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f105735m = (ImageView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.hnu);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f105736n = (ImageView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.hns);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f105737o = (ImageView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.hod);
        o.f(viewFindViewById9, "findViewById(...)");
        this.f105738p = (ImageView) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.ooe);
        TextView textView = (TextView) viewFindViewById10;
        o.d(textView);
        sj.a(textView);
        o.f(viewFindViewById10, "also(...)");
        this.f105739q = (TextView) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R.id.om7);
        o.f(viewFindViewById11, "findViewById(...)");
        this.f105740r = (TextView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R.id.hn9);
        o.f(viewFindViewById12, "findViewById(...)");
        this.f105741s = (ImageView) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R.id.hkc);
        o.f(viewFindViewById13, "findViewById(...)");
        this.f105742t = (ImageView) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R.id.ath);
        o.f(viewFindViewById14, "findViewById(...)");
        this.f105743u = (RelativeLayout) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R.id.mfz);
        o.f(viewFindViewById15, "findViewById(...)");
        this.f105744v = (LinearLayout) viewFindViewById15;
    }

    private final int getScreenHeight() {
        if (!oj.Q()) {
            return this.screenHeight;
        }
        Context context = a3.f181960a;
        return lk.a(context, context.getResources().getConfiguration().screenHeightDp);
    }

    private final int getScreenWidth() {
        if (!oj.Q()) {
            return this.screenWidth;
        }
        Context context = a3.f181960a;
        return lk.a(context, context.getResources().getConfiguration().screenWidthDp);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p72.a
            if (r0 == 0) goto L13
            r0 = r6
            p72.a r0 = (p72.a) r0
            int r1 = r0.f325585f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f325585f = r1
            goto L18
        L13:
            p72.a r0 = new p72.a
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f325583d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f325585f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293216c
            p72.b r2 = new p72.b
            r4 = 0
            r2.<init>(r5, r4)
            r0.f325585f = r3
            java.lang.Object r6 = kotlinx.coroutines.l.g(r6, r2, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ScreenShotView.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:309:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x06f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(android.graphics.Bitmap r19, android.graphics.Bitmap r20, android.graphics.Bitmap r21, wq4.cn1 r22, boolean r23, boolean r24, kotlin.coroutines.Continuation r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1808
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ScreenShotView.b(android.graphics.Bitmap, android.graphics.Bitmap, android.graphics.Bitmap, wq4.cn1, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setLandscape(boolean z16) {
        this.isLandscape = z16;
    }
}

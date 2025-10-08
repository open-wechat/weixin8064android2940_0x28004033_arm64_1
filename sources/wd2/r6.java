package wd2;

import androidx.fragment.app.Fragment;
import com.tencent.mm.autogen.events.FinderLiveSquareStatusEvent;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes3.dex */
public final class r6 extends UIComponent {

    /* renamed from: m, reason: collision with root package name */
    public static long f391061m;

    /* renamed from: n, reason: collision with root package name */
    public static boolean f391062n;

    /* renamed from: o, reason: collision with root package name */
    public static boolean f391063o;

    /* renamed from: d, reason: collision with root package name */
    public qb2.k4 f391064d;

    /* renamed from: e, reason: collision with root package name */
    public int f391065e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f391066f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f391067g;

    /* renamed from: h, reason: collision with root package name */
    public int f391068h;

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f391069i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f391065e = -1;
        this.f391069i = new q6(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.r6.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        if (this.f391066f) {
            FinderLiveSquareStatusEvent finderLiveSquareStatusEvent = new FinderLiveSquareStatusEvent();
            finderLiveSquareStatusEvent.f51639g.f214568a = 2L;
            finderLiveSquareStatusEvent.e();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPreDestroyed() {
        super.onPreDestroyed();
        ah0.v.B(this.f391069i);
        if (this.f391067g) {
            ((rh2.g) ((fc5.f) bv4.n0.c(fc5.f.class))).ga();
        }
        if (this.f391066f) {
            FinderLiveSquareStatusEvent finderLiveSquareStatusEvent = new FinderLiveSquareStatusEvent();
            finderLiveSquareStatusEvent.f51639g.f214568a = 1L;
            finderLiveSquareStatusEvent.e();
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWatchCountDownUIC", "onDestroy isEnableRecom: " + this.f391067g + " isFromRed: 4isFromRed", null);
    }
}

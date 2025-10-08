package p62;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.MMPAGView;
import x52.nl;

/* loaded from: classes3.dex */
public final class a0 implements v {

    /* renamed from: d, reason: collision with root package name */
    public final View f324601d;

    /* renamed from: e, reason: collision with root package name */
    public final MMActivity f324602e;

    /* renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f324603f;

    /* renamed from: g, reason: collision with root package name */
    public kotlinx.coroutines.q2 f324604g;

    /* renamed from: h, reason: collision with root package name */
    public final FrameLayout f324605h;

    /* renamed from: i, reason: collision with root package name */
    public MMPAGView f324606i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f324607m;

    public a0(View root, MMActivity activity, u uVar) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f324601d = root;
        this.f324602e = activity;
        this.f324603f = kotlinx.coroutines.y0.b();
        FrameLayout frameLayout = (FrameLayout) root.findViewById(R.id.e__);
        this.f324605h = frameLayout;
        this.f324607m = (ImageView) root.findViewById(R.id.f41861hn2);
        if (this.f324606i == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftPagViewCallback", "#initSmallAnim create smallAnim!", null);
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            Context context = root.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            MMPAGView mMPAGView = new MMPAGView(context);
            this.f324606i = mMPAGView;
            s65.k2 k2Var = s65.k2.f352543a;
            s65.i2[] i2VarArr = s65.i2.f352507d;
            mMPAGView.o(nl.f420402a.a(s65.x5.f352693q1));
            MMPAGView mMPAGView2 = this.f324606i;
            if (mMPAGView2 != null) {
                mMPAGView2.setScaleMode(1);
            }
            if (frameLayout != null) {
                frameLayout.addView(this.f324606i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(java.lang.String r11, p62.a0 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p62.a0.a(java.lang.String, p62.a0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f324602e;
    }
}

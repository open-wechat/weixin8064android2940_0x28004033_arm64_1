package a25;

import android.content.Context;
import com.tencent.mm.plugin.media.view.gesture.XGestureInterceptorView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.base.MMViewPager;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a */
    public final MMViewPager f831a;

    /* renamed from: b */
    public final XGestureInterceptorView f832b;

    /* renamed from: c */
    public q f833c;

    /* renamed from: d */
    public boolean f834d;

    public i(MMViewPager viewPager, XGestureInterceptorView interceptorView) {
        kotlin.jvm.internal.o.g(viewPager, "viewPager");
        kotlin.jvm.internal.o.g(interceptorView, "interceptorView");
        this.f831a = viewPager;
        this.f832b = interceptorView;
        interceptorView.a();
    }

    public final void a(int i16) {
        q qVar = this.f833c;
        o oVarA = qVar != null ? qVar.a(i16) : null;
        MMViewPager mMViewPager = this.f831a;
        if (oVarA == null) {
            m2.j("MediaGallery.ChatXGestureAdapter", "ChatXGestureAdapter disabled in position " + mMViewPager.getCurrentItem(), null);
            b(false);
            return;
        }
        m2.j("MediaGallery.ChatXGestureAdapter", "ChatXGestureAdapter enable in position " + mMViewPager.getCurrentItem(), null);
        b(true);
        XGestureInterceptorView xGestureInterceptorView = this.f832b;
        Iterator it = ((ArrayList) xGestureInterceptorView.f139825g.f277343a).iterator();
        while (it.hasNext()) {
            ((k53.e) it.next()).e();
        }
        j53.b bVarK = oVarA.k();
        e eVar = oVarA.f843m;
        m2.j("MediaGallery.ChatXGestureAdapter", "onPageSelected gesture: " + mMViewPager.getCurrentItem() + ' ' + bVarK, null);
        h hVar = new h(this, eVar);
        xGestureInterceptorView.f139822d = bVarK;
        xGestureInterceptorView.f139823e = hVar;
        j53.m mVar = xGestureInterceptorView.f139825g;
        mVar.f277345c = bVarK;
        mVar.f277346d = hVar;
        String str = z.f182616a;
    }

    public final void b(boolean z16) {
        XGestureInterceptorView xGestureInterceptorView = this.f832b;
        if (z16) {
            xGestureInterceptorView.setVisibility(0);
        } else {
            xGestureInterceptorView.setVisibility(8);
        }
        m2.j("MediaGallery.ChatXGestureAdapter", "ChatXGestureAdapter setEnabled enable: " + z16, null);
    }

    public final void c(boolean z16) {
        this.f834d = z16;
        XGestureInterceptorView xGestureInterceptorView = this.f832b;
        if (!z16) {
            xGestureInterceptorView.a();
            return;
        }
        Context context = xGestureInterceptorView.getContext();
        j53.m mVar = new j53.m();
        kotlin.jvm.internal.o.d(context);
        mVar.a(new k53.n(context));
        mVar.a(new k53.k(context));
        mVar.a(new k(context));
        xGestureInterceptorView.setupCoordinator(mVar);
    }
}

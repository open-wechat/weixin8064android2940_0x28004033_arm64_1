package k43;

import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.view.gesture.XGestureInterceptorView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;
import com.tencent.mm.xcompat.recyclerview.widget.g1;
import com.tencent.mm.xcompat.recyclerview.widget.y1;
import com.tencent.mm.xcompat.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class y extends l implements o43.a, h53.e {

    /* renamed from: d, reason: collision with root package name */
    public ViewPager2 f286279d;

    /* renamed from: e, reason: collision with root package name */
    public final l43.s f286280e;

    /* renamed from: f, reason: collision with root package name */
    public XGestureInterceptorView f286281f;

    /* renamed from: g, reason: collision with root package name */
    public final h53.r f286282g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f286280e = new l43.s();
        this.f286282g = new h53.r(this);
    }

    @Override // k43.l
    public int I3() {
        return R.layout.e_7;
    }

    public final l43.l K3(int i16) {
        ViewPager2 viewPager2 = this.f286279d;
        if (viewPager2 == null) {
            return null;
        }
        View childAt = viewPager2.getChildAt(0);
        kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.xcompat.recyclerview.widget.RecyclerView");
        Object objH = ((RecyclerView) childAt).H(i16);
        if (objH == null) {
            return null;
        }
        l43.l lVar = objH instanceof l43.l ? (l43.l) objH : null;
        if (lVar == null) {
            return null;
        }
        return lVar;
    }

    public void L3(int i16) {
        g1 layoutManager;
        m2.j("MediaGallery.PreviewComponent", "onAnchor position:" + i16, null);
        ViewPager2 viewPager2 = this.f286279d;
        KeyEvent.Callback childAt = viewPager2 != null ? viewPager2.getChildAt(0) : null;
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(layoutManager, arrayList.toArray(), "com/tencent/mm/plugin/media/PreviewComponent", "onAnchor", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        layoutManager.y(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(layoutManager, "com/tencent/mm/plugin/media/PreviewComponent", "onAnchor", "(I)V", "Undefined", "scrollToPosition", "(I)V");
    }

    public void M3(l43.i newData, boolean z16) {
        kotlin.jvm.internal.o.g(newData, "newData");
        l43.s sVar = this.f286280e;
        sVar.getClass();
        sVar.f295714c = newData;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        sVar.f201266a.a();
    }

    public void N3(String enterId) {
        kotlin.jvm.internal.o.g(enterId, "enterId");
        l43.s sVar = this.f286280e;
        sVar.getClass();
        sVar.f295715d = enterId;
        m2.j("MediaGallery.PreviewComponent", "onEnter enterId:".concat(enterId), null);
    }

    @Override // h53.e
    public void W0(int i16) {
        l43.l lVarK3;
        ViewPager2 viewPager2 = this.f286279d;
        View childAt = viewPager2 != null ? viewPager2.getChildAt(0) : null;
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView != null) {
            y1 y1VarH = recyclerView.H(i16);
            View view = y1VarH != null ? y1VarH.f201325d : null;
            if (view == null || (lVarK3 = K3(i16)) == null) {
                return;
            }
            lVarK3.p(h53.r.f259188o.a(view));
        }
    }

    @Override // h53.e
    public void a1(int i16) {
        l43.l lVarK3 = K3(i16);
        if (lVarK3 != null) {
            lVarK3.h();
        }
        XGestureInterceptorView xGestureInterceptorView = this.f286281f;
        if (xGestureInterceptorView != null) {
            Iterator it = ((ArrayList) xGestureInterceptorView.f139825g.f277343a).iterator();
            while (it.hasNext()) {
                ((k53.e) it.next()).e();
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        l43.l lVarK3;
        ViewPager2 viewPager2 = this.f286279d;
        if (viewPager2 == null || (lVarK3 = K3(viewPager2.getCurrentItem())) == null) {
            return;
        }
        lVarK3.recycle();
    }

    @Override // h53.e
    public void onPageSelected(int i16) {
        l43.l lVarK3;
        ViewPager2 viewPager2 = this.f286279d;
        if (viewPager2 == null || (lVarK3 = K3(viewPager2.getCurrentItem())) == null) {
            return;
        }
        lVarK3.B();
        j53.b bVarK = lVarK3.k();
        j53.e eVarN = lVarK3.n();
        m2.j("MediaGallery.PreviewComponent", "onPageSelected gesture: " + viewPager2.getCurrentItem() + ' ' + bVarK, null);
        XGestureInterceptorView xGestureInterceptorView = this.f286281f;
        if (xGestureInterceptorView != null) {
            v vVar = new v(eVarN, this);
            xGestureInterceptorView.f139822d = bVarK;
            xGestureInterceptorView.f139823e = vVar;
            j53.m mVar = xGestureInterceptorView.f139825g;
            mVar.f277345c = bVarK;
            mVar.f277346d = vVar;
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        l43.l lVarK3;
        super.onPause();
        ViewPager2 viewPager2 = this.f286279d;
        if (viewPager2 == null || (lVarK3 = K3(viewPager2.getCurrentItem())) == null) {
            return;
        }
        lVarK3.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        l43.l lVarK3;
        ViewPager2 viewPager2 = this.f286279d;
        if (viewPager2 == null || (lVarK3 = K3(viewPager2.getCurrentItem())) == null) {
            return;
        }
        lVarK3.onResume();
    }

    @Override // k43.l, com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        ViewTreeObserver viewTreeObserver;
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        this.f286279d = (ViewPager2) contentView.findViewById(R.id.t7r);
        o43.b bVar = (o43.b) J3(o43.b.class);
        Intent intent = getActivity().getIntent();
        if (intent != null && bVar != null) {
            bVar.x(intent, this);
        }
        ViewPager2 viewPager2 = this.f286279d;
        if (viewPager2 != null) {
            l43.s sVar = this.f286280e;
            sVar.getClass();
            viewPager2.setOffscreenPageLimit(1);
            viewPager2.setVerticalFadingEdgeEnabled(false);
            viewPager2.setHorizontalFadingEdgeEnabled(false);
            viewPager2.setAdapter(sVar);
            ViewPager2 viewPager22 = this.f286279d;
            if (viewPager22 != null) {
                viewPager22.setCurrentItem(0);
            }
            ViewPager2 viewPager23 = this.f286279d;
            if (viewPager23 != null) {
                View childAt = viewPager23.getChildAt(0);
                kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.xcompat.recyclerview.widget.RecyclerView");
                RecyclerView recyclerView = (RecyclerView) childAt;
                recyclerView.setEdgeEffectFactory(new l43.u());
                recyclerView.setOverScrollMode(0);
            }
        }
        ViewPager2 viewPager24 = this.f286279d;
        if (viewPager24 != null && (viewTreeObserver = viewPager24.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnPreDrawListener(new w(this));
        }
        XGestureInterceptorView xGestureInterceptorView = (XGestureInterceptorView) contentView.findViewById(R.id.u6f);
        if (xGestureInterceptorView != null) {
            xGestureInterceptorView.a();
        } else {
            xGestureInterceptorView = null;
        }
        this.f286281f = xGestureInterceptorView;
        ViewPager2 viewPager25 = this.f286279d;
        if (viewPager25 != null) {
            ((ArrayList) viewPager25.f201356f.f201378a).add(new x(this));
        }
    }
}

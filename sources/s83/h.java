package s83;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import kotlin.jvm.internal.o;
import y45.v2;

/* loaded from: classes6.dex */
public final class h implements v2 {

    /* renamed from: d */
    public float f353833d;

    /* renamed from: e */
    public final /* synthetic */ i f353834e;

    public h(i iVar) {
        this.f353834e = iVar;
    }

    @Override // y45.v2
    public void E(int i16, int i17, int i18, int i19, float f16) {
        a aVar = this.f353834e.f353839h;
        if (aVar == null || aVar == null) {
            return;
        }
        aVar.f(f16);
    }

    @Override // y45.v2
    public boolean J() {
        a aVar = this.f353834e.f353839h;
        if (aVar == null || aVar == null) {
            return false;
        }
        return aVar.g();
    }

    @Override // y45.v2
    public boolean a(MotionEvent ev5) {
        SwipeBackLayout swipeBackLayout;
        o.g(ev5, "ev");
        i iVar = this.f353834e;
        a aVar = iVar.f353839h;
        if (aVar != null) {
            aVar.a(ev5);
        }
        if (iVar instanceof com.tencent.mm.plugin.finder.megavideo.multitask.i) {
            if (ev5.getAction() == 0) {
                this.f353833d = ev5.getX();
                Activity activity = iVar.getActivity();
                MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
                if (mMActivity != null && (swipeBackLayout = mMActivity.getSwipeBackLayout()) != null) {
                    j25.c cVar = swipeBackLayout.f198035m;
                    cVar.f276476p = cVar.f276477q;
                    cVar.f276478r = false;
                }
            } else {
                int x16 = (int) (this.f353833d - ev5.getX(0));
                if (iVar.a() != null) {
                    ViewGroup viewGroupA = iVar.a();
                    o.d(viewGroupA);
                    if (iVar.n(x16, viewGroupA, ev5.getX(), ev5.getY())) {
                        return false;
                    }
                }
                iVar.l();
            }
        }
        return false;
    }

    @Override // y45.v2
    public int b(boolean z16) {
        SwipeBackLayout swipeBackLayout;
        i iVar = this.f353834e;
        if (!iVar.p() || iVar.q()) {
            Activity activity = iVar.getActivity();
            MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
            if (mMActivity != null && (swipeBackLayout = mMActivity.getSwipeBackLayout()) != null) {
                j25.c cVar = swipeBackLayout.f198035m;
                cVar.f276476p = cVar.f276477q;
                cVar.f276478r = false;
            }
        } else {
            iVar.l();
        }
        a aVar = iVar.f353839h;
        if (aVar != null) {
            return aVar.h(z16);
        }
        return 1;
    }

    @Override // y45.v2
    public void c(int i16, int i17) {
        a aVar = this.f353834e.f353839h;
        if (aVar != null) {
            aVar.c(i16, i17);
        }
    }

    @Override // y45.v2
    public boolean d(MotionEvent ev5) {
        o.g(ev5, "ev");
        a aVar = this.f353834e.f353839h;
        if (aVar == null || aVar == null) {
            return false;
        }
        return aVar.d(ev5);
    }

    @Override // y45.v2
    public int e() {
        a aVar = this.f353834e.f353839h;
        if (aVar != null) {
            return aVar.e();
        }
        return 0;
    }

    @Override // y45.v2
    public boolean enableSwipeBack() {
        a aVar = this.f353834e.f353839h;
        if (aVar != null) {
            return aVar.enableSwipeBack();
        }
        return false;
    }
}

package y62;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.y60;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class ge extends d72.b implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {

    /* renamed from: m */
    public final String f430726m;

    /* renamed from: n */
    public FrameLayout f430727n;

    /* renamed from: o */
    public final zk5.w f430728o;

    /* renamed from: p */
    public final long f430729p;

    /* renamed from: q */
    public long f430730q;

    /* renamed from: r */
    public final LinkedList f430731r;

    /* renamed from: s */
    public GestureDetector f430732s;

    /* renamed from: t */
    public d72.c0 f430733t;

    /* renamed from: u */
    public final oh5.g f430734u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430726m = "Live.LiveDoubleClickLikeController";
        this.f430728o = zk5.z.a(Integer.MAX_VALUE, null, null, 6, null);
        this.f430729p = 600L;
        this.f430731r = new LinkedList();
        this.f430734u = oh5.h.a(new yd(this));
    }

    public final void N3(int i16, int i17) {
        boolean z16 = ((zd2.v0) business(zd2.v0.class)).C;
        String str = this.f430726m;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[sendXy] live room can not like", null);
            return;
        }
        le leVar = (le) controller(le.class);
        if (leVar != null && !leVar.f431182n) {
            kotlinx.coroutines.q2 q2Var = leVar.f431183o;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            leVar.f431182n = true;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DOUBLE_CLICK_GUIDE_SHOWN_BOOLEAN_SYNC, Boolean.TRUE);
        }
        int i18 = i16 - 50;
        if (i18 < 0) {
            i18 = 0;
        }
        int dimension = (i17 - 100) - ((int) B3().getResources().getDimension(R.dimen.cn));
        int i19 = dimension >= 0 ? dimension : 0;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[sendXy] clickX = " + i18 + ", clickY = " + i19, null);
        this.f430730q = System.currentTimeMillis();
        ld2.u.p(this, null, null, new fe(this, i18, i19, null), 3, null);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveDoubleClickLikeController", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/controller/LiveDoubleClickLikeController", "android/view/GestureDetector$OnDoubleTapListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        String str = this.f430726m;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onDown", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j(str, "[checkIsLegalInterval] now = " + jCurrentTimeMillis + ", lastClickTimeStamp = " + this.f430730q + ", interval = " + (jCurrentTimeMillis - this.f430730q), null);
        if (jCurrentTimeMillis - this.f430730q < this.f430729p) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "onDown, legal interval", null);
            N3((int) e16.getX(), (int) e16.getY());
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "onDown, not legal interval", null);
            y60 y60Var = (y60) E3(y60.class);
            if (y60Var != null) {
                y60.z1(y60Var, null, e16, 1, null);
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveDoubleClickLikeController", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveDoubleClickLikeController", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(e26, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveDoubleClickLikeController", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/controller/LiveDoubleClickLikeController", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        FrameLayout frameLayout = (FrameLayout) F3(R.id.sze);
        this.f430727n = frameLayout;
        if (frameLayout != null) {
            frameLayout.setClickable(true);
        }
        FrameLayout frameLayout2 = this.f430727n;
        if (frameLayout2 != null) {
            frameLayout2.setFocusable(true);
        }
        FrameLayout frameLayout3 = this.f430727n;
        if (frameLayout3 != null) {
            frameLayout3.removeAllViews();
        }
        FrameLayout frameLayout4 = this.f430727n;
        if (frameLayout4 != null) {
            frameLayout4.setVisibility(8);
        }
        if (this.f430732s == null) {
            GestureDetector gestureDetector = new GestureDetector(B3(), this);
            this.f430732s = gestureDetector;
            gestureDetector.setOnDoubleTapListener(this);
            FrameLayout frameLayout5 = this.f430727n;
            if (frameLayout5 != null) {
                frameLayout5.setOnTouchListener(new ce(this));
            }
        }
        ld2.u.p(this, null, null, new ee(this, null), 3, null);
        FrameLayout frameLayout6 = this.f430727n;
        if (frameLayout6 != null) {
            d72.c0 c0Var = new d72.c0(frameLayout6, this);
            this.f430733t = c0Var;
            this.f208505i = new zd(c0Var);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f430727n = null;
        this.f430732s = null;
        this.f430731r.clear();
        this.f430733t = null;
    }
}

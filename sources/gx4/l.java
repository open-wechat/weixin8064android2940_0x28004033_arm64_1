package gx4;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.chatting.ChattingUIProxy;
import com.tencent.mm.ui.tools.TestTimeForChatting;
import com.tencent.mm.ui.tools.f4;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import qo4.l1;
import tw4.y8;
import wm.t;
import y45.g0;
import y45.o2;
import y45.p2;

/* loaded from: classes9.dex */
public class l implements t, o2 {
    public Bitmap B;

    /* renamed from: d, reason: collision with root package name */
    public MMActivity f256969d;

    /* renamed from: e, reason: collision with root package name */
    public androidx.appcompat.app.b f256970e;

    /* renamed from: f, reason: collision with root package name */
    public ChattingUIFragment f256971f;

    /* renamed from: g, reason: collision with root package name */
    public final ChattingUIProxy f256972g;

    /* renamed from: h, reason: collision with root package name */
    public Animation f256973h;

    /* renamed from: i, reason: collision with root package name */
    public TestTimeForChatting f256974i;

    /* renamed from: m, reason: collision with root package name */
    public int f256975m;

    /* renamed from: o, reason: collision with root package name */
    public boolean f256977o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f256978p;

    /* renamed from: q, reason: collision with root package name */
    public String f256979q;

    /* renamed from: r, reason: collision with root package name */
    public String f256980r;

    /* renamed from: s, reason: collision with root package name */
    public Bundle f256981s;

    /* renamed from: w, reason: collision with root package name */
    public wm.r f256985w;

    /* renamed from: n, reason: collision with root package name */
    public boolean f256976n = false;

    /* renamed from: t, reason: collision with root package name */
    public k f256982t = k.ACTIVITY_CREATE;

    /* renamed from: u, reason: collision with root package name */
    public final q3 f256983u = new q3(Looper.getMainLooper());

    /* renamed from: v, reason: collision with root package name */
    public final HashSet f256984v = new HashSet();

    /* renamed from: x, reason: collision with root package name */
    public int f256986x = -1;

    /* renamed from: y, reason: collision with root package name */
    public boolean f256987y = false;

    /* renamed from: z, reason: collision with root package name */
    public final Runnable f256988z = new c(this);
    public final y8 A = new f(this);

    public l(MMActivity mMActivity) {
        this.f256969d = mMActivity;
        ChattingUIFragment chattingUIFragment = new ChattingUIFragment();
        this.f256971f = chattingUIFragment;
        this.f256972g = new ChattingUIProxy(mMActivity, chattingUIFragment);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x039b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(gx4.l r31, boolean r32) {
        /*
            Method dump skipped, instructions count: 1011
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gx4.l.a(gx4.l, boolean):void");
    }

    public void b() {
        this.f256976n = true;
        Object[] objArr = new Object[1];
        TestTimeForChatting testTimeForChatting = this.f256974i;
        objArr[0] = Boolean.valueOf(testTimeForChatting != null && testTimeForChatting.isShown());
        m2.j("ChattingCompat", "try closeChatting, isShown:%b", objArr);
        ChattingUIFragment chattingUIFragment = this.f256971f;
        if (chattingUIFragment != null && chattingUIFragment.isSupportNavigationSwipeBack()) {
            p2.c(this);
        }
        TestTimeForChatting testTimeForChatting2 = this.f256974i;
        if (testTimeForChatting2 == null || testTimeForChatting2.getVisibility() == 8 || this.f256971f == null) {
            return;
        }
        Iterator it = this.f256984v.iterator();
        while (it.hasNext()) {
            if (!((wm.q) it.next()).Z2()) {
                it.remove();
            }
        }
        this.f256974i.setVisibility(8);
        ImageView imageView = (ImageView) d().getDecorView().findViewById(R.id.l3_);
        if (imageView != null && imageView.getVisibility() == 0) {
            imageView.setVisibility(8);
            m2.j("ChattingCompat", "[closeChatting] prepareView GONE", null);
            if (imageView.getTag() != null) {
                View view = (View) imageView.getTag();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/compat/ChattingCompat", "closeChatting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/chatting/compat/ChattingCompat", "closeChatting", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        ChattingUIProxy chattingUIProxy = this.f256972g;
        chattingUIProxy.onExitBegin();
        chattingUIProxy.onExitEnd();
        this.f256974i.setVisibility(8);
        onSwipe(1.0f);
        m();
        this.f256969d.getController().H0(this.f256986x);
    }

    public boolean c(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
            this.f256983u.removeCallbacks(this.f256988z);
        }
        if (this.f256977o) {
            return true;
        }
        ChattingUIFragment chattingUIFragment = this.f256971f;
        return chattingUIFragment != null && chattingUIFragment.onKeyDown(keyEvent.getKeyCode(), keyEvent);
    }

    public final Window d() {
        return this.f256969d.getWindow();
    }

    public void e() {
        this.f256969d.initNavigationSwipeBack();
    }

    public boolean f(int i16, int i17, Intent intent) {
        ChattingUIFragment chattingUIFragment;
        if ((i16 != 2001 && i16 != 30763 && i16 != 226 && i16 != 30762 && i16 != 1111) || (chattingUIFragment = this.f256971f) == null) {
            return false;
        }
        chattingUIFragment.onActivityResult(i16, i17, intent);
        return true;
    }

    @Override // y45.o2
    public boolean forceRemoveNoMatchOnPath() {
        return false;
    }

    public void g() {
        d().setBackgroundDrawableResource(R.color.f35393an);
        this.f256970e = g0.N(this.f256969d.getSupportActionBar());
        e();
        if (this.f256987y) {
            Looper.myQueue().addIdleHandler(new b(this));
        }
        ChattingUIFragment chattingUIFragment = this.f256971f;
        if (chattingUIFragment == null || !chattingUIFragment.f186525f.f315261i) {
            m2.s("ChattingCompat", "[initActionBar] isChattingForeground False!", null);
            View viewInflate = ad.b(this.f256969d).inflate(R.layout.b_, (ViewGroup) null);
            com.tencent.mm.ui.j jVar = new com.tencent.mm.ui.j(viewInflate);
            this.f256970e.I(new ColorDrawable(this.f256969d.getResources().getColor(android.R.color.transparent)));
            this.f256970e.F(false);
            this.f256970e.B(false);
            this.f256970e.E(false);
            this.f256970e.D(true);
            this.f256970e.y(viewInflate);
            this.f256969d.getController().G = jVar.f195786d;
            jVar.c(new h(this));
        } else {
            m2.s("ChattingCompat", "[initActionBar] isChattingForeground True!", null);
        }
        this.f256970e.L();
        l1.c(this.f256969d);
    }

    public void h() {
        d().setFormat(-2);
        l1.f(this.f256969d);
        this.f256969d.customfixStatusbar(true);
    }

    public void i() {
        Bitmap bitmap = this.B;
        if (bitmap != null && !bitmap.isRecycled()) {
            m2.j("ChattingCompat", "bitmap recycle %s", this.B.toString());
            this.B.recycle();
        }
        this.f256978p = false;
        this.f256984v.clear();
        this.f256983u.removeCallbacksAndMessages(null);
        this.f256969d = null;
        this.f256971f = null;
        this.f256974i = null;
        this.f256973h = null;
    }

    public void j() {
        this.f256982t = k.ACTIVITY_RESUME;
        onSwipe(1.0f);
        ChattingUIFragment chattingUIFragment = this.f256971f;
        if ((chattingUIFragment != null && chattingUIFragment.f186525f.f315261i) || !this.f256978p) {
            return;
        }
        String str = this.f256979q;
        Bundle bundle = this.f256981s;
        this.f256979q = str;
        this.f256981s = bundle;
        this.f256978p = false;
        q3 q3Var = this.f256983u;
        Runnable runnable = this.f256988z;
        q3Var.removeCallbacks(runnable);
        q3Var.post(runnable);
    }

    public final void k(boolean z16, int i16) {
        if (tw4.f.e() && p002do.a.a()) {
            View viewFindViewById = this.f256969d.findViewById(R.id.huh);
            if (viewFindViewById == null) {
                m2.e("ChattingCompat", "[onSettle] null == container", null);
                return;
            }
            ImageView imageView = (ImageView) this.f256969d.findViewById(R.id.l3_);
            if (imageView != null && imageView.getVisibility() == 8 && imageView.getDrawable() != null) {
                imageView.setVisibility(0);
                m2.j("ChattingCompat", "[onSettle] prepareView VISIBLE", null);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/compat/ChattingCompat", "performOnSettle", "(ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/compat/ChattingCompat", "performOnSettle", "(ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (imageView == null || imageView.getVisibility() != 0) {
                if (z16) {
                    f4.a(viewFindViewById, i16 > 0 ? 130L : 230L, 0.0f, 0.0f, null);
                    return;
                } else {
                    f4.a(viewFindViewById, i16 > 0 ? 130L : 230L, (viewFindViewById.getWidth() * (-1)) / 2.5f, 0.0f, null);
                    return;
                }
            }
            if (z16) {
                f4.a(imageView, i16 > 0 ? 130L : 230L, 0.0f, 0.0f, null);
            } else {
                f4.a(imageView, i16 > 0 ? 130L : 230L, (imageView.getWidth() * (-1)) / 2.5f, 0.0f, null);
            }
        }
    }

    public void l(String str, String str2, Bundle bundle, wm.q qVar) {
        if (qVar != null) {
            this.f256984v.add(qVar);
        }
        this.f256979q = str;
        this.f256980r = str2;
        this.f256981s = bundle;
        this.f256978p = false;
        q3 q3Var = this.f256983u;
        Runnable runnable = this.f256988z;
        q3Var.removeCallbacks(runnable);
        q3Var.post(runnable);
    }

    public final void m() {
        if (tw4.f.e() && p002do.a.a()) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(this.f256971f == null);
            m2.j("ChattingCompat", "ashutest: tryResetChattingSwipeStatus, chattingFragment NULL ? %B", objArr);
            ChattingUIFragment chattingUIFragment = this.f256971f;
            if (chattingUIFragment != null) {
                SwipeBackLayout swipeBackLayout = chattingUIFragment.getSwipeBackLayout();
                swipeBackLayout.f198044v = false;
                swipeBackLayout.E = false;
            }
        }
    }

    @Override // y45.o2
    public void onSettle(boolean z16, int i16, boolean z17) {
        if (z17) {
            k(z16, i16);
        }
    }

    @Override // y45.o2
    public void onSwipe(float f16) {
        ChattingUIFragment chattingUIFragment;
        ImageView imageView;
        ViewGroup viewGroup;
        if (tw4.f.e() && p002do.a.a() && (chattingUIFragment = this.f256971f) != null) {
            if (f16 == 0.0f && !this.f256976n) {
                ImageView imageView2 = (ImageView) d().getDecorView().findViewById(R.id.l3_);
                if (imageView2 != null && (viewGroup = (ViewGroup) imageView2.getTag()) != null) {
                    m2.j("ChattingCompat", "[onSwipe] prepareView GONE", null);
                    viewGroup.setVisibility(0);
                    imageView2.setVisibility(8);
                    imageView2.setImageDrawable(null);
                }
                Animation animation = this.f256973h;
                if (animation != null) {
                    animation.cancel();
                }
            } else if (f16 == 1.0f && !this.f256976n && chattingUIFragment.isSupportNavigationSwipeBack() && (imageView = (ImageView) d().getDecorView().findViewById(R.id.l3_)) != null && imageView.getVisibility() == 0 && imageView.getTag() != null) {
                View view = (View) imageView.getTag();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/compat/ChattingCompat", "onSwipe", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/chatting/compat/ChattingCompat", "onSwipe", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                m2.j("ChattingCompat", "[onSwipe] prepareView GONE", null);
                imageView.setVisibility(8);
            }
            if (k.ACTIVITY_RESUME != this.f256982t && Float.compare(1.0f, f16) > 0) {
                m2.j("ChattingCompat", "[onSwipe] return! consumedSuperCall:%s", Float.valueOf(f16));
                return;
            }
            View viewFindViewById = this.f256969d.findViewById(R.id.huh);
            ImageView imageView3 = (ImageView) this.f256969d.findViewById(R.id.l3_);
            if (imageView3 != null && imageView3.getVisibility() == 8 && imageView3.getDrawable() != null && !this.f256976n && f16 != 1.0f && f16 != 0.0f) {
                imageView3.setVisibility(0);
                m2.j("ChattingCompat", "[onSwipe] !1 && !0 prepareView VISIBLE", null);
                if (viewFindViewById != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/ui/chatting/compat/ChattingCompat", "onSwipe", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/compat/ChattingCompat", "onSwipe", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            if (Float.compare(1.0f, f16) <= 0) {
                f4.c(viewFindViewById, 0.0f, 0.0f);
                if (imageView3 == null || imageView3.getDrawable() == null) {
                    return;
                }
                f4.c(imageView3, 0.0f, 0.0f);
                return;
            }
            if (imageView3 == null || imageView3.getDrawable() == null) {
                f4.c(viewFindViewById, (viewFindViewById.getWidth() / 2.5f) * (1.0f - f16) * (-1.0f), 0.0f);
            } else {
                f4.c(imageView3, (imageView3.getWidth() / 2.5f) * (1.0f - f16) * (-1.0f), 0.0f);
            }
        }
    }
}

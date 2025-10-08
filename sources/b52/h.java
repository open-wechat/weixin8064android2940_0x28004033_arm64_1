package b52;

import ah0.v;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.y;
import b52.h;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderJumperDescTopLeftStateEvent;
import com.tencent.mm.plugin.finder.feed.jumper.observer.FeedJumperObserver$descTopLeftStateEventListener$2$1;
import com.tencent.mm.plugin.finder.feed.jumper.observer.FeedJumperObserver$uiLifecycleObserver$1;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.x1;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import d05.z;
import dl.mb;
import j42.i0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import oh5.n;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.r1;
import t42.z7;
import wq4.w26;
import wq4.zc2;
import wq4.zd2;
import y42.j0;
import y42.k0;
import y42.l0;
import y42.n0;
import y42.o0;
import y42.t2;
import y42.u2;
import y42.z0;

/* loaded from: classes2.dex */
public abstract class h implements k {

    /* renamed from: d */
    public View f12655d;

    /* renamed from: f */
    public long f12657f;

    /* renamed from: g */
    public l0 f12658g;

    /* renamed from: h */
    public s0 f12659h;

    /* renamed from: i */
    public w26 f12660i;

    /* renamed from: m */
    public int f12661m;

    /* renamed from: n */
    public u2 f12662n;

    /* renamed from: o */
    public z0 f12663o;

    /* renamed from: p */
    public h f12664p;

    /* renamed from: q */
    public boolean f12665q;

    /* renamed from: r */
    public di5.a f12666r;

    /* renamed from: u */
    public boolean f12669u;

    /* renamed from: e */
    public String f12656e = "";

    /* renamed from: s */
    public final FeedJumperObserver$uiLifecycleObserver$1 f12667s = new t52.c() { // from class: com.tencent.mm.plugin.finder.feed.jumper.observer.FeedJumperObserver$uiLifecycleObserver$1
        @Override // t52.c
        public void onCreate(y var1) {
            o.g(var1, "var1");
        }

        @Override // t52.c
        public void onDestroy(y var1) {
            o.g(var1, "var1");
            h hVar = this.f101292d;
            m2.j(hVar.j(), "onDestroy feedId:".concat(v.t(hVar.f12657f)), null);
            ((FeedJumperObserver$descTopLeftStateEventListener$2$1) ((n) hVar.f12668t).getValue()).dead();
        }

        @Override // t52.c
        public void onPause(y var1) {
            o.g(var1, "var1");
        }

        @Override // t52.c
        public void onResume(y var1) {
            o.g(var1, "var1");
        }

        @Override // t52.c
        public void onStart(y var1) {
            o.g(var1, "var1");
        }

        @Override // t52.c
        public void onStop(y var1) {
            o.g(var1, "var1");
        }
    };

    /* renamed from: t */
    public final oh5.g f12668t = oh5.h.a(new c(this));

    public static void E(h hVar, View fromView, View toView, long j16, Float f16, di5.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transformView");
        }
        long j17 = (i16 & 4) != 0 ? 500L : j16;
        Float f17 = (i16 & 8) != 0 ? null : f16;
        di5.a aVar2 = (i16 & 16) == 0 ? aVar : null;
        hVar.getClass();
        o.g(fromView, "fromView");
        o.g(toView, "toView");
        Rect rect = new Rect();
        fromView.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        toView.getGlobalVisibleRect(rect2);
        int i17 = rect2.left - rect.left;
        int i18 = rect2.bottom - rect.bottom;
        int measuredWidth = fromView.getMeasuredWidth();
        int measuredHeight = fromView.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = fromView.getLayoutParams();
        int i19 = layoutParams != null ? layoutParams.width : measuredWidth;
        ViewGroup.LayoutParams layoutParams2 = fromView.getLayoutParams();
        int i26 = layoutParams2 != null ? layoutParams2.height : measuredHeight;
        int measuredWidth2 = toView.getMeasuredWidth();
        int measuredHeight2 = toView.getMeasuredHeight();
        fromView.setPivotX(0.0f);
        fromView.setPivotY(fromView.getMeasuredHeight());
        h0 h0Var = new h0();
        if (f17 != null) {
            f17.floatValue();
            h0Var.f292782d = Float.valueOf(fromView.getAlpha() - f17.floatValue());
        }
        Rect rect3 = new Rect();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(j17);
        duration.addListener(new f(hVar, fromView, aVar2, i19, i26));
        duration.addUpdateListener(new g(fromView, rect3, rect, i17, i18, measuredWidth, measuredWidth2, measuredHeight, measuredHeight2, h0Var));
        duration.start();
    }

    public void A(s0 holder, View jumpView, l0 infoEx, String source) {
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        o.g(source, "source");
        u2 u2Var = this.f12662n;
        if (u2Var != null) {
            ((y42.k) u2Var).f429592g = true;
        }
    }

    public void B(s0 holder) {
        o.g(holder, "holder");
        m2.j(j(), "onViewRecycled feedId:".concat(v.t(this.f12657f)), null);
        ((FeedJumperObserver$descTopLeftStateEventListener$2$1) ((n) this.f12668t).getValue()).dead();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C(int r20) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b52.h.C(int):void");
    }

    public void D(s0 holder, View jumpView, l0 infoEx, boolean z16, di5.a aVar) {
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        if (!z16 || !t2.f429717a.u(holder.f20431e, infoEx)) {
            m2.j(j(), "[show] no event, isWithAnimate:" + z16, null);
            f(250L, jumpView, z16, aVar);
            e(true, z16);
            return;
        }
        m2.j(j(), "[show] post event", null);
        this.f12666r = aVar;
        o0[] o0VarArr = o0.f429658d;
        FinderJumperDescTopLeftStateEvent finderJumperDescTopLeftStateEvent = new FinderJumperDescTopLeftStateEvent();
        long j16 = this.f12657f;
        mb mbVar = finderJumperDescTopLeftStateEvent.f51628g;
        mbVar.f213582a = j16;
        mbVar.f213583b = 0;
        finderJumperDescTopLeftStateEvent.e();
    }

    @Override // b52.k
    public void c(s0 holder, View jumpView, l0 infoEx, boolean z16, di5.a aVar) {
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        z7 z7Var = infoEx.f429606J;
        if (z7Var != null) {
            z7Var.f361404a = false;
        }
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed != null && i0.y(baseFinderFeed.getFeedObject().getFeedObject(), false)) {
            m2.j(j(), "onRealHide feedId=".concat(v.t(baseFinderFeed.getItemId())), null);
        }
        u2 u2Var = this.f12662n;
        m(jumpView, z16, aVar);
    }

    @Override // b52.k
    public void d(s0 holder, View jumpView, l0 infoEx, boolean z16, di5.a aVar) {
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        if (n(holder, infoEx.f429607a)) {
            Object obj = holder.f20435i;
            BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
            if (baseFinderFeed != null && i0.y(baseFinderFeed.getFeedObject().getFeedObject(), false)) {
                m2.j(j(), "onRealShow feedId=".concat(v.t(baseFinderFeed.getItemId())), null);
            }
            z7 z7Var = infoEx.f429606J;
            if (z7Var != null) {
                z7Var.f361404a = true;
            }
            u2 u2Var = this.f12662n;
            if (u2Var != null) {
                u2Var.k(holder, jumpView, infoEx);
            }
            D(holder, jumpView, infoEx, z16, aVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(boolean z16, boolean z17) {
        l0 l0Var;
        Object next;
        boolean z18;
        l0 l0Var2;
        FinderJumpInfo finderJumpInfo;
        LinkedList<w26> style;
        FinderObject feedObject;
        zd2 object_extend;
        zc2 zc2Var;
        if (this.f12669u) {
            return;
        }
        s0 s0Var = this.f12659h;
        w26 w26Var = null;
        View viewN = s0Var != null ? s0Var.n(R.id.chy) : null;
        if (viewN == null) {
            return;
        }
        s0 s0Var2 = this.f12659h;
        View viewN2 = s0Var2 != null ? s0Var2.n(R.id.e_2) : null;
        if (viewN2 == null || (l0Var = this.f12658g) == null) {
            return;
        }
        LinkedList<w26> style2 = l0Var.f429607a.getStyle();
        o.f(style2, "getStyle(...)");
        Iterator<T> it = style2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (l0Var.f429628r == ((w26) next).getInteger(1)) {
                    break;
                }
            }
        }
        w26 w26Var2 = (w26) next;
        boolean z19 = viewN.getVisibility() == 0;
        s0 s0Var3 = this.f12659h;
        r1 r1Var = s0Var3 != null ? (r1) s0Var3.f20435i : null;
        if (!(r1Var instanceof r1)) {
            r1Var = null;
        }
        if (r1Var != null) {
            FinderItem feedObject2 = r1Var.getFeedObject();
            z18 = (feedObject2 == null || (feedObject = feedObject2.getFeedObject()) == null || (object_extend = feedObject.getObject_extend()) == null || (zc2Var = (zc2) object_extend.getCustom(4)) == null) ? false : zc2Var.getBoolean(9);
        } else {
            z18 = false;
        }
        l0 l0Var3 = this.f12658g;
        h hVar = l0Var3 != null ? l0Var3.f429613d : null;
        if (hVar != null && (l0Var2 = hVar.f12658g) != null && (finderJumpInfo = l0Var2.f429607a) != null && (style = finderJumpInfo.getStyle()) != null) {
            Iterator<T> it5 = style.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                w26 w26Var3 = (w26) next2;
                l0 l0Var4 = hVar.f12658g;
                if (l0Var4 != null && l0Var4.f429628r == w26Var3.getInteger(1)) {
                    w26Var = next2;
                    break;
                }
            }
            w26Var = w26Var;
        }
        boolean z26 = (w26Var != null ? w26Var.getInteger(16) : 0) == 0;
        if (z16 || z19 != z26) {
            if (z16) {
                z26 = (w26Var2 != null ? w26Var2.getInteger(16) : 0) == 0;
            }
            if (z17) {
                if (z19 != z26) {
                    this.f12669u = true;
                    if (!z26) {
                        viewN.animate().alpha(0.0f).setDuration(200L).setListener(new b(this, viewN, z18, viewN2)).start();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "checkShowDescription", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "checkShowDescription", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "checkShowDescription", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewN, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "checkShowDescription", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN.animate().alpha(1.0f).setDuration(200L).setListener(new a(this, viewN)).start();
                    return;
                }
                return;
            }
            int i16 = z26 ? 0 : 8;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(Integer.valueOf(i16));
            Collections.reverse(arrayList3);
            ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "checkShowDescription", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "checkShowDescription", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList4);
            ie0.a.d(viewN, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "checkShowDescription", "(ZZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewN.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "checkShowDescription", "(ZZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            int i17 = (z26 || z18) ? 8 : 0;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(Integer.valueOf(i17));
            Collections.reverse(arrayList5);
            ie0.a.d(viewN2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "checkShowDescription", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "checkShowDescription", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList6);
            ie0.a.d(viewN2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "checkShowDescription", "(ZZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewN2.setAlpha(((Float) arrayList6.get(0)).floatValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "checkShowDescription", "(ZZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
    }

    public final void f(long j16, View jumpView, boolean z16, di5.a aVar) {
        o.g(jumpView, "jumpView");
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(jumpView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "fadeInAnimate", "(JLandroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            jumpView.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(jumpView, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "fadeInAnimate", "(JLandroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(jumpView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "fadeInAnimate", "(JLandroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            jumpView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(jumpView, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "fadeInAnimate", "(JLandroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f12665q = true;
            ObjectAnimator duration = ObjectAnimator.ofFloat(jumpView, "alpha", 0.0f, 1.0f).setDuration(j16);
            o.f(duration, "setDuration(...)");
            duration.addListener(new d(this, aVar));
            duration.start();
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList3);
        ie0.a.d(jumpView, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "fadeInAnimate", "(JLandroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        jumpView.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(jumpView, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "fadeInAnimate", "(JLandroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(jumpView, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "fadeInAnimate", "(JLandroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        jumpView.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(jumpView, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "fadeInAnimate", "(JLandroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        l0 l0Var = this.f12658g;
        z7 z7Var = l0Var != null ? l0Var.f429606J : null;
        if (z7Var == null) {
            return;
        }
        z7Var.f361405b = true;
    }

    public final void g(long j16, View jumpView, boolean z16, di5.a aVar) {
        o.g(jumpView, "jumpView");
        if (z16) {
            this.f12665q = true;
            ObjectAnimator duration = ObjectAnimator.ofFloat(jumpView, "alpha", 1.0f, 0.0f).setDuration(j16);
            o.f(duration, "setDuration(...)");
            duration.addListener(new e(this, jumpView, aVar));
            duration.start();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(jumpView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "fadeOutAnimate", "(JLandroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        jumpView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(jumpView, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "fadeOutAnimate", "(JLandroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(jumpView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "fadeOutAnimate", "(JLandroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        jumpView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(jumpView, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver", "fadeOutAnimate", "(JLandroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public long h() {
        return this.f12657f;
    }

    public hj2.a i(FinderJumpInfo info) {
        o.g(info, "info");
        int business_type = info.getBusiness_type();
        return business_type != 1 ? business_type != 3 ? business_type != 8 ? business_type != 18 ? business_type != 25 ? business_type != 35 ? business_type != 39 ? business_type != 110 ? hj2.a.C : hj2.a.F : hj2.a.f262123p : hj2.a.f262132y : hj2.a.f262127t : hj2.a.B : hj2.a.f262122o : hj2.a.f262133z : hj2.a.f262121n;
    }

    public String j() {
        return "FeedJumperObserver";
    }

    public final String k(String str, String str2) {
        return !x8.K0(str) ? str : str2;
    }

    public boolean l(l0 infoEx) {
        o.g(infoEx, "infoEx");
        String wording = infoEx.f429607a.getWording();
        return wording != null && wording.length() > 0;
    }

    public void m(View jumpView, boolean z16, di5.a aVar) {
        o.g(jumpView, "jumpView");
        g(250L, jumpView, z16, aVar);
        e(false, z16);
    }

    public boolean n(s0 holder, FinderJumpInfo info) {
        o.g(holder, "holder");
        o.g(info, "info");
        return hj2.c.f262138a.c(holder.hashCode(), i(info));
    }

    public void o(s0 holder, n0 action) {
        o.g(holder, "holder");
        o.g(action, "action");
    }

    public void p(BaseFinderFeed feed, s0 holder, View jumpView, l0 infoEx, String source) {
        o.g(feed, "feed");
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        o.g(source, "source");
        u2 u2Var = this.f12662n;
        if (u2Var != null) {
            u2Var.c(holder, jumpView, infoEx);
        }
    }

    public void q(s0 holder, View jumpView, l0 infoEx) {
        u2 u2Var;
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        boolean z16 = false;
        if (baseFinderFeed != null && baseFinderFeed.getIsPreview()) {
            z16 = true;
        }
        if (z16 || (u2Var = this.f12662n) == null) {
            return;
        }
        u2Var.d(holder, jumpView, infoEx);
    }

    public void r(Configuration newConfig) {
        o.g(newConfig, "newConfig");
    }

    public void s() {
    }

    public void t(boolean z16, s0 holder, View jumpView, l0 infoEx) {
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        u2 u2Var = this.f12662n;
        if (u2Var != null) {
            u2Var.e(z16, holder, jumpView, infoEx);
        }
    }

    public void u(s0 holder, View jumpView, l0 infoEx) throws JSONException {
        String simpleName;
        FinderItem feedObject;
        FinderObject feedObject2;
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        boolean z16 = false;
        if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (feedObject2 = feedObject.getFeedObject()) != null && i0.y(feedObject2, false)) {
            z16 = true;
        }
        if (z16) {
            u2 u2Var = this.f12662n;
            if (u2Var == null) {
                simpleName = "null";
            } else {
                o.d(u2Var);
                simpleName = u2Var.getClass().getSimpleName();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewEventHandler", simpleName);
            k0 k0Var = infoEx.f429618h;
            j0 j0Var = k0Var instanceof j0 ? (j0) k0Var : null;
            long j16 = j0Var != null ? j0Var.f429667i : 0L;
            Context context = jumpView.getContext();
            o.f(context, "getContext(...)");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            x1 x1Var = (x1) zVar.a((AppCompatActivity) context).e(x1.class);
            if (x1Var != null) {
                x1Var.B3(this.f12657f, "observer.onJumpViewFocus", jSONObject, j16);
            }
        }
        u2 u2Var2 = this.f12662n;
        if (u2Var2 != null) {
            u2Var2.i(holder, jumpView, infoEx);
        }
    }

    public void v(s0 holder, View jumpView, l0 infoEx) throws JSONException {
        String simpleName;
        FinderItem feedObject;
        FinderObject feedObject2;
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        boolean z16 = false;
        if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (feedObject2 = feedObject.getFeedObject()) != null && i0.y(feedObject2, false)) {
            z16 = true;
        }
        if (z16) {
            u2 u2Var = this.f12662n;
            if (u2Var == null) {
                simpleName = "null";
            } else {
                o.d(u2Var);
                simpleName = u2Var.getClass().getSimpleName();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewEventHandler", simpleName);
            k0 k0Var = infoEx.f429618h;
            j0 j0Var = k0Var instanceof j0 ? (j0) k0Var : null;
            long j16 = j0Var != null ? j0Var.f429667i : 0L;
            Context context = jumpView.getContext();
            o.f(context, "getContext(...)");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            x1 x1Var = (x1) zVar.a((AppCompatActivity) context).e(x1.class);
            if (x1Var != null) {
                x1Var.B3(this.f12657f, "observer.onJumpViewUnFocus", jSONObject, j16);
            }
        }
        u2 u2Var2 = this.f12662n;
        if (u2Var2 != null) {
            u2Var2.g(holder, jumpView, infoEx);
        }
    }

    public void w(View jumpView, l0 infoEx) {
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        u2 u2Var = this.f12662n;
        if (u2Var != null) {
            u2Var.j(jumpView, infoEx);
        }
    }

    public void x(s0 holder, View jumpView, l0 infoEx, g42.f event) {
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        o.g(event, "event");
        u2 u2Var = this.f12662n;
        if (u2Var != null) {
            u2Var.f(holder, jumpView, infoEx, event);
        }
    }

    public void y(s0 holder, View jumpView, l0 infoEx, int i16) {
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
    }

    public void z(s0 holder, View jumpView, l0 infoEx) {
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
    }
}

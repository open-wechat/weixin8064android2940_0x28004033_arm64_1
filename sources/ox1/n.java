package ox1;

import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class n implements ie0.d {

    /* renamed from: a */
    public final /* synthetic */ o f323037a;

    public n(o oVar) {
        this.f323037a = oVar;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
        if (kotlin.jvm.internal.o.b(str2, "onTouch") && kotlin.jvm.internal.o.b(str3, "(Landroid/view/View;Landroid/view/MotionEvent;)Z")) {
            o oVar = this.f323037a;
            WeakReference weakReference = oVar.f323040c;
            View view = null;
            Object[] objArr = weakReference != null ? (Object[]) weakReference.get() : null;
            if (objArr == null) {
                return;
            }
            MotionEvent motionEvent = null;
            for (int length = objArr.length - 1; -1 < length; length--) {
                Object obj3 = objArr[length];
                if (obj3 instanceof MotionEvent) {
                    kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type android.view.MotionEvent");
                    motionEvent = (MotionEvent) obj3;
                } else if (obj3 instanceof View) {
                    kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type android.view.View");
                    view = (View) obj3;
                }
                if (view != null && motionEvent != null) {
                    break;
                }
            }
            if (view == null || motionEvent == null || motionEvent.getAction() != 1) {
                return;
            }
            if (obj2 != null && (obj2 instanceof Boolean) && ((Boolean) obj2).booleanValue()) {
                oVar.f323041d = new Pair(view.getClass().getName(), obj != null ? obj.getClass().getName() : str);
                o.a(oVar, view, str, obj, g.f323015e);
                return;
            }
            boolean zHasOnClickListeners = view.hasOnClickListeners();
            boolean z16 = (view instanceof AdapterView) && ((AdapterView) view).getOnItemClickListener() != null;
            if (zHasOnClickListeners || z16) {
                return;
            }
            o.a(oVar, view, str, obj, g.f323015e);
        }
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        View view;
        if (objArr != null) {
            if (objArr.length == 0) {
                return;
            }
            Object obj2 = objArr[0];
            if ((obj2 instanceof View) && objArr.length == 1) {
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type android.view.View");
                view = (View) obj2;
            } else {
                int length = objArr.length - 1;
                while (true) {
                    if (-1 >= length) {
                        view = null;
                        break;
                    }
                    Object obj3 = objArr[length];
                    if (obj3 instanceof View) {
                        kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type android.view.View");
                        view = (View) obj3;
                        break;
                    }
                    length--;
                }
            }
            if (view == null) {
                return;
            }
            o oVar = this.f323037a;
            oVar.f323040c = null;
            if (kotlin.jvm.internal.o.b(str2, "onTouch") && kotlin.jvm.internal.o.b(str3, "(Landroid/view/View;Landroid/view/MotionEvent;)Z")) {
                for (int length2 = objArr.length - 1; -1 < length2; length2--) {
                    Object obj4 = objArr[length2];
                    if (obj4 instanceof MotionEvent) {
                        kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type android.view.MotionEvent");
                        if (((MotionEvent) obj4).getAction() == 1) {
                            oVar.f323040c = new WeakReference(objArr);
                        }
                    }
                }
                return;
            }
            if (kotlin.jvm.internal.o.b(str2, "onClick") && kotlin.jvm.internal.o.b(str3, "(Landroid/view/View;)V")) {
                Pair pair = oVar.f323041d;
                String str4 = pair != null ? (String) pair.first : null;
                String str5 = pair != null ? (String) pair.second : null;
                if (str4 != null && kotlin.jvm.internal.o.b(str4, view.getClass().getName()) && str5 != null) {
                    if (kotlin.jvm.internal.o.b(str5, str)) {
                        return;
                    }
                    if (kotlin.jvm.internal.o.b(str5, obj != null ? obj.getClass().getName() : null)) {
                        return;
                    }
                }
                o.a(oVar, view, str, obj, g.f323016f);
                return;
            }
            g gVar = g.f323016f;
            if (kotlin.jvm.internal.o.b("onDrag", str2) && kotlin.jvm.internal.o.b("(Landroid/view/View;Landroid/view/DragEvent;)Z", str3)) {
                gVar = g.f323022o;
            } else if (kotlin.jvm.internal.o.b("onLongClick", str2) && kotlin.jvm.internal.o.b("(Landroid/view/View;)Z", str3)) {
                gVar = g.f323017g;
            } else if (kotlin.jvm.internal.o.b("onKey", str2) && kotlin.jvm.internal.o.b("(Landroid/view/View;ILandroid/view/KeyEvent;)Z", str3)) {
                gVar = g.f323023p;
            } else if (kotlin.jvm.internal.o.b("onHover", str2) && kotlin.jvm.internal.o.b("(Landroid/view/View;Landroid/view/MotionEvent;)Z", str3)) {
                gVar = g.f323024q;
            } else if (kotlin.jvm.internal.o.b("onItemClick", str2) && kotlin.jvm.internal.o.b("(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", str3)) {
                if (objArr.length > 1) {
                    Object obj5 = objArr[1];
                    if (obj5 instanceof View) {
                        kotlin.jvm.internal.o.e(obj5, "null cannot be cast to non-null type android.view.View");
                        view = (View) obj5;
                    }
                }
                gVar = g.f323019i;
            } else if (kotlin.jvm.internal.o.b("onItemLongClick", str2) && kotlin.jvm.internal.o.b("(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", str3)) {
                gVar = g.f323020m;
            } else if (kotlin.jvm.internal.o.b("onItemSelected", str2) && kotlin.jvm.internal.o.b("(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", str3)) {
                gVar = g.f323021n;
            } else if (kotlin.jvm.internal.o.b("onTouchEvent", str2) && kotlin.jvm.internal.o.b("(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", str3)) {
                gVar = g.f323015e;
            }
            if (!c.f323005e) {
                o.a(oVar, view, str, obj, gVar);
            } else {
                m2.s("HABBYGE-MALI.ViewOpCallback", "gGestureFirst=TRUE", null);
                c.f323005e = false;
            }
        }
    }
}

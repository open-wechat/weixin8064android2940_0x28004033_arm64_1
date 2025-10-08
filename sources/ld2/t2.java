package ld2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.live.view.jd;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import md2.j4;
import oe2.z3;
import wq4.ug1;

/* loaded from: classes2.dex */
public final class t2 {

    /* renamed from: a, reason: collision with root package name */
    public static final t2 f297801a = new t2();

    public static void e(t2 t2Var, TextView textView, LinkedList colorList, n2 gradientOrientation, m2 format, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            gradientOrientation = n2.f297722e;
        }
        if ((i16 & 4) != 0) {
            format = m2.f297710d;
        }
        t2Var.getClass();
        kotlin.jvm.internal.o.g(textView, "<this>");
        kotlin.jvm.internal.o.g(colorList, "colorList");
        kotlin.jvm.internal.o.g(gradientOrientation, "gradientOrientation");
        kotlin.jvm.internal.o.g(format, "format");
        if (colorList.size() < 2) {
            textView.getPaint().setShader(null);
            String str = (String) ph5.n0.X(colorList);
            if (str != null) {
                if (str.length() > 0) {
                    textView.setTextColor(j4.f304079a.N(str));
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : colorList) {
            if (((String) obj2).length() > 0) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            arrayList2.add(Integer.valueOf(format == m2.f297710d ? j4.f304079a.N(str2) : j42.k.l(str2)));
        }
        textView.getViewTreeObserver().addOnPreDrawListener(new s2(textView, gradientOrientation, ph5.n0.P0(arrayList2)));
    }

    public final void a(ViewGroup viewGroup, ug1 it) {
        kotlin.jvm.internal.o.g(viewGroup, "<this>");
        kotlin.jvm.internal.o.g(it, "it");
        int integer = it.getInteger(4);
        if (integer != 0) {
            if (integer != 1) {
                return;
            }
            d(viewGroup, it.getString(3));
        } else {
            LinkedList list = it.getList(2);
            kotlin.jvm.internal.o.f(list, "getBackground_color(...)");
            c(viewGroup, list, n2.f297721d);
        }
    }

    public final void b(ImageView imageView, ug1 it) {
        kotlin.jvm.internal.o.g(imageView, "<this>");
        kotlin.jvm.internal.o.g(it, "it");
        String string = it.getString(7);
        if (string == null || string.length() == 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(imageView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/util/SquareConvertUtil", "loadHighlightTagIcon", "(Landroid/widget/ImageView;Lcom/tencent/mm/protocal/protobuf/FinderLiveCardHighlightTag;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(imageView, "com/tencent/mm/plugin/finder/live/util/SquareConvertUtil", "loadHighlightTagIcon", "(Landroid/widget/ImageView;Lcom/tencent/mm/protocal/protobuf/FinderLiveCardHighlightTag;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(imageView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/util/SquareConvertUtil", "loadHighlightTagIcon", "(Landroid/widget/ImageView;Lcom/tencent/mm/protocal/protobuf/FinderLiveCardHighlightTag;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(imageView, "com/tencent/mm/plugin/finder/live/util/SquareConvertUtil", "loadHighlightTagIcon", "(Landroid/widget/ImageView;Lcom/tencent/mm/protocal/protobuf/FinderLiveCardHighlightTag;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarA = p1Var.e().a(new z3(it.getString(7), f40.f119622f));
        p2 p2Var = new p2(imageView, it);
        cVarA.getClass();
        cVarA.f247285d = p2Var;
        cVarA.h(p1Var.h(oe2.o1.f319037s));
        cVarA.f();
    }

    public final void c(View view, LinkedList colorList, n2 gradientOrientation) {
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(colorList, "colorList");
        kotlin.jvm.internal.o.g(gradientOrientation, "gradientOrientation");
        if (colorList.size() < 2) {
            String str = (String) ph5.n0.X(colorList);
            if (str != null) {
                if (str.length() > 0) {
                    view.setBackgroundColor(j4.f304079a.N(str));
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : colorList) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(j4.f304079a.N((String) it.next())));
        }
        view.setBackgroundDrawable(new jd(gradientOrientation, ph5.n0.P0(arrayList2)));
    }

    public final void d(View view, String str) {
        kotlin.jvm.internal.o.g(view, "<this>");
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("SquareConvertUtil", "load background img, url is null", null);
            return;
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarA = p1Var.e().a(new z3(str, f40.f119622f));
        r2 r2Var = new r2(view, str);
        cVarA.getClass();
        cVarA.f247285d = r2Var;
        cVarA.h(p1Var.h(oe2.o1.f319037s));
        cVarA.f();
    }
}

package wd1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public class b0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f390579d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f390580e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f390581f;

    public b0(c0 c0Var, View view, b2 b2Var) {
        this.f390581f = c0Var;
        this.f390579d = view;
        this.f390580e = b2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        onAnimationEnd(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        boolean z16;
        m2.j("MicroMsg.AppBrandDialogContainerLayout", "on dialogView exit animation end", null);
        c0 c0Var = this.f390581f;
        LinkedList linkedList = c0Var.f390597h;
        int size = linkedList.size();
        if (1 == size) {
            c0Var.f390609w = false;
            z16 = true;
        } else {
            z16 = false;
        }
        if (size >= 1) {
        }
        b2 b2Var = size >= 2 ? (b2) linkedList.get(size - 2) : null;
        h2 h2Var = c0Var.f390608v;
        if (h2Var != null) {
            t tVar = (t) h2Var;
            u uVar = tVar.f390749a;
            uVar.getClass();
            c0 dialogContainer = tVar.f390750b;
            kotlin.jvm.internal.o.g(dialogContainer, "dialogContainer");
            HashMap map = uVar.f390754b;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (kotlin.jvm.internal.o.b(dialogContainer, entry.getKey()) ? false : ((t) entry.getValue()).f390751c) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Set setKeySet = linkedHashMap.keySet();
            boolean zIsEmpty = setKeySet.isEmpty();
            String str = uVar.f390753a;
            if (zIsEmpty) {
                m2.j(str, "onDialogDismissed, othersShownContainer is empty", null);
                uVar.b(dialogContainer, z16, b2Var, null);
            } else {
                ArrayList arrayList = new ArrayList(ph5.d0.q(setKeySet, 10));
                Iterator it = setKeySet.iterator();
                while (true) {
                    if (it.hasNext()) {
                        List listA = uVar.a((c0) it.next());
                        if (listA.contains(dialogContainer)) {
                            m2.j(str, "onDialogDismissed, otherShownContainer cover me", null);
                            break;
                        }
                        arrayList.add(listA);
                    } else {
                        HashSet hashSet = new HashSet();
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            hashSet.addAll((List) it5.next());
                        }
                        List listA2 = uVar.a(dialogContainer);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : listA2) {
                            if (!hashSet.contains((View) obj)) {
                                arrayList2.add(obj);
                            }
                        }
                        uVar.b(dialogContainer, z16, b2Var, arrayList2);
                    }
                }
            }
            if (z16) {
                tVar.f390751c = false;
            }
        }
        View view = this.f390579d;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandDialogContainerLayout$6", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandDialogContainerLayout$6", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c0Var.f390597h.remove(this.f390580e);
        c0Var.f390600n = null;
        c0Var.post(new a0(this, b2Var));
    }
}

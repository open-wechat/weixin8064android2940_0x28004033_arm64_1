package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class m8 {

    /* renamed from: c */
    public static final i8 f142486c = new i8(null);

    /* renamed from: a */
    public View f142487a;

    /* renamed from: b */
    public final HashMap f142488b = new HashMap();

    public final m8 a(View view) {
        this.f142487a = view;
        this.f142488b.clear();
        return this;
    }

    public final m8 b(Set ids) {
        kotlin.jvm.internal.o.g(ids, "ids");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VisibleRecord", "gone: ", null);
        Iterator it = ids.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            View view = this.f142487a;
            View viewFindViewById = view != null ? view.findViewById(iIntValue) : null;
            if (viewFindViewById != null) {
                int visibility = viewFindViewById.getVisibility();
                boolean z16 = visibility != 8;
                j8 j8Var = new j8(iIntValue, visibility, viewFindViewById.getAlpha(), 8, 0.0f, z16);
                this.f142488b.put(Integer.valueOf(iIntValue), j8Var);
                if (z16) {
                    viewFindViewById.animate().cancel();
                    viewFindViewById.animate().alpha(0.0f).setDuration(150L).withEndAction(new k8(viewFindViewById, j8Var)).start();
                }
            }
        }
        return this;
    }

    public final m8 c(Set ids) {
        kotlin.jvm.internal.o.g(ids, "ids");
        Iterator it = ids.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            View view = this.f142487a;
            View viewFindViewById = view != null ? view.findViewById(iIntValue) : null;
            if (viewFindViewById != null) {
                int visibility = viewFindViewById.getVisibility();
                boolean z16 = visibility != 0;
                this.f142488b.put(Integer.valueOf(iIntValue), new j8(iIntValue, visibility, viewFindViewById.getAlpha(), 0, 1.0f, z16));
                if (z16) {
                    viewFindViewById.animate().cancel();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/VisibleRecord", "visible", "(Ljava/util/Set;)Lcom/tencent/mm/plugin/mv/ui/uic/VisibleRecord;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/mv/ui/uic/VisibleRecord", "visible", "(Ljava/util/Set;)Lcom/tencent/mm/plugin/mv/ui/uic/VisibleRecord;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.animate().alpha(1.0f).setDuration(150L).start();
                }
            }
        }
        return this;
    }
}

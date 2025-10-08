package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final int f130634d = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);

    /* renamed from: e, reason: collision with root package name */
    public final List f130635e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f130636f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e1 f130637g;

    public b1(e1 e1Var, Object obj, List list) {
        this.f130637g = e1Var;
        ArrayList arrayList = new ArrayList();
        this.f130635e = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
        this.f130636f = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        e1 e1Var = this.f130637g;
        int measuredWidth = e1Var.f130678n.getMeasuredWidth();
        d1 d1Var = new d1();
        Iterator it = ((ArrayList) this.f130635e).iterator();
        int i16 = 0;
        boolean z16 = false;
        while (it.hasNext()) {
            View view = (View) it.next();
            int measuredWidth2 = view.getMeasuredWidth() > measuredWidth ? measuredWidth : view.getMeasuredWidth();
            i16 += measuredWidth2;
            int i17 = this.f130634d;
            if (i16 > measuredWidth || z16) {
                if (z16) {
                    measuredWidth2 = i16;
                } else {
                    z16 = true;
                }
                if (measuredWidth2 > measuredWidth) {
                    break;
                }
                e1Var.f130679o.addView(view);
                d1Var.f130661b = view.getMeasuredHeight();
                if (measuredWidth - measuredWidth2 >= i17) {
                    e1Var.f130679o.addView(new View(e1Var.f130892d), new LinearLayout.LayoutParams(i17, 8));
                    measuredWidth2 += i17;
                }
                i16 = measuredWidth2;
            } else {
                e1Var.f130678n.addView(view);
                d1Var.f130660a = view.getMeasuredHeight();
                if (measuredWidth - i16 >= i17) {
                    e1Var.f130678n.addView(new View(e1Var.f130892d), new LinearLayout.LayoutParams(i17, 8));
                    i16 += i17;
                }
            }
        }
        Object obj = this.f130636f;
        if (obj != null) {
            e1Var.f130689y.put(obj, d1Var);
        }
    }
}

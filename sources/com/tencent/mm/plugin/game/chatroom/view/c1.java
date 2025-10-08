package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final int f130646d = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);

    /* renamed from: e, reason: collision with root package name */
    public final List f130647e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e1 f130648f;

    public c1(e1 e1Var, List list) {
        this.f130648f = e1Var;
        ArrayList arrayList = new ArrayList();
        this.f130647e = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        e1 e1Var = this.f130648f;
        e1Var.f130680p.removeAllViews();
        int measuredWidth = e1Var.f130680p.getMeasuredWidth();
        Iterator it = ((ArrayList) this.f130647e).iterator();
        int measuredWidth2 = 0;
        while (it.hasNext()) {
            View view = (View) it.next();
            measuredWidth2 += view.getMeasuredWidth() > measuredWidth ? measuredWidth : view.getMeasuredWidth();
            if (measuredWidth2 > measuredWidth) {
                return;
            }
            e1Var.f130680p.addView(view);
            int i16 = measuredWidth - measuredWidth2;
            int i17 = this.f130646d;
            if (i16 >= i17) {
                e1Var.f130680p.addView(new View(e1Var.f130892d), new LinearLayout.LayoutParams(i17, 8));
                measuredWidth2 += i17;
            }
        }
    }
}

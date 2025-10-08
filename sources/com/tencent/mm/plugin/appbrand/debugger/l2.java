package com.tencent.mm.plugin.appbrand.debugger;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class l2 extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final a1 f73358d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f73359e;

    /* renamed from: f, reason: collision with root package name */
    public RemoteDebugMoveView f73360f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f73361g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f73362h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f73363i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f73364m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f73365n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f73366o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f73367p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f73368q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f73369r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f73370s;

    /* renamed from: t, reason: collision with root package name */
    public View f73371t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f73372u;

    /* renamed from: v, reason: collision with root package name */
    public final k2 f73373v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f73374w;

    /* renamed from: x, reason: collision with root package name */
    public final View.OnClickListener f73375x;

    public l2(Context context, a1 a1Var, k2 k2Var) {
        super(context);
        this.f73361g = new LinkedList();
        this.f73372u = false;
        this.f73375x = new d2(this);
        this.f73358d = a1Var;
        this.f73373v = k2Var;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackgroundColor(getContext().getResources().getColor(R.color.a9e));
        setId(R.id.f39835wh);
    }

    public static void a(l2 l2Var, String str) {
        LinkedList linkedList = l2Var.f73361g;
        linkedList.add(0, str);
        while (linkedList.size() > 10) {
            linkedList.removeLast();
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sb6.append((String) it.next());
            sb6.append("\n");
        }
        l2Var.f73368q.setText(sb6.toString());
        if (l2Var.f73372u) {
            l2Var.f73368q.setVisibility(0);
        } else {
            l2Var.f73368q.setVisibility(8);
        }
    }

    public static void b(l2 l2Var) {
        a1 a1Var = l2Var.f73358d;
        if (a1Var.c() || !a1Var.d()) {
            l2Var.f73369r.setImageResource(R.drawable.f37630dj);
            l2Var.f73362h.setText(l2Var.getContext().getString(R.string.f46248qe));
        } else {
            l2Var.f73369r.setImageResource(R.drawable.f37631dk);
            l2Var.f73362h.setText(l2Var.getContext().getString(R.string.f46249qf));
        }
    }

    @Override // android.view.View
    public void bringToFront() {
        if (this.f73359e == null) {
            m2.s("MicroMsg.RemoteDebugView", "bringToFront mContentView is null", null);
        }
    }

    public final boolean c() {
        boolean z16;
        int i16;
        int i17;
        a1 a1Var = this.f73358d;
        synchronized (a1Var) {
            z16 = a1Var.f73188o;
        }
        if (z16) {
            return true;
        }
        synchronized (a1Var) {
            i16 = a1Var.f73179f;
        }
        if (i16 == 4) {
            return true;
        }
        synchronized (a1Var) {
            i17 = a1Var.f73179f;
        }
        return i17 == 5;
    }

    public void d() {
        if (this.f73372u) {
            View view = this.f73371t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/debugger/RemoteDebugView", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/debugger/RemoteDebugView", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (this.f73361g.size() > 0) {
                this.f73368q.setVisibility(0);
            } else {
                this.f73368q.setVisibility(8);
            }
            this.f73366o.setVisibility(8);
        } else {
            View view2 = this.f73371t;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/debugger/RemoteDebugView", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/debugger/RemoteDebugView", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f73368q.setVisibility(8);
            this.f73366o.setVisibility(0);
        }
        invalidate();
    }

    public final void e() {
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f73374w;
        if (g0Var == null || !g0Var.isShowing()) {
            Context context = getContext();
            if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
                return;
            }
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198315a = context.getString(R.string.f46247qd);
            aVar.f198335s = "";
            aVar.f198338v = c05.b.a(context).getString(R.string.apu);
            aVar.E = new e2(this);
            aVar.f198339w = c05.b.a(context).getString(R.string.apj);
            com.tencent.mm.ui.widget.dialog.g0 g0Var2 = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
            g0Var2.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var2.f198412r);
            }
            this.f73374w = g0Var2;
            g0Var2.show();
        }
    }

    public void onClick(View view) {
        if (view.getId() == R.id.f39951a01) {
            this.f73372u = true;
            d();
            RemoteDebugMoveView remoteDebugMoveView = this.f73360f;
            remoteDebugMoveView.getClass();
            remoteDebugMoveView.postDelayed(new m1(remoteDebugMoveView), 50L);
            return;
        }
        if (view.getId() == R.id.f39946zw) {
            this.f73372u = false;
            d();
        } else if (view.getId() == R.id.f39954a04) {
            e();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (c()) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}

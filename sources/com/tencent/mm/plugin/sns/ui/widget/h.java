package com.tencent.mm.plugin.sns.ui.widget;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class h implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f161284d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f161285e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f161286f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f161287g;

    public h(View view, l lVar, Object obj, ViewTreeObserver viewTreeObserver) {
        this.f161284d = view;
        this.f161285e = lVar;
        this.f161286f = obj;
        this.f161287g = viewTreeObserver;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1$1$1");
        boolean zIsAttachedToWindow = this.f161284d.isAttachedToWindow();
        l lVar = this.f161285e;
        Object objI = lVar.i();
        String strJ = lVar.j();
        StringBuilder sb6 = new StringBuilder("preDraw call: lastModel = ");
        Object obj = this.f161286f;
        sb6.append(lVar.l(obj));
        sb6.append(" currentModel = ");
        sb6.append(lVar.l(objI));
        sb6.append(" onPreDrawListenerList.size = ");
        sb6.append(((ArrayList) l.b(lVar)).size());
        com.tencent.mm.sdk.platformtools.m2.j(strJ, sb6.toString(), null);
        List listB = l.b(lVar);
        ArrayList<f> arrayList = new ArrayList(ph5.d0.q(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add((f) it.next());
        }
        for (f fVar : arrayList) {
            fVar.a(zIsAttachedToWindow, obj, objI);
            ((ArrayList) l.b(lVar)).remove(fVar);
        }
        this.f161287g.removeOnPreDrawListener(this);
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.widget.AdViewComponent$triggerPreDraw$1$1$1$1");
        return true;
    }
}

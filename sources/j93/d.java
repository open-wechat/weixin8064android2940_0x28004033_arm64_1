package j93;

import android.view.View;
import com.tencent.mm.plugin.multitask.ui.panel.MultiTaskContainerView;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class d extends w83.b implements tw4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f278657a;

    public d(e eVar) {
        this.f278657a = eVar;
    }

    @Override // w83.b
    public int a(View view, int i16, int i17) {
        e eVar = this.f278657a;
        int iD = eVar.d(0.0f);
        int iD2 = eVar.d(1.0f);
        return eVar.f278668p ? Math.min(Math.max(i16, iD2), iD) : Math.min(Math.max(i16, iD), iD2);
    }

    @Override // w83.b
    public int b(View view) {
        return this.f278657a.I;
    }

    @Override // w83.b
    public void c(View view, int i16) {
        m2.j("MicroMsg.MultiTaskViewGroup", "onViewCaptured", null);
        this.f278657a.h();
    }

    @Override // w83.b
    public void d(int i16) {
        e eVar = this.f278657a;
        if (eVar.getMDragHelper() != null) {
            w83.d mDragHelper = eVar.getMDragHelper();
            if (mDragHelper != null && mDragHelper.f389814a == 0) {
                View view = eVar.D;
                eVar.B = eVar.e(view != null ? view.getLeft() : 0);
                eVar.c();
                float f16 = eVar.B;
                if (f16 == 1.0f) {
                    eVar.l();
                    eVar.setPanelStateInternal(c.f278651d);
                    return;
                }
                if (f16 == 0.0f) {
                    eVar.setPanelStateInternal(c.f278652e);
                    return;
                }
                if (f16 >= 0.0f) {
                    eVar.l();
                    if (eVar.f278662g) {
                        eVar.setPanelStateInternal(c.f278653f);
                        return;
                    } else if (eVar.B <= 0.3f) {
                        eVar.setPanelStateInternal(c.f278652e);
                        return;
                    } else {
                        eVar.setPanelStateInternal(c.f278651d);
                        return;
                    }
                }
                eVar.setPanelStateInternal(c.f278654g);
                View view2 = eVar.D;
                if (view2 == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/multitask/ui/base/MultiTaskPanelLayout$ViewDragCallback", "onViewDragStateChanged", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/multitask/ui/base/MultiTaskPanelLayout$ViewDragCallback", "onViewDragStateChanged", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    @Override // w83.b
    public void e(View view, int i16, int i17, int i18, int i19) {
        if (view != null) {
            view.toString();
        }
        e eVar = this.f278657a;
        e.a(eVar, i16);
        eVar.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00df  */
    @Override // w83.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(android.view.View r10, float r11, float r12, float r13, float r14) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j93.d.f(android.view.View, float, float, float, float):void");
    }

    @Override // w83.b
    public void g(float f16, float f17, int i16, int i17, int i18, int i19) {
        MultiTaskContainerView multiTaskContainerView;
        e eVar = this.f278657a;
        float f18 = eVar.B;
        synchronized (eVar.f278665m) {
            Iterator it = eVar.f278665m.iterator();
            while (it.hasNext()) {
                MultiTaskUIC multiTaskUIC = (MultiTaskUIC) ((b) it.next());
                if ((!multiTaskUIC.M3()) && (multiTaskContainerView = multiTaskUIC.f141783q) != null) {
                    multiTaskContainerView.f141762h = f18;
                    multiTaskContainerView.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    @Override // w83.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean h(android.view.View r7, int r8) {
        /*
            Method dump skipped, instructions count: 200
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j93.d.h(android.view.View, int):boolean");
    }

    @Override // tw4.d
    public void onComplete(boolean z16) {
    }
}

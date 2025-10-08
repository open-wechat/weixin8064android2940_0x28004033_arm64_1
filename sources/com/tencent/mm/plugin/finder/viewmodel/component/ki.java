package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.vas.VASCommonFragment;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class ki extends UIComponent implements pp2.u6 {

    /* renamed from: d, reason: collision with root package name */
    public bo2.q f126902d;

    /* renamed from: e, reason: collision with root package name */
    public Fragment f126903e;

    /* renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArrayList f126904f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126904f = new CopyOnWriteArrayList();
    }

    public static bo2.q E3(ki kiVar, Fragment fragment, ViewGroup viewGroup, fi factory, int i16, Object obj) {
        ViewGroup viewGroup2;
        boolean z16;
        co2.i centerComponent;
        if ((i16 & 2) != 0) {
            viewGroup = null;
        }
        if ((i16 & 4) != 0) {
            factory = new fi();
        }
        kiVar.getClass();
        kotlin.jvm.internal.o.g(fragment, "fragment");
        kotlin.jvm.internal.o.g(factory, "factory");
        if (viewGroup == null) {
            View decorView = kiVar.getActivity().getWindow().getDecorView();
            viewGroup2 = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
            if (viewGroup2 == null) {
                return null;
            }
        } else {
            viewGroup2 = viewGroup;
        }
        bo2.q qVar = kiVar.f126902d;
        View viewA = (qVar == null || (centerComponent = qVar.getCenterComponent()) == null) ? null : centerComponent.a();
        ViewGroup frameLayout = viewA instanceof ViewGroup ? (ViewGroup) viewA : null;
        if (frameLayout == null) {
            frameLayout = new FrameLayout(kiVar.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setId(R.id.f41079eh4);
            frameLayout.setBackgroundColor(frameLayout.getContext().getResources().getColor(R.color.a9e));
            z16 = true;
        } else {
            z16 = false;
        }
        bo2.q qVar2 = kiVar.f126902d;
        if (qVar2 != null && z16) {
            qVar2.setCenterComponent(new co2.c(frameLayout));
        }
        if (kiVar.f126902d == null || viewGroup != null) {
            bo2.a aVar = new bo2.a();
            aVar.f17177d = factory.b(kiVar.getContext());
            co2.i component = factory.a(kiVar.getContext());
            kotlin.jvm.internal.o.g(component, "component");
            aVar.f17178e = component;
            aVar.f17179f = new co2.c(frameLayout);
            aVar.a(new ei(kiVar));
            Activity context = kiVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            aVar.f17180g = new co2.b(context, true);
            kiVar.f126902d = aVar.c(viewGroup2);
        }
        VASCommonFragment vASCommonFragment = fragment instanceof VASCommonFragment ? (VASCommonFragment) fragment : null;
        if (vASCommonFragment != null) {
            vASCommonFragment.V(new ii(kiVar));
        }
        bo2.q qVar3 = kiVar.f126902d;
        if (qVar3 != null) {
            qVar3.setOnDrawerClose(new ji(kiVar));
        }
        frameLayout.removeAllViews();
        androidx.fragment.app.i2 i2VarBeginTransaction = kiVar.getActivity().getSupportFragmentManager().beginTransaction();
        i2VarBeginTransaction.k(R.id.f41079eh4, fragment, null);
        i2VarBeginTransaction.f();
        kiVar.f126903e = fragment;
        return kiVar.f126902d;
    }

    public final void B3(w65.d onOpenDrawerListener) {
        kotlin.jvm.internal.o.g(onOpenDrawerListener, "onOpenDrawerListener");
        this.f126904f.add(onOpenDrawerListener);
    }

    public final void C3() throws Resources.NotFoundException {
        bo2.q qVar = this.f126902d;
        if (qVar != null) {
            FinderDraggableLayout.b(qVar, false, null, false, null, 15, null);
        }
    }

    public final bo2.q D3(View customContent) {
        int i16;
        kotlin.jvm.internal.o.g(customContent, "customContent");
        View decorView = getActivity().getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup == null) {
            return null;
        }
        Context context = getContext();
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        int iC = com.tencent.mm.ui.nk.c(context);
        Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            i16 = i18 - iC;
        } else {
            if (i18 >= i17) {
                i17 = i18;
            }
            i16 = i17 - iC;
        }
        float fA = i16 * eo2.a.f222480a.a(getContext());
        bo2.q qVar = this.f126902d;
        if (qVar != null) {
            if (qVar != null) {
                qVar.setCenterComponent(new co2.c(customContent));
            }
            bo2.q qVar2 = this.f126902d;
            if (qVar2 != null) {
                qVar2.setExpandHeight(fA);
            }
        }
        if (this.f126902d == null) {
            bo2.a aVar = new bo2.a();
            aVar.f17177d = fA;
            aVar.f17178e = new co2.g(getContext(), 0, 0, 0, false, false, 62, null);
            aVar.f17179f = new co2.c(customContent);
            aVar.a(new ei(this));
            aVar.f17180g = new co2.b(getContext(), true);
            this.f126902d = aVar.c(viewGroup);
        }
        bo2.q qVar3 = this.f126902d;
        if (qVar3 != null) {
            qVar3.setOnDrawerClose(new gi(this));
        }
        bo2.q qVar4 = this.f126902d;
        if (qVar4 != null) {
            FinderDraggableLayout.m(qVar4, false, 1, null);
        }
        return this.f126902d;
    }

    public final void F3(w65.d onOpenDrawerListener) {
        kotlin.jvm.internal.o.g(onOpenDrawerListener, "onOpenDrawerListener");
        this.f126904f.remove(onOpenDrawerListener);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws Resources.NotFoundException {
        bo2.q qVar = this.f126902d;
        if (!(qVar != null ? qVar.isDrawerOpen : false)) {
            return super.onBackPressed();
        }
        C3();
        return true;
    }
}

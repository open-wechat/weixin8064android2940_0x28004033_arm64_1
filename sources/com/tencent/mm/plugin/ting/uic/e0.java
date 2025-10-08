package com.tencent.mm.plugin.ting.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y0;

/* loaded from: classes9.dex */
public final class e0 extends UIComponent implements i {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f164788d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f164788d = oh5.h.a(new a0(activity));
    }

    public final ArrayList B3() {
        return (ArrayList) ((oh5.n) this.f164788d).getValue();
    }

    @Override // com.tencent.mm.plugin.ting.uic.i
    public void P(p74.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        Iterator it = B3().iterator();
        while (it.hasNext()) {
            ((i) it.next()).P(listener);
        }
    }

    @Override // com.tencent.mm.plugin.ting.uic.i
    public Object d(boolean z16, boolean z17, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        kotlinx.coroutines.l.d(y0.b(), null, null, new b0(this, nVar, z16, null), 3, null);
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    @Override // com.tencent.mm.plugin.ting.uic.i
    public void k0(p74.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        Iterator it = B3().iterator();
        while (it.hasNext()) {
            ((i) it.next()).k0(listener);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (getActivity() instanceof androidx.activity.j) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type androidx.activity.OnBackPressedDispatcherOwner");
            activity.getOnBackPressedDispatcher().b(new d0(this));
        }
    }

    @Override // com.tencent.mm.plugin.ting.uic.i
    public void x0(p74.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        Iterator it = B3().iterator();
        while (it.hasNext()) {
            ((i) it.next()).x0(listener);
        }
    }

    @Override // com.tencent.mm.plugin.ting.uic.i
    public void y2(p74.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        Iterator it = B3().iterator();
        while (it.hasNext()) {
            ((i) it.next()).y2(listener);
        }
    }
}

package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class za extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jb f113779d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(jb jbVar, Continuation continuation) {
        super(2, continuation);
        this.f113779d = jbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new za(this.f113779d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((za) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        xd2.p pVar;
        List list;
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        tb2.e eVar = this.f113779d.H;
        if (eVar == null || (list = ((zd2.d4) eVar.a(zd2.d4.class)).f443714w) == null) {
            pVar = null;
        } else {
            jb jbVar = this.f113779d;
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422719a, ((zd2.v0) jbVar.H.a(zd2.v0.class)).k5())) {
                        break;
                    }
                }
            }
            pVar = (xd2.p) next;
        }
        boolean z16 = pVar != null;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f113779d.K, "[onRightClick] chooseVisitorRole linking", null);
            Context context = this.f113779d.f111497e;
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eij);
            b4Var.c();
        }
        return Boolean.valueOf(z16);
    }
}

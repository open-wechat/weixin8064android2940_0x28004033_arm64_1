package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import com.tencent.mm.R;
import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class y0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f196212d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f196213e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f196214f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h2 f196215g;

    public y0(List list, d1 d1Var, HashMap map, h2 h2Var) {
        this.f196212d = list;
        this.f196213e = d1Var;
        this.f196214f = map;
        this.f196215g = h2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        fs2.u uVar = (fs2.u) obj;
        d1 d1Var = this.f196213e;
        String string = d1Var.getActivity().getString(R.string.ffp);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        List listI3 = d1.I3(d1Var, 1, false, uVar, string);
        List list = this.f196212d;
        list.addAll(listI3);
        this.f196214f.put(new Integer(1), uVar);
        Object objEmit = this.f196215g.emit(list, continuation);
        return objEmit == uh5.a.f373049d ? objEmit : oh5.f0.f319900a;
    }
}

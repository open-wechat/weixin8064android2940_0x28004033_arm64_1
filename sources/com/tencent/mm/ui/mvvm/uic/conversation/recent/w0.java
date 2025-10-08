package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import com.tencent.mm.R;
import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class w0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f196200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f196201e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f196202f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h2 f196203g;

    public w0(List list, d1 d1Var, HashMap map, h2 h2Var) {
        this.f196200d = list;
        this.f196201e = d1Var;
        this.f196202f = map;
        this.f196203g = h2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        fs2.u uVar = (fs2.u) obj;
        d1 d1Var = this.f196201e;
        String string = d1Var.getActivity().getString(R.string.ffq);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        List listI3 = d1.I3(d1Var, 0, true, uVar, string);
        List list = this.f196200d;
        list.addAll(listI3);
        this.f196202f.put(new Integer(0), uVar);
        Object objEmit = this.f196203g.emit(list, continuation);
        return objEmit == uh5.a.f373049d ? objEmit : oh5.f0.f319900a;
    }
}

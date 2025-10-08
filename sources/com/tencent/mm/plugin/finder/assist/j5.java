package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import pp2.xa;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes.dex */
public final class j5 implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f96790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f96791e;

    public j5(di5.a aVar, Context context) {
        this.f96790d = aVar;
        this.f96791e = context;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) throws Resources.NotFoundException {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        if (ret.getInteger(1) == 0) {
            di5.a aVar = this.f96790d;
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        Context context = this.f96791e;
        String string = context.getResources().getString(R.string.f47844lk5);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        tw4.u7.m(context, string);
    }
}

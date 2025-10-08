package com.tencent.mm.plugin.emoji.model;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.List;
import kotlin.coroutines.Continuation;
import rg0.j1;

/* loaded from: classes7.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Context f92176a;

    /* renamed from: b, reason: collision with root package name */
    public final List f92177b;

    /* renamed from: c, reason: collision with root package name */
    public final String f92178c;

    /* renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f92179d;

    /* renamed from: e, reason: collision with root package name */
    public r3 f92180e;

    public l(Context context, List groupList) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(groupList, "groupList");
        this.f92176a = context;
        this.f92177b = groupList;
        this.f92178c = "MicroMsg.EmojiGroupRemove";
        this.f92179d = kotlinx.coroutines.y0.b();
    }

    public final Object a(String str, Continuation continuation) {
        m2.j(this.f92178c, "removeOne: " + str, null);
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        du1.w wVar = new du1.w(str, 2);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = new h(h0Var, wVar, this, str, rVar);
        j1.n().f345592b.a(413, (com.tencent.mm.modelbase.u0) h0Var.f292782d);
        rVar.l(new i(h0Var));
        j1.n().f345592b.g(wVar);
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}

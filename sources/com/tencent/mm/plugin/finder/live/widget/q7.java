package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class q7 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u7 f112897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od2.j1 f112898e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(u7 u7Var, od2.j1 j1Var) {
        super(3);
        this.f112897d = u7Var;
        this.f112898e = j1Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z16;
        View view = (View) obj;
        ((Number) obj2).intValue();
        qb2.ee musicItem = (qb2.ee) obj3;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(musicItem, "musicItem");
        Iterator it = this.f112898e.f318284f.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            if (((qb2.ee) it.next()).f334314d) {
                z16 = true;
                break;
            }
        }
        this.f112897d.R(z16);
        return oh5.f0.f319900a;
    }
}

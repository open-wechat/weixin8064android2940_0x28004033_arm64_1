package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class v5 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y5 f113388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od2.r f113389e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(y5 y5Var, od2.r rVar) {
        super(3);
        this.f113388d = y5Var;
        this.f113389e = rVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z16;
        View view = (View) obj;
        ((Number) obj2).intValue();
        qb2.be musicItem = (qb2.be) obj3;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(musicItem, "musicItem");
        Iterator it = this.f113389e.f318505g.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            if (((qb2.be) it.next()).f334210e) {
                z16 = true;
                break;
            }
        }
        this.f113388d.Q(z16);
        return oh5.f0.f319900a;
    }
}

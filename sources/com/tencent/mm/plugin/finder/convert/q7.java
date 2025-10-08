package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI32;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class q7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98625d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(c75.s0 s0Var) {
        super(1);
        this.f98625d = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Intent i16 = (Intent) obj;
        kotlin.jvm.internal.o.g(i16, "i");
        c75.s0 s0Var = this.f98625d;
        i16.setClass(s0Var.f20431e, OccupyFinderUI32.class);
        Context context = s0Var.f20431e;
        if (context != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(i16);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFriendLikeConvert$onBindViewHolder$1$1", "invoke", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/convert/FinderFeedFriendLikeConvert$onBindViewHolder$1$1", "invoke", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return oh5.f0.f319900a;
    }
}

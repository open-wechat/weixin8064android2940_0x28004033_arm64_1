package com.tencent.mm.plugin.finder.presenter.contract;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI31;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI32;
import di5.l;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/Intent;", "it", "Loh5/f0;", "invoke", "(Landroid/content/Intent;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class FinderMsgContract$jumWxProfile$dialog$1 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f116031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f116032e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgContract$jumWxProfile$dialog$1(boolean z16, Context context) {
        super(1);
        this.f116031d = z16;
        this.f116032e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Intent it = (Intent) obj;
        o.g(it, "it");
        boolean z16 = this.f116031d;
        Context context = this.f116032e;
        if (z16) {
            it.setClass(context, OccupyFinderUI31.class);
        } else {
            it.setClass(context, OccupyFinderUI32.class);
        }
        Context context2 = this.f116032e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(it);
        Collections.reverse(arrayList);
        a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$jumWxProfile$dialog$1", "invoke", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        a.f(context2, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$jumWxProfile$dialog$1", "invoke", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return f0.f319900a;
    }
}

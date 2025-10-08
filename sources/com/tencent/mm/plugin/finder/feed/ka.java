package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class ka extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ la f101317d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f101318e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(la laVar, ArrayList arrayList) {
        super(0);
        this.f101317d = laVar;
        this.f101318e = arrayList;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        la laVar = this.f101317d;
        int i16 = laVar.f101410m;
        MMActivity context = laVar.f103190d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null) {
            al2 al2VarJ3 = jzVar.J3();
            int i17 = jzVar.f126823d;
            com.tencent.mm.plugin.finder.extension.reddot.p9 p9Var = com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a;
            if (i16 == 1) {
                p9Var.h(2, al2VarJ3, i17, false);
            } else if (i16 == 3) {
                p9Var.g(2, al2VarJ3, i17, false);
            } else if (i16 == 4) {
                p9Var.j(2, al2VarJ3, i17, false);
            }
        }
        FinderTimelineFeedLoader finderTimelineFeedLoader = (FinderTimelineFeedLoader) laVar.f103191e;
        int i18 = FinderTimelineFeedLoader.A;
        finderTimelineFeedLoader.g(this.f101318e, null, null, false);
        return oh5.f0.f319900a;
    }
}

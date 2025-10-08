package com.tencent.mm.plugin.finder.live.ui.at;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.storage.d3;

/* loaded from: classes.dex */
public class o extends com.tencent.mm.plugin.finder.ui.at.k {
    public final oh5.g B;
    public final oh5.g C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, Boolean bool, com.tencent.mm.plugin.finder.ui.at.a callback) {
        super(context, bool, callback);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.B = oh5.h.a(m.f109362d);
        this.C = oh5.h.a(new n(this));
        UpdateSearchIndexAtOnceEvent updateSearchIndexAtOnceEvent = new UpdateSearchIndexAtOnceEvent();
        updateSearchIndexAtOnceEvent.f52264g.f212357a = 0L;
        updateSearchIndexAtOnceEvent.e();
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.k
    public c75.s C() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.live.ui.at.FinderLiveAtSomeoneDialog$buildItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return type != 2 ? type != 4 ? new q(this.this$0.f121219r) : new p(this.this$0.f121219r) : new t(this.this$0.f121219r);
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.k
    public String D(d3 ct5) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(ct5, "ct");
        if (kotlin.jvm.internal.o.b(ct5.h1(), "notify@all")) {
            String string = getContext().getResources().getString(R.string.f47375d63);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        String strK2 = ct5.k2();
        kotlin.jvm.internal.o.d(strK2);
        return strK2;
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.k
    public void E() {
        View viewFindViewById;
        super.E();
        View view = this.f341335i;
        if (view == null || (viewFindViewById = view.findViewById(R.id.mdb)) == null) {
            return;
        }
        viewFindViewById.setBackgroundResource(R.drawable.f38333vv);
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.k
    public qb3.a F() {
        return (qb3.a) ((oh5.n) this.B).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.k
    public qb3.b G() {
        return (FinderLiveAtSomeoneSearchDataSource) ((oh5.n) this.C).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.k
    public int H() {
        return R.layout.anv;
    }
}

package com.tencent.mm.plugin.finder.ui.at;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class p extends k {
    public final oh5.g B;
    public final oh5.g C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, Boolean bool, y2 recentAtStorageKey, a callback) {
        super(context, bool, callback);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(recentAtStorageKey, "recentAtStorageKey");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.B = oh5.h.a(new n(recentAtStorageKey));
        this.C = oh5.h.a(new o(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.k
    public c75.s C() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.ui.at.FinderAtSomeoneDialog$buildItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return type != 2 ? type != 4 ? new r(this.this$0.f121219r) : new q(this.this$0.f121219r) : new v(this.this$0.f121219r);
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.k
    public String D(d3 ct5) {
        kotlin.jvm.internal.o.g(ct5, "ct");
        String strK2 = ct5.k2();
        kotlin.jvm.internal.o.f(strK2, "getDisplayNick(...)");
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
        return (FinderAtSomeoneSearchDataSource) ((oh5.n) this.C).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.k
    public int H() {
        return R.layout.ae6;
    }

    @Override // r05.d
    public int x() {
        Point pointB = nk.b(a3.f181960a);
        int i16 = pointB.x;
        int i17 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!z16) {
            if (i17 >= i16) {
                i16 = i17;
            }
            i17 = i16;
        }
        return (int) ((i17 * 0.25d) - nk.h(getContext()));
    }

    @Override // com.tencent.mm.plugin.finder.ui.at.k, r05.d
    public void z() {
        s().f(1);
        super.z();
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.f50028ot);
        }
    }
}

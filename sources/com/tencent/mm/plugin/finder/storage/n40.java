package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class n40 extends jd0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f120076a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f120077b = oh5.h.a(m40.f120022d);

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f120078c = oh5.h.a(k40.f119906d);

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f120079d = oh5.h.a(new l40(this));

    public n40(boolean z16, int i16) {
        this.f120076a = z16;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(final di5.l lVar) {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.storage.FinderMemberPreviewVideoConfig$getItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                c75.r rVar;
                if (type == 2) {
                    n40 n40Var = this.this$0;
                    return new i40(n40Var.f120076a, n40Var.g(), this.this$0.f());
                }
                if (type == 4) {
                    n40 n40Var2 = this.this$0;
                    return new i40(n40Var2.f120076a, n40Var2.g(), this.this$0.f());
                }
                if (type == 9) {
                    n40 n40Var3 = this.this$0;
                    return new i40(n40Var3.f120076a, n40Var3.g(), this.this$0.f());
                }
                switch (type) {
                    case -17:
                        n40 n40Var4 = this.this$0;
                        return new com.tencent.mm.plugin.finder.convert.xm(n40Var4.f120076a, null, n40Var4.g(), this.this$0.f(), 2, null);
                    case -16:
                        this.this$0.getClass();
                        return new com.tencent.mm.plugin.finder.convert.zm(206, this.this$0.g(), this.this$0.f(), ((Number) ((oh5.n) this.this$0.f120078c).getValue()).floatValue(), true, false);
                    case -15:
                        this.this$0.getClass();
                        return new com.tencent.mm.plugin.finder.convert.zm(206, this.this$0.g(), this.this$0.f(), ((Number) ((oh5.n) this.this$0.f120078c).getValue()).floatValue(), true, false);
                    default:
                        di5.l lVar2 = lVar;
                        return (lVar2 == null || (rVar = (c75.r) lVar2.invoke(Integer.valueOf(type))) == null) ? new com.tencent.mm.plugin.finder.convert.l2() : rVar;
                }
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public androidx.recyclerview.widget.m2 c() {
        return new j40();
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public RecyclerView.LayoutManager d(final Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new GridLayoutManager(context) { // from class: com.tencent.mm.plugin.finder.storage.FinderMemberPreviewVideoConfig$getLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            /* renamed from: canScrollVertically */
            public boolean getF116385r() {
                return false;
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public androidx.recyclerview.widget.v2 e(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        return null;
    }

    public final int f() {
        return ((Number) ((oh5.n) this.f120079d).getValue()).intValue();
    }

    public final int g() {
        return ((Number) ((oh5.n) this.f120077b).getValue()).intValue();
    }
}

package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.HashMap;
import wq4.so2;

/* loaded from: classes2.dex */
public final class g60 extends UIComponent implements com.tencent.mm.modelbase.u0 {

    /* renamed from: g, reason: collision with root package name */
    public static final HashMap f126426g;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f126427d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f126428e;

    /* renamed from: f, reason: collision with root package name */
    public int f126429f;

    static {
        new c60(null);
        f126426g = new HashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g60(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126427d = oh5.h.a(new e60(this));
        this.f126428e = oh5.h.a(new f60(this));
        this.f126429f = -1;
    }

    public final RecyclerView B3() {
        return (RecyclerView) ((oh5.n) this.f126427d).getValue();
    }

    public final int C3() {
        return ((Number) ((oh5.n) this.f126428e).getValue()).intValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        rg0.j1.d().a(3901, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        if (B3() == null) {
            return;
        }
        Context context = B3().getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        h42.c cVarO3 = ((jz) d05.z.f207384a.a((MMActivity) context).a(jz.class)).O3(C3());
        if (cVarO3 != null) {
            cVarO3.a(new d60(this));
        }
        f126426g.put(Integer.valueOf(C3()), 0L);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        rg0.j1.d().s(3901, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.network.v0 reqResp;
        if (i16 == 0 && i17 == 0) {
            Object reqObj = (n1Var == null || (reqResp = n1Var.getReqResp()) == null) ? null : reqResp.getReqObj();
            if ((reqObj instanceof so2) && ((so2) reqObj).getInteger(11) == C3()) {
                this.f126429f = -1;
                f126426g.put(Integer.valueOf(C3()), 0L);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.StreamPartialExposeUIC", "[onSceneEnd] tabType=" + C3() + " reset", null);
            }
        }
    }
}

package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import wq4.nn0;

/* loaded from: classes2.dex */
public final class m8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s8 f101494d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f101495e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(s8 s8Var, BaseFinderFeed baseFinderFeed) {
        super(1);
        this.f101494d = s8Var;
        this.f101495e = baseFinderFeed;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strO0;
        int i16;
        r0 r0Var;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        s8 s8Var = this.f101494d;
        String str = s8Var.I;
        if (fVar != null && str != null) {
            ff2.f.f228669a.g(str, fVar);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        String str2 = "";
        BaseFinderFeed baseFinderFeed = this.f101495e;
        if (fVar != null && (i16 = fVar.f66520a) == 0 && i16 == 0 && ff2.f.f228669a.d(Integer.valueOf(((nn0) fVar.f66523d).f405819e))) {
            ym2.b0 b0Var = s8Var.f101378o.f424997n;
            if (b0Var != null) {
                b0Var.o("memberVideo", false, true);
            }
            if (s8Var.A != 0 && (r0Var = s8Var.f101373g) != null && (recyclerView = r0Var.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyItemChanged(0, new oh5.l(53, Long.valueOf(s8Var.A)));
            }
            r0 r0Var2 = s8Var.f101373g;
            v8 v8Var = r0Var2 instanceof v8 ? (v8) r0Var2 : null;
            if (v8Var != null) {
                String str3 = s8Var.I;
                if (str3 == null) {
                    b32.s1 contact = baseFinderFeed.getContact();
                    strO0 = contact != null ? contact.O0() : null;
                    if (strO0 != null) {
                        str2 = strO0;
                    }
                } else {
                    str2 = str3;
                }
                v8Var.w(false, false, str2, baseFinderFeed);
                return f0Var;
            }
        } else {
            r0 r0Var3 = s8Var.f101373g;
            v8 v8Var2 = r0Var3 instanceof v8 ? (v8) r0Var3 : null;
            if (v8Var2 != null) {
                String str4 = s8Var.I;
                if (str4 == null) {
                    b32.s1 contact2 = baseFinderFeed.getContact();
                    strO0 = contact2 != null ? contact2.O0() : null;
                    if (strO0 != null) {
                        str2 = strO0;
                    }
                } else {
                    str2 = str4;
                }
                v8Var2.w(true, true, str2, baseFinderFeed);
                return f0Var;
            }
        }
        return null;
    }
}

package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class n implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f129367d;

    public n(v0 v0Var) {
        this.f129367d = v0Var;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        v0 v0Var = this.f129367d;
        if (!v0Var.f223646d || str.equals("*") || str.equals("chatroomname") || v0Var.f129465m.containsKey(str)) {
            return;
        }
        ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(65556, new b0(v0Var, str));
    }
}

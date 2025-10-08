package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import hl.i1;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class d1 extends ob3.a {

    /* renamed from: d */
    public final oh5.g f196140d;

    /* renamed from: e */
    public final ArrayList f196141e;

    /* renamed from: f */
    public final oh5.g f196142f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f196140d = oh5.h.a(u0.f196196d);
        this.f196141e = new ArrayList();
        this.f196142f = oh5.h.a(new c1(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List I3(com.tencent.mm.ui.mvvm.uic.conversation.recent.d1 r32, int r33, boolean r34, fs2.u r35, java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.mvvm.uic.conversation.recent.d1.I3(com.tencent.mm.ui.mvvm.uic.conversation.recent.d1, int, boolean, fs2.u, java.lang.String):java.util.List");
    }

    public static final i1 J3(d1 d1Var) {
        return (i1) ((oh5.n) d1Var.f196142f).getValue();
    }

    public final void K3(x25.l0 state) {
        kotlin.jvm.internal.o.g(state, "state");
        m2.j("MicroMsg.RecentConversationSearchUIC", "stopSearch", null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        if (!state.e()) {
            mMActivity.showOptionMenu(true);
        }
        ArrayList arrayList = this.f196141e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
        }
        arrayList.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new v0(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ArrayList arrayList = this.f196141e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
        }
        arrayList.clear();
    }
}

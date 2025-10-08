package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class mr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f107471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f107472e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr(nr nrVar, String str) {
        super(0);
        this.f107471d = nrVar;
        this.f107472e = str;
    }

    @Override // di5.a
    public Object invoke() {
        nr nrVar = this.f107471d;
        boolean zRequestFocus = nrVar.f107632y.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) nrVar.f3734d.getContext().getSystemService("input_method");
        Boolean boolValueOf = inputMethodManager != null ? Boolean.valueOf(inputMethodManager.showSoftInput(nrVar.f107632y, 0)) : null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "[showKVB] imm:" + inputMethodManager + ", result:" + boolValueOf + ", inputEtFocused:" + zRequestFocus, null);
        if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.FALSE)) {
            ah0.z.a(np2.b.f313277b, "finder_live_show_soft_input_failed", false, null, null, false, false, new lr(this.f107472e), 60, null);
            Context context = nrVar.T;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context).showVKB();
        }
        ac2.l.f2427a.b(ac2.a.f2364n);
        return oh5.f0.f319900a;
    }
}

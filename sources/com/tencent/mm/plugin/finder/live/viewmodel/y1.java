package com.tencent.mm.plugin.finder.live.viewmodel;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class y1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ e2 f111067d;

    public y1(e2 e2Var) {
        this.f111067d = e2Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        Editable text;
        e2 e2Var = this.f111067d;
        EditText editText = e2Var.f110609n;
        String string = (editText == null || (text = editText.getText()) == null) ? null : text.toString();
        e2Var.f110613r = string == null ? "" : string;
        boolean z16 = true;
        boolean z17 = string == null || string.length() == 0;
        ArrayList arrayList = e2Var.f110616u;
        if (z17) {
            arrayList.clear();
            ArrayList arrayList2 = new ArrayList();
            od2.f fVar = e2Var.f110617v;
            fVar.getClass();
            ArrayList arrayList3 = fVar.f318105d;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            fVar.f318107f = "";
            fVar.notifyDataSetChanged();
            e2.a(e2Var, true);
            return;
        }
        e2.a(e2Var, false);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveSearchUIC", "loadSearchData query:" + e2Var.f110613r, null);
        TextView textView = e2Var.f110610o;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = e2Var.f110611p;
        if (view != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC", "loadSearchData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC", "loadSearchData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        arrayList.clear();
        e2Var.f110614s = "";
        e2Var.f110615t = false;
        String str = e2Var.f110613r;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        com.tencent.mm.plugin.finder.assist.x2.f97169a.g(6, e2Var.f110613r);
        e2Var.f110612q = new g32.c5(e2Var.f110613r, e2Var.f110614s, 0, null, 12, null);
        rg0.j1.d().g(e2Var.f110612q);
        rg0.j1.d().a(4140, e2Var);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}

package com.tencent.mm.plugin.finder.feed.ui;

import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class jn implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI39 f104462d;

    public jn(OccupyFinderUI39 occupyFinderUI39) {
        this.f104462d = occupyFinderUI39;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 == 6) {
            int i17 = OccupyFinderUI39.f103882z;
            OccupyFinderUI39 occupyFinderUI39 = this.f104462d;
            occupyFinderUI39.V6().clearFocus();
            String string = wk5.n0.q0(occupyFinderUI39.V6().getText().toString()).toString();
            if (!(!wk5.n0.K(string))) {
                string = null;
            }
            if (string != null) {
                Object systemService = occupyFinderUI39.getSystemService("input_method");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).hideSoftInputFromWindow(occupyFinderUI39.V6().getWindowToken(), 0);
                occupyFinderUI39.V6().setText("");
                od2.k8 k8Var = occupyFinderUI39.f103887w;
                k8Var.getClass();
                ArrayList arrayList = (ArrayList) k8Var.f318339e;
                arrayList.add(string);
                k8Var.notifyItemInserted(arrayList.size());
                occupyFinderUI39.X6(k8Var.getItemCount());
                kotlinx.coroutines.l.d(us4.m.b(occupyFinderUI39), null, null, new en(occupyFinderUI39, string, null), 3, null);
                return true;
            }
        }
        return false;
    }
}

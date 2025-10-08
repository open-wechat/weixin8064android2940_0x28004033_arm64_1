package com.tencent.mm.plugin.finder.live.viewmodel;

import android.text.Editable;
import android.widget.EditText;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.cy2;

/* loaded from: classes7.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f110903d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(s1 s1Var) {
        super(0);
        this.f110903d = s1Var;
    }

    @Override // di5.a
    public Object invoke() {
        s1 s1Var = this.f110903d;
        boolean z16 = true;
        if (!s1Var.f110929o.isEmpty()) {
            List listI0 = ph5.n0.I0(s1Var.f110929o, 8);
            ArrayList arrayList = new ArrayList(ph5.d0.q(listI0, 10));
            Iterator it = listI0.iterator();
            while (it.hasNext()) {
                arrayList.add(new qd2.k((cy2) it.next()));
            }
            od2.c cVar = s1Var.f110930p;
            cVar.getClass();
            ArrayList arrayList2 = cVar.f318033d;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            cVar.notifyDataSetChanged();
            EditText editText = s1Var.f110927m;
            if (editText == null) {
                kotlin.jvm.internal.o.o("editText");
                throw null;
            }
            Editable text = editText.getText();
            String string = text != null ? text.toString() : null;
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (z16 && cVar.getItemCount() > 0) {
                LinearLayout linearLayout = s1Var.f110925h;
                if (linearLayout == null) {
                    kotlin.jvm.internal.o.o("container");
                    throw null;
                }
                linearLayout.setVisibility(0);
            }
        }
        return oh5.f0.f319900a;
    }
}

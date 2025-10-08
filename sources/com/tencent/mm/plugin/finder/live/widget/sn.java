package com.tencent.mm.plugin.finder.live.widget;

import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.th1;

/* loaded from: classes3.dex */
public final class sn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ un f113143d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn(un unVar) {
        super(0);
        this.f113143d = unVar;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList;
        un unVar = this.f113143d;
        unVar.f113329f.clear();
        ArrayList arrayList2 = unVar.f113330g;
        synchronized (arrayList2) {
            arrayList = new ArrayList(ph5.d0.q(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(new ga2.e((th1) it.next()));
            }
        }
        unVar.f113329f.addAll(arrayList);
        androidx.recyclerview.widget.c2 adapter = unVar.f113327d.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        if (unVar.f113329f.size() > 0) {
            int size = unVar.f113329f.size();
            ViewGroup viewGroup = unVar.f113325b;
            if (size > 0) {
                viewGroup.setVisibility(0);
            } else {
                viewGroup.setVisibility(8);
            }
            unVar.f113326c.c();
        } else {
            unVar.f113325b.setVisibility(8);
            unVar.f113326c.d();
        }
        ViewGroup viewGroup2 = unVar.f113325b;
        String string = viewGroup2.getContext().getString(R.string.f47370m32);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = viewGroup2.getContext().getString(R.string.f47369m31, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        int I = wk5.n0.I(string2, string, 0, false, 6, null);
        if (I >= 0 && string.length() + I <= string2.length()) {
            spannableString.setSpan(new qn(unVar), I, string.length() + I, 33);
        }
        TextView textView = unVar.f113328e;
        textView.setText(spannableString);
        textView.setHighlightColor(viewGroup2.getContext().getResources().getColor(android.R.color.transparent));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        s65.a1.h(textView, new rn());
        return oh5.f0.f319900a;
    }
}

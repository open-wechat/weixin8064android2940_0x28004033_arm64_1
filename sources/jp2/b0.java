package jp2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import gf5.h4;
import gf5.m4;
import java.util.ArrayList;
import java.util.LinkedList;
import ph5.d0;
import s00.x0;

/* loaded from: classes9.dex */
public final class b0 extends b {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f281708d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Context context, z config) {
        super(context, q.f281753f, config);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(config, "config");
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTextColor(is4.a.d(context, R.color.a0c));
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        this.f281708d = textView;
    }

    @Override // jp2.b
    public View b(m4 item) {
        kotlin.jvm.internal.o.g(item, "item");
        c cVar = this.f281707c.f281778f;
        a0 a0Var = cVar instanceof a0 ? (a0) cVar : null;
        if (a0Var == null) {
            a0Var = new a0(1, 0.0f);
        }
        TextView textView = this.f281708d;
        if (a0Var.f281703a == 2) {
            textView.setMaxLines(2);
            textView.setMinLines(2);
        } else {
            int i16 = item.Y;
            textView.setMaxLines(i16 > 0 ? i16 : 2);
            textView.setMinLines(0);
        }
        textView.setLineSpacing(is4.a.a(this.f281705a, a0Var.f281704b), 1.0f);
        bv4.m mVarC = n0.c(x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        x0 x0Var = (x0) mVarC;
        LinkedList<h4> linkedList = item.V;
        kotlin.jvm.internal.o.f(linkedList, "getIconImgs(...)");
        ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
        for (h4 h4Var : linkedList) {
            arrayList.add(h4Var.f240552g[1] ? h4Var.f240549d : "");
        }
        ArrayList arrayList2 = new ArrayList(d0.q(linkedList, 10));
        for (h4 h4Var2 : linkedList) {
            arrayList2.add(Float.valueOf((h4Var2.f240550e * 1.0f) / h4Var2.f240551f));
        }
        String title = item.getTitle();
        x0.fd(x0Var, textView, arrayList, arrayList2, title == null ? "" : title, 0, true, 16, null);
        bv4.m mVarC2 = n0.c(x0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        x0 x0Var2 = (x0) mVarC2;
        String strA = a();
        kotlinx.coroutines.x0 x0VarA = us4.m.a(textView);
        ArrayList arrayList3 = new ArrayList(d0.q(linkedList, 10));
        for (h4 h4Var3 : linkedList) {
            arrayList3.add(h4Var3.f240552g[1] ? h4Var3.f240549d : "");
        }
        String title2 = item.getTitle();
        x0.Ae(x0Var2, strA, x0VarA, textView, arrayList3, title2 == null ? "" : title2, true, false, true, true, 0, 0, null, null, 7680, null);
        return textView;
    }
}

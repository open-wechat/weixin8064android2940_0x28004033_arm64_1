package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public final class m7 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ p7 f112489d;

    /* renamed from: e */
    public final /* synthetic */ View f112490e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(p7 p7Var, View view) {
        super(3);
        this.f112489d = p7Var;
        this.f112490e = view;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        List songInfoList = (List) obj2;
        LinkedList unComplianceList = (LinkedList) obj3;
        kotlin.jvm.internal.o.g(songInfoList, "songInfoList");
        kotlin.jvm.internal.o.g(unComplianceList, "unComplianceList");
        p7 p7Var = this.f112489d;
        if (iIntValue == 0) {
            zd2.e6 e6Var = (zd2.e6) p7Var.H.a(zd2.e6.class);
            tb2.e eVar = p7Var.H;
            e6Var.f443751f.e(songInfoList, (String) ((zd2.e6) eVar.a(zd2.e6.class)).f443752g.getValue(), new l7(p7Var));
            boolean zIsEmpty = unComplianceList.isEmpty();
            Context context = p7Var.f111497e;
            if (!zIsEmpty) {
                LinkedList linkedList = ((zd2.e6) eVar.a(zd2.e6.class)).f443756n;
                linkedList.clear();
                linkedList.addAll(unComplianceList);
                tw4.u7.g(context, context.getResources().getString(R.string.eba));
            }
            p7Var.I.S3(true);
            od2.g1 g1Var = p7Var.P;
            g1Var.f318174i.clear();
            g1Var.notifyDataSetChanged();
            Object systemService = context.getSystemService("input_method");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(this.f112490e.getWindowToken(), 0);
        } else {
            tw4.u7.g(p7Var.f111497e, "\u8bf7\u7a0d\u540e\u518d\u8bd5");
        }
        return oh5.f0.f319900a;
    }
}

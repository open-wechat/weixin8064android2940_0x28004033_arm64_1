package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public final class t7 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u7 f113197d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(u7 u7Var) {
        super(3);
        this.f113197d = u7Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        List songInfoList = (List) obj2;
        LinkedList unComplianceList = (LinkedList) obj3;
        kotlin.jvm.internal.o.g(songInfoList, "songInfoList");
        kotlin.jvm.internal.o.g(unComplianceList, "unComplianceList");
        u7 u7Var = this.f113197d;
        if (iIntValue == 0) {
            zd2.e6 e6Var = (zd2.e6) u7Var.H.a(zd2.e6.class);
            tb2.e eVar = u7Var.H;
            e6Var.f443751f.e(songInfoList, (String) ((zd2.e6) eVar.a(zd2.e6.class)).f443752g.getValue(), new s7(u7Var));
            if (!unComplianceList.isEmpty()) {
                LinkedList linkedList = ((zd2.e6) eVar.a(zd2.e6.class)).f443756n;
                linkedList.clear();
                linkedList.addAll(unComplianceList);
                Context context = u7Var.f111497e;
                tw4.u7.g(context, context.getResources().getString(R.string.eba));
            }
            u7Var.S.f318284f.clear();
            u7Var.I.S3(true);
        } else {
            tw4.u7.m(u7Var.f111497e, "\u7f51\u7edc\u9519\u8bef\uff0c\u8bf7\u7a0d\u540e\u518d\u8bd5");
        }
        return oh5.f0.f319900a;
    }
}

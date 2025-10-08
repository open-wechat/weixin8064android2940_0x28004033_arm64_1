package qb2;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import wq4.vc2;
import wq4.wc2;

/* loaded from: classes7.dex */
public final class r9 {

    /* renamed from: a */
    public final String f334870a;

    /* renamed from: b */
    public final String f334871b;

    /* renamed from: c */
    public final x9 f334872c;

    public r9(vc2 backendModel) {
        kotlin.jvm.internal.o.g(backendModel, "backendModel");
        this.f334870a = String.valueOf(backendModel.getLong(0));
        this.f334871b = String.valueOf(backendModel.getLong(3));
        LinkedList<wc2> list = backendModel.getList(1);
        kotlin.jvm.internal.o.f(list, "getQuestions(...)");
        int iC = ph5.b1.c(ph5.d0.q(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
        for (wc2 wc2Var : list) {
            linkedHashMap.put(Long.valueOf(wc2Var.getLong(0)), wc2Var);
        }
        this.f334872c = u9.a(x9.f335120f, backendModel.getLong(2), linkedHashMap);
    }
}

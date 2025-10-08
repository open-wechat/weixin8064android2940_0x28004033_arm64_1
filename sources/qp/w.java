package qp;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final w f338682d = new w();

    public w() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        mv0.e eVar = (mv0.e) obj;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(eVar.f307202e);
        sb6.append(": \n");
        sb6.append(eVar.f307205h);
        sb6.append(" - ");
        sb6.append(eVar.f307206i);
        sb6.append("\n ");
        LinkedList keyWords = eVar.f307201d;
        kotlin.jvm.internal.o.f(keyWords, "keyWords");
        sb6.append(ph5.n0.e0(keyWords, "\n", null, null, 0, null, v.f338680d, 30, null));
        sb6.append("\n---");
        return sb6.toString();
    }
}

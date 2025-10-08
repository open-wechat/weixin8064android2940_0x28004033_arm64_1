package c72;

import java.util.LinkedList;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class n1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f20116d;

    public n1(p1 p1Var) {
        this.f20116d = p1Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        LinkedList linkedList = (LinkedList) obj;
        p1 p1Var = this.f20116d;
        String str = p1Var.f20130b;
        StringBuilder sb6 = new StringBuilder("observe dropStickerInfo dropInfo:$");
        sb6.append(linkedList);
        sb6.append(",editing:");
        x xVar = p1Var.f20129a;
        sb6.append(xVar.F);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (!(linkedList == null || linkedList.isEmpty())) {
            h1 h1Var = new h1(p1Var, linkedList);
            if (xVar.F) {
                p1Var.a().add(h1Var);
            } else {
                h1Var.run();
            }
        }
        return oh5.f0.f319900a;
    }
}

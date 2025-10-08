package fj2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f229714d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(g0 g0Var) {
        super(0);
        this.f229714d = g0Var;
    }

    @Override // di5.a
    public Object invoke() {
        g0 g0Var = this.f229714d;
        if (!g0Var.f229740e.isEmpty()) {
            int size = g0Var.f229736a.f445033f - g0Var.f229739d.size();
            StringBuilder sb6 = new StringBuilder("[pollWaiting] continue to preload next video. count=");
            sb6.append(size);
            sb6.append(" size=");
            LinkedList linkedList = g0Var.f229740e;
            sb6.append(linkedList.size());
            m2.j(g0Var.f229743h, sb6.toString(), null);
            ph5.g0.s(linkedList);
            for (int i16 = 0; i16 < size; i16++) {
                dj2.m mVar = (dj2.m) linkedList.pollFirst();
                if (mVar != null) {
                    g0Var.b(mVar);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

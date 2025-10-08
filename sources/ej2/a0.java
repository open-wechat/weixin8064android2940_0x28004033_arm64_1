package ej2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import oh5.f0;
import ph5.g0;

/* loaded from: classes12.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f221742d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var) {
        super(0);
        this.f221742d = b0Var;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        b0 b0Var = this.f221742d;
        if (!b0Var.f221746d.isEmpty()) {
            int size = b0Var.f221743a.f445033f - b0Var.f221745c.size();
            StringBuilder sb6 = new StringBuilder("[pollWaiting] continue to preload next video. count=");
            sb6.append(size);
            sb6.append(" size=");
            LinkedList linkedList = b0Var.f221746d;
            sb6.append(linkedList.size());
            m2.j(b0Var.f221749g, sb6.toString(), null);
            g0.s(linkedList);
            for (int i16 = 0; i16 < size; i16++) {
                dj2.m mVar = (dj2.m) linkedList.pollFirst();
                if (mVar != null) {
                    b0Var.b(mVar);
                }
            }
        }
        return f0.f319900a;
    }
}

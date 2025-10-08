package ii1;

import java.util.ArrayList;
import oh5.f0;

/* loaded from: classes10.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ z f270240d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar) {
        super(1);
        this.f270240d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList snapshotList = (ArrayList) obj;
        kotlin.jvm.internal.o.g(snapshotList, "snapshotList");
        snapshotList.clear();
        snapshotList.addAll(this.f270240d.f270246i);
        return f0.f319900a;
    }
}

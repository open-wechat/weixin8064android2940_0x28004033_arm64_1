package xq2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import sf2.r1;

/* loaded from: classes2.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f427027d;

    public o(p pVar) {
        this.f427027d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f427027d;
        FinderObject finderObject = pVar.f427034d;
        if (finderObject != null) {
            r1 r1VarC = sq2.i.c(FinderItem.Companion.a(finderObject, 0));
            Integer num = pVar.f427035e;
            p.a(pVar, r1VarC, num != null ? num.intValue() : 162);
            pVar.f427034d = null;
        }
    }
}

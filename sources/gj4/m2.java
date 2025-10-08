package gj4;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class m2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y2 f247466d;

    /* renamed from: e */
    public final /* synthetic */ m f247467e;

    public m2(m mVar, y2 y2Var) {
        this.f247467e = mVar;
        this.f247466d = y2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f247467e;
        mVar.getClass();
        y2 y2Var = this.f247466d;
        if (y2Var == null) {
            return;
        }
        boolean zD0 = x8.D0("log", y2Var.f247564i);
        LinkedList linkedList = mVar.f247427e;
        if (zD0) {
            linkedList.add(y2Var);
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            y2 y2Var2 = (y2) it.next();
            if (y2Var2 != null && x8.D0(y2Var2.f247564i, y2Var.f247564i)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "addToMsgQueue fail, already has this function %s", y2Var.f247564i);
                return;
            }
        }
        linkedList.add(y2Var);
    }
}

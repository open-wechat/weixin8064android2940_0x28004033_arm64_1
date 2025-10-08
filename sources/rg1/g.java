package rg1;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import java.util.LinkedList;
import nt0.n8;
import rd5.t0;

/* loaded from: classes14.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f345618d;

    public g(j jVar) {
        this.f345618d = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f345618d.e();
        if (this.f345618d.f345630t.size() != 0) {
            j jVar = this.f345618d;
            jVar.f345621h.a(jVar.f345630t, jVar, bg1.d.i().e().f444547i);
            return;
        }
        m2.e("MicroMsg.ConvChooseHelper", "backupSessionInfo is null or nill!", null);
        j jVar2 = this.f345618d;
        ag1.h hVar = jVar2.f345621h;
        hVar.getClass();
        m2.j("MicroMsg.BackupCalculator", "calculateChooseConversation start", null);
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList linkedList = new LinkedList();
        Cursor cursorS = ((q3) ig1.f.f().e().d()).s(1, zf1.l.t(), "*", -1);
        if (cursorS.getCount() == 0) {
            x3.h(new ag1.i(hVar, jVar2, linkedList));
            m2.j("MicroMsg.BackupCalculator", "calculateChooseConversation empty conversation!", null);
            cursorS.close();
            return;
        }
        cursorS.moveToFirst();
        m2.j("MicroMsg.BackupCalculator", "calculateChooseConversation count[%d]", Integer.valueOf(cursorS.getCount()));
        while (!hVar.f3024a) {
            p3 p3Var = new p3();
            p3Var.convertFrom(cursorS);
            if (!x8.K0(p3Var.l1())) {
                int iV8 = ((k8) ig1.f.f().e().g()).V8(p3Var.l1());
                if (iV8 > 0) {
                    if (d3.C3(((o3) n8.b().r()).n(p3Var.l1(), true).l1())) {
                        m2.j("MicroMsg.BackupCalculator", "calculateChooseConversation Biz conv:%s, msgCount[%d]", p3Var.l1(), Integer.valueOf(iV8));
                    } else {
                        zf1.i iVar = new zf1.i();
                        iVar.f444555d = p3Var.l1();
                        iVar.f444559h = iV8;
                        iVar.f444556e = ((k8) ig1.f.f().e().g()).I3(p3Var.l1());
                        ((k8) ig1.f.f().e().g()).A5(p3Var.l1());
                        linkedList.add(iVar);
                    }
                }
            }
            if (!cursorS.moveToNext()) {
                cursorS.close();
                if (!hVar.f3024a) {
                    ((t0) t0.f344539d).g(new ag1.k(hVar, jVar2, linkedList));
                }
                m2.j("MicroMsg.BackupCalculator", "calculateChooseConversation finish,size:%d, use time[%d]", Integer.valueOf(linkedList.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return;
            }
        }
        m2.e("MicroMsg.BackupCalculator", "calculateChooseConversation cancel.", null);
        cursorS.close();
    }
}

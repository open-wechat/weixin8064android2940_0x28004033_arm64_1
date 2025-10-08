package we3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.tav.coremedia.TimeUtil;
import java.lang.ref.WeakReference;
import qp4.m1;
import wq4.ub;

/* loaded from: classes7.dex */
public class v extends kf3.a {

    /* renamed from: d */
    public final i8 f391510d;

    /* renamed from: e */
    public final WeakReference f391511e;

    public v(x xVar, i8 i8Var, WeakReference weakReference) {
        this.f391510d = i8Var;
        this.f391511e = weakReference;
    }

    @Override // kf3.a
    public String a() {
        return "Priority.onC2CImgScrollTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        i8 i8Var = this.f391510d;
        long createTime = i8Var.getCreateTime();
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        if (createTime <= nVar.f391476m) {
            m2.j("MicroMsg.Priority.PriorityService", "onC2CImgScroll time condition not support %s", m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, i8Var.getCreateTime() / 1000));
            return;
        }
        m2.j("MicroMsg.Priority.PriorityService", "C2CImgScrollTask Start To Auto Download %d MsgId %d", 32, Long.valueOf(i8Var.getMsgId()));
        WeakReference weakReference = this.f391511e;
        if (weakReference.get() != null) {
            n nVar2 = (n) n0.c(n.class);
            nVar2.requireAccountInitialized();
            ub ubVarC = nVar2.f391478o.c(i8Var.getMsgId());
            if (ubVarC != null && ubVarC.f411457m == 1) {
                bf3.i.h(ubVarC, i8Var);
            }
            ((Runnable) weakReference.get()).run();
        }
        n nVar3 = (n) n0.c(n.class);
        nVar3.requireAccountInitialized();
        nVar3.f391485v.getClass();
        n nVar4 = (n) n0.c(n.class);
        nVar4.requireAccountInitialized();
        ub ubVarC2 = nVar4.f391478o.c(i8Var.getMsgId());
        if (ubVarC2 == null) {
            m2.j("MicroMsg.Priority.C2CMsgAutoDownloadImgLogic", "This Image Sender is Me", null);
        } else if (ubVarC2.f411457m == 1) {
            n nVar5 = (n) n0.c(n.class);
            nVar5.requireAccountInitialized();
            nVar5.f391478o.g(i8Var.getMsgId(), 32, 2);
        }
    }
}

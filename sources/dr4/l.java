package dr4;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.tencent.mars.stn.StnLogic;
import com.tencent.mm.app.z;
import com.tencent.mm.modelbase.u2;
import com.tencent.mm.modelbase.y2;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.entry.ApplicationLike;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tinkerboots.sdk.tinker.service.TinkerServerResultService;
import er4.f;
import er4.g;
import hr4.u;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import tq4.bi;
import tq4.qg;
import wq4.nh5;
import wq4.nr4;
import wq4.sg0;
import wq4.tg0;
import wq4.ug0;

/* loaded from: classes9.dex */
public abstract class l {
    public static void a(Context context, nr4 nr4Var, f4.a aVar, boolean z16) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        u.b("MicroMsg.recovery.operator", "NetSceneBaseMMTLSCheckCopycat#doSceneSync()", new Object[0]);
        final fr4.c cVar = new fr4.c(nr4Var, new o(atomicInteger, aVar, context, z16));
        sg0 sg0Var = new sg0();
        final com.tencent.mm.modelbase.o oVar = cVar.f232975d;
        sg0Var.BaseRequest = qg.a(oVar.getReqObj());
        sg0Var.f409853d = cVar.f232977f;
        ug0 ug0Var = new ug0();
        nh5 nh5Var = new nh5();
        nh5Var.d(x8.r0());
        ug0Var.f411587d = nh5Var;
        tg0 tg0Var = (tg0) oVar.f66620a.f66594a;
        tg0Var.f410739e = sg0Var;
        tg0Var.f410738d = ug0Var;
        oVar.setRsaInfo(bi.d());
        final y2 y2Var = new y2(oVar, Looper.myLooper() == null ? new q3(Looper.getMainLooper()) : new q3(), null);
        final fr4.e eVar = new fr4.e(oVar, cVar);
        r.a().post(new Runnable() { // from class: fr4.c$$a
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                er4.e eVar2;
                c cVar2 = cVar;
                y2 y2Var2 = y2Var;
                e eVar3 = eVar;
                v0 v0Var = oVar;
                cVar2.getClass();
                u.b("MicroMsg.NetSceneNotLoginTinkerCheck", "Before startTask.", new Object[0]);
                g gVar = g.f223301b;
                a aVar2 = new a();
                gVar.getClass();
                if (y2Var2 == null) {
                    u.d("MicroMsg.MarsNetTasks", "startTask  rr is null", new Object[0]);
                    eVar2 = g.f223302c;
                } else {
                    StnLogic.Task task = new StnLogic.Task();
                    try {
                        task.cmdID = ((u2) y2Var2.f66744f).f66717g.getCmdId();
                        task.cgi = y2Var2.getUri();
                        if (y2Var2.f66742d.keepAlive()) {
                            u.b("MicroMsg.MarsNetTasks", "keep-alive for cgi=" + task.cgi, new Object[0]);
                            task.headers.put("Connection", "Keep-Alive");
                        }
                        int type = y2Var2.getType();
                        task.needAuthed = (y2Var2.f66742d.getOptions() & 1) != 1;
                        task.limitFlow = true;
                        task.channelStrategy = 0;
                        task.sendOnly = false;
                        if (((u2) y2Var2.f66744f).f66717g.getShortSupport() && y2Var2.getUri() != null && y2Var2.getUri().length() > 0) {
                            task.channelSelect |= 1;
                        }
                        if (task.cmdID != 0) {
                            task.channelSelect |= 2;
                        }
                        task.cgiID = type;
                        task.retryCount = 0;
                        task.extraInfo = new HashMap();
                        u.b("MicroMsg.MarsNetTasks", "mmcgi startTask inQueue hash[%d,%d] net:%d cgi:%s needAuthed:%b", Integer.valueOf(task.taskID), Integer.valueOf(y2Var2.c2()), Integer.valueOf(task.channelSelect), task.cgi, Boolean.valueOf(task.needAuthed));
                    } catch (RemoteException e16) {
                        boolean z17 = x8.f182599a;
                        u.d("MicroMsg.MarsNetTasks", "exception:%s", c4.c(e16));
                    }
                    f fVar = new f(null);
                    fVar.f223296a = y2Var2;
                    fVar.f223297b = eVar3;
                    fVar.f223298c = aVar2;
                    boolean z18 = x8.f182599a;
                    fVar.f223299d = System.currentTimeMillis();
                    fVar.f223300e = task.taskID;
                    synchronized (gVar.f223303a) {
                        gVar.f223303a.put(task.taskID, fVar);
                    }
                    StnLogic.startTask(task);
                    eVar2 = new er4.e(fVar.f223300e, 0);
                }
                er4.e eVar4 = eVar2;
                if (eVar4.f223295b < 0) {
                    cVar2.onGYNetEnd(-1, 3, -1, "send to network failed", v0Var, null);
                    u.b("MicroMsg.NetSceneNotLoginTinkerCheck", "Send, %s, ThreadID:%s, getType:%s", Integer.valueOf(eVar4.f223294a), Long.valueOf(Thread.currentThread().getId()), Integer.valueOf(v0Var.getType()));
                }
            }
        });
    }

    public static void b(Context context, String str, long j16, String str2, f4.a aVar, boolean z16) throws InterruptedException {
        u.b("MicroMsg.recovery.operator", "#downloadTinkerPatch, file size = " + j16 + ", url = " + str, new Object[0]);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        pv4.d dVar = new pv4.d(str);
        File file = new File(context.getCacheDir(), "recovery/tinker_path_file_" + System.currentTimeMillis());
        dVar.f331153g = file;
        dVar.f331152f = new File(file.getAbsolutePath() + ".tmp");
        dVar.f331161r = new p(atomicInteger, z16, context, aVar);
        if (j16 > 0) {
            dVar.f331157n = j16;
        }
        if (!TextUtils.isEmpty(str2)) {
            dVar.f331159p = new pv4.g(str2);
        }
        u.b("MicroMsg.recovery.operator", "#downloadTinkerPatch start sync downloading", new Object[0]);
        pv4.a aVar2 = new pv4.a();
        pv4.c cVar = new pv4.c(aVar2);
        cVar.f331148a = context;
        cVar.b(dVar);
        while (dVar.f331150d == 2030) {
            try {
                Thread.sleep(((qv4.c) dVar.h()).f340533a);
                cVar.b(dVar);
            } catch (InterruptedException e16) {
                dVar.f331150d = 2040;
                aVar2.b(dVar, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, e16.getLocalizedMessage());
            }
        }
    }

    public static void c(Context context, f4.a aVar, String str) {
        er4.h.f223304a.a();
        String str2 = vj0.a.f383350j;
        if (!v9.f182561c || x8.K0(str)) {
            str = str2;
        }
        u.b("MicroMsg.recovery.operator", "baseTinkerId = " + str, new Object[0]);
        nr4 nr4Var = new nr4();
        nr4Var.f405948d = str;
        nr4Var.f405949e = vj0.a.a();
        LinkedList linkedListB = fr4.b.b();
        nr4Var.f405950f = linkedListB;
        linkedListB.add(fr4.b.a("biz-scene", "recovery"));
        nr4Var.f405955n = 1;
        a(context, nr4Var, aVar, true);
    }

    public static void d(Context context) {
        ApplicationLike applicationLike = z.f51270a;
        if (applicationLike == null) {
            throw new TinkerRuntimeException("applicationLike must not be null.");
        }
        Application application = applicationLike.getApplication();
        kg5.b.b(new kg5.b(application, applicationLike, new qg5.b(application), new m(context), new qg5.c(application), new xe5.h(), null, TinkerServerResultService.class, new mg5.a()));
    }
}

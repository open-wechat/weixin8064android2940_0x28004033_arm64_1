package lp;

import android.os.HandlerThread;
import android.os.Process;
import android.util.Log;
import com.tencent.mm.dynamicbackground.view.GameGLSurfaceView;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes9.dex */
public class s extends Thread {
    public q B;
    public final WeakReference C;

    /* renamed from: d */
    public Runnable f298989d;

    /* renamed from: e */
    public Runnable f298990e;

    /* renamed from: f */
    public final HandlerThread f298991f;

    /* renamed from: g */
    public final r f298992g;

    /* renamed from: h */
    public boolean f298993h;

    /* renamed from: i */
    public boolean f298994i;

    /* renamed from: m */
    public boolean f298995m;

    /* renamed from: n */
    public boolean f298996n;

    /* renamed from: o */
    public boolean f298997o;

    /* renamed from: p */
    public boolean f298998p;

    /* renamed from: q */
    public boolean f298999q;

    /* renamed from: r */
    public boolean f299000r;

    /* renamed from: s */
    public boolean f299001s;

    /* renamed from: y */
    public final LinkedList f299007y = new LinkedList();

    /* renamed from: z */
    public boolean f299008z = true;
    public final Object A = new Object();

    /* renamed from: t */
    public int f299002t = 0;

    /* renamed from: u */
    public int f299003u = 0;

    /* renamed from: w */
    public boolean f299005w = true;

    /* renamed from: v */
    public int f299004v = 1;

    /* renamed from: x */
    public boolean f299006x = false;

    public s(WeakReference weakReference) {
        HandlerThread handlerThread = new HandlerThread("MicroMsg.GLCommandThread" + getId());
        this.f298991f = handlerThread;
        handlerThread.start();
        this.f298992g = new r(this, handlerThread.getLooper());
        this.C = weakReference;
    }

    /* JADX WARN: Removed duplicated region for block: B:431:0x02ed A[Catch: all -> 0x04fe, TryCatch #11 {all -> 0x04fe, blocks: (B:302:0x0028, B:303:0x002a, B:406:0x02a2, B:408:0x02aa, B:410:0x02bc, B:411:0x02be, B:416:0x02c8, B:420:0x02cf, B:421:0x02d0, B:422:0x02dc, B:429:0x02ea, B:431:0x02ed, B:433:0x0309, B:435:0x0311, B:439:0x0318, B:441:0x031c, B:443:0x0323, B:444:0x0327, B:446:0x032d, B:448:0x0337, B:450:0x034b, B:451:0x0357, B:454:0x0367, B:457:0x039f, B:459:0x03ab, B:460:0x03b5, B:462:0x03b7, B:464:0x03c1, B:466:0x03c9, B:468:0x03d1, B:471:0x03e4, B:472:0x03e6, B:491:0x0441, B:493:0x0453, B:497:0x045d, B:499:0x0463, B:501:0x0467, B:503:0x046b, B:505:0x046f, B:507:0x0477, B:510:0x0481, B:514:0x048b, B:515:0x049b, B:522:0x04a6, B:523:0x04a7, B:489:0x043c, B:470:0x03d7, B:537:0x04fd, B:517:0x049d, B:518:0x04a2, B:424:0x02de, B:425:0x02e5, B:473:0x03e7, B:474:0x03e9, B:482:0x0435, B:486:0x0439, B:475:0x03ea, B:477:0x03f0, B:479:0x03f4, B:481:0x0434, B:480:0x03ff, B:456:0x0398, B:304:0x002b, B:306:0x002f, B:308:0x0033, B:309:0x0036, B:311:0x0038, B:313:0x003c, B:315:0x0040, B:317:0x0048, B:404:0x029f, B:318:0x0052, B:320:0x0058, B:322:0x005c, B:324:0x0066, B:329:0x0099, B:332:0x00d2, B:334:0x00d6, B:335:0x00db, B:337:0x00e1, B:339:0x00e5, B:341:0x010a, B:344:0x0114, B:346:0x0118, B:351:0x0128, B:349:0x0124, B:352:0x0149, B:354:0x014d, B:356:0x0151, B:359:0x0175, B:360:0x0179, B:361:0x0184, B:363:0x0188, B:365:0x018c, B:367:0x01b3, B:368:0x01de, B:370:0x01e2, B:371:0x01ed, B:373:0x01f3, B:375:0x0203, B:376:0x0208, B:377:0x0209, B:379:0x020f, B:381:0x0213, B:382:0x021e, B:384:0x0224, B:389:0x0235, B:391:0x0239, B:393:0x023d, B:395:0x0253, B:397:0x0257, B:399:0x025b, B:401:0x028f, B:532:0x04d9, B:534:0x04ef, B:386:0x022e, B:387:0x0233, B:326:0x007c, B:328:0x0088, B:413:0x02c0, B:414:0x02c5), top: B:567:0x0028, inners: #1, #3, #5, #6, #7, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:446:0x032d A[Catch: all -> 0x04fe, TryCatch #11 {all -> 0x04fe, blocks: (B:302:0x0028, B:303:0x002a, B:406:0x02a2, B:408:0x02aa, B:410:0x02bc, B:411:0x02be, B:416:0x02c8, B:420:0x02cf, B:421:0x02d0, B:422:0x02dc, B:429:0x02ea, B:431:0x02ed, B:433:0x0309, B:435:0x0311, B:439:0x0318, B:441:0x031c, B:443:0x0323, B:444:0x0327, B:446:0x032d, B:448:0x0337, B:450:0x034b, B:451:0x0357, B:454:0x0367, B:457:0x039f, B:459:0x03ab, B:460:0x03b5, B:462:0x03b7, B:464:0x03c1, B:466:0x03c9, B:468:0x03d1, B:471:0x03e4, B:472:0x03e6, B:491:0x0441, B:493:0x0453, B:497:0x045d, B:499:0x0463, B:501:0x0467, B:503:0x046b, B:505:0x046f, B:507:0x0477, B:510:0x0481, B:514:0x048b, B:515:0x049b, B:522:0x04a6, B:523:0x04a7, B:489:0x043c, B:470:0x03d7, B:537:0x04fd, B:517:0x049d, B:518:0x04a2, B:424:0x02de, B:425:0x02e5, B:473:0x03e7, B:474:0x03e9, B:482:0x0435, B:486:0x0439, B:475:0x03ea, B:477:0x03f0, B:479:0x03f4, B:481:0x0434, B:480:0x03ff, B:456:0x0398, B:304:0x002b, B:306:0x002f, B:308:0x0033, B:309:0x0036, B:311:0x0038, B:313:0x003c, B:315:0x0040, B:317:0x0048, B:404:0x029f, B:318:0x0052, B:320:0x0058, B:322:0x005c, B:324:0x0066, B:329:0x0099, B:332:0x00d2, B:334:0x00d6, B:335:0x00db, B:337:0x00e1, B:339:0x00e5, B:341:0x010a, B:344:0x0114, B:346:0x0118, B:351:0x0128, B:349:0x0124, B:352:0x0149, B:354:0x014d, B:356:0x0151, B:359:0x0175, B:360:0x0179, B:361:0x0184, B:363:0x0188, B:365:0x018c, B:367:0x01b3, B:368:0x01de, B:370:0x01e2, B:371:0x01ed, B:373:0x01f3, B:375:0x0203, B:376:0x0208, B:377:0x0209, B:379:0x020f, B:381:0x0213, B:382:0x021e, B:384:0x0224, B:389:0x0235, B:391:0x0239, B:393:0x023d, B:395:0x0253, B:397:0x0257, B:399:0x025b, B:401:0x028f, B:532:0x04d9, B:534:0x04ef, B:386:0x022e, B:387:0x0233, B:326:0x007c, B:328:0x0088, B:413:0x02c0, B:414:0x02c5), top: B:567:0x0028, inners: #1, #3, #5, #6, #7, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0337 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0365 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:581:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 1310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lp.s.a():void");
    }

    public final void b(GL10 gl10) {
        kp.h.b("MicroMsg.GLThread", "notifyOnEglSurfaceChanged", new Object[0]);
        GameGLSurfaceView gameGLSurfaceView = (GameGLSurfaceView) this.C.get();
        if (gameGLSurfaceView != null) {
            f fVar = (f) gameGLSurfaceView.f61787g;
            fVar.getClass();
            kp.h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo onEGLSurfaceChanged and do nothing", new Object[0]);
            fVar.f298965j = 0;
        }
    }

    public final boolean c() {
        return !this.f298995m && this.f298996n && !this.f298997o && this.f299002t > 0 && this.f299003u > 0 && (this.f299005w || this.f299004v == 1);
    }

    public final void d() {
        if (this.f298999q) {
            this.f298999q = false;
            GameGLSurfaceView.f61783s.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        setName("MicroMsg.GLThread" + getId());
        kp.h.b("MicroMsg.GLThread", "starting tid=" + getId(), new Object[0]);
        try {
            Process.setThreadPriority(Process.myTid(), -8);
        } catch (Exception unused) {
        }
        try {
            try {
                a();
            } catch (InterruptedException e16) {
                kp.h.c("MicroMsg.GLThread", e16, "InterruptedException", new Object[0]);
                t tVar = GameGLSurfaceView.f61783s;
            } catch (Throwable th6) {
                kp.h.a("MicroMsg.GLThread", "alvinluo GLThread#run() stack = [%s]", Log.getStackTraceString(th6));
                GameGLSurfaceView gameGLSurfaceView = (GameGLSurfaceView) this.C.get();
                if (gameGLSurfaceView != null) {
                    ((f) gameGLSurfaceView.f61787g).e(th6);
                }
            }
        } finally {
            GameGLSurfaceView.f61783s.a(this);
        }
    }
}

package eg5;

import dg5.i;
import eg5.x;
import gg5.w3;
import java.util.HashMap;
import java.util.Map;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class x implements fg5.c {

    /* renamed from: a */
    public static int f221288a;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:629:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x05b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Integer c(eg5.f r22) {
        /*
            Method dump skipped, instructions count: 1626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eg5.x.c(eg5.f):java.lang.Integer");
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Integer d(int r17, java.lang.String r18, java.lang.String r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 858
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eg5.x.d(int, java.lang.String, java.lang.String):java.lang.Integer");
    }

    public void a(fg5.d dVar) {
        w3.f("XWebRuntimeInstaller", "Core(" + dVar + ") install cancel.");
        h0.a();
    }

    public void b(fg5.d dVar) {
        w3.f("XWebRuntimeInstaller", "Core(" + dVar + ") install start.");
        w3.f("XWebRuntimeUpdater", "notifyUpdateStart");
        h0.d("start", 0, 0);
        fe5.c.b(new c0());
    }

    public void e(boolean z16) {
        Object bVar;
        fg5.d dVar = fg5.d.kEmbed;
        Map map = fg5.e.f229221a;
        synchronized (fg5.e.class) {
            Map map2 = fg5.e.f229221a;
            bVar = (fg5.a) ((HashMap) map2).get(dVar);
            if (bVar == null) {
                bVar = new fg5.b();
                ((HashMap) map2).put(dVar, bVar);
            }
        }
        final x xVar = z16 ? this : null;
        final fg5.b bVar2 = (fg5.b) bVar;
        int iD = XWalkEnvironment.d();
        String strB = gg5.a.b();
        if (!strB.equals("arm64-v8a")) {
            strB.equals("x86_64");
        }
        if (!(iD <= 0 || iD < 0)) {
            w3.g("EmbedUpdater", "Cancel by No need to install.");
        } else {
            w3.a("EmbedUpdater", "Start embed update.");
            new Runnable() { // from class: fg5.b$$a
                @Override // java.lang.Runnable
                public final void run() {
                    b bVar3 = bVar2;
                    bVar3.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    w3.a("EmbedUpdater", "Do start embed update.");
                    new i();
                    bVar3.getClass();
                    d dVar2 = d.kEmbed;
                    c cVar = xVar;
                    if (cVar != null) {
                        ((x) cVar).b(dVar2);
                    }
                    String strB2 = gg5.a.b();
                    if (strB2.equals("arm64-v8a") || strB2.equals("x86_64")) {
                        bVar3.getClass();
                        bVar3.getClass();
                        bVar3.getClass();
                    } else {
                        bVar3.getClass();
                        bVar3.getClass();
                        bVar3.getClass();
                    }
                    w3.g("EmbedUpdater", "Cancel by SHOULD_EMEBED_XWEB_CORE is false.");
                    if (cVar != null) {
                        ((x) cVar).a(dVar2);
                    }
                    w3.a("EmbedUpdater", "Finish embed update. cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            }.run();
        }
    }
}

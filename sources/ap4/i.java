package ap4;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import wq4.ft4;

/* loaded from: classes7.dex */
public class i implements mp4.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f8657a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f8658b;

    public i(j jVar, j jVar2) {
        this.f8658b = jVar;
        this.f8657a = jVar2;
    }

    public void a(boolean z16, int i16, ft4 ft4Var) {
        f fVar;
        j jVar = this.f8658b;
        jVar.f8664f = false;
        j jVar2 = this.f8657a;
        if (!z16) {
            if (-1 != i16) {
                ((a) jVar.f8667i).a(jVar2, false, i16);
                return;
            } else {
                ((a) jVar.f8667i).a(jVar2, jVar.f8660b < jVar.f8665g, -1);
                return;
            }
        }
        a aVar = (a) jVar.f8667i;
        aVar.f8601y++;
        int i17 = ft4Var != null ? ft4Var.f399369i : 0;
        m2.j("MicroMsg.CGIFileUploader", "upload section success, index = %s, successCount:%s, partIDLimit:%s", Integer.valueOf(jVar2.f8663e.f8653b), Integer.valueOf(aVar.f8601y), Integer.valueOf(i17));
        List list = aVar.f8598v;
        list.remove(jVar2);
        int i18 = aVar.f8602z;
        if (i17 <= i18) {
            i17 = i18;
        }
        aVar.f8602z = i17;
        int i19 = aVar.f8600x;
        l lVar = aVar.f8595s;
        if (i19 > 0) {
            float f16 = (aVar.f8601y * 1.0f) / i19;
            h hVar = jVar2.f8663e;
            long j16 = hVar.f8654c + hVar.f8655d;
            e eVar = (e) lVar;
            eVar.getClass();
            int i26 = aVar.f8606d;
            g gVar = eVar.f8622b;
            if (i26 == gVar.f8635a && (fVar = gVar.f8637c) != null) {
                fVar.b(f16, j16);
            }
        }
        int i27 = jVar2.f8663e.f8653b;
        List list2 = aVar.f8599w;
        if (i27 == 0) {
            if (x8.K0(ft4Var.f399364d)) {
                m2.e("MicroMsg.CGIFileUploader", "no upload id return!", null);
                aVar.c();
                if (lVar != null) {
                    ((e) lVar).c(aVar, aVar.f8597u, -30002);
                    return;
                }
                return;
            }
            aVar.f8597u = ft4Var.f399364d;
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ((j) it.next()).f8661c = ft4Var.f399364d;
            }
        }
        if (aVar.d(aVar.f8601y)) {
            if (list2.size() == 1 && list.size() == 0) {
                aVar.e();
            }
            if (list2.size() == 0 && list.size() == 0) {
                k kVar = new k();
                kVar.f8668a = ft4Var.f399365e;
                kVar.f8669b = ft4Var.f399366f;
                kVar.f8672e = ft4Var.f399368h;
                kVar.f8671d = aVar.f8604b;
                aVar.c();
                if (lVar != null) {
                    e eVar2 = (e) lVar;
                    m2.j("MicroMsg.CGIParallelUploadMgr", "upload file success, type = %s, path = %s, aeskey = %s, fileId = %s", Integer.valueOf(aVar.f8606d), aVar.f8603a, kVar.f8669b, kVar.f8668a);
                    g gVar2 = eVar2.f8622b;
                    gVar2.f8648n += kVar.f8671d;
                    int i28 = gVar2.f8635a;
                    int i29 = aVar.f8606d;
                    if (i28 == i29) {
                        kVar.f8670c = aVar.f8614l;
                        boolean z17 = x8.f182599a;
                        gVar2.f8646l = System.currentTimeMillis();
                        g0 g0Var = g0.INSTANCE;
                        Integer numValueOf = Integer.valueOf(eVar2.f8622b.f8636b);
                        Long lValueOf = Long.valueOf(eVar2.f8622b.f8647m);
                        g gVar3 = eVar2.f8622b;
                        g0Var.g(20470, true, true, true, numValueOf, lValueOf, Long.valueOf(gVar3.f8646l - gVar3.f8645k), 0, Long.valueOf(eVar2.f8622b.f8648n));
                        g0Var.y(1431, 1);
                        int i36 = eVar2.f8622b.f8636b;
                        if (i36 == 1) {
                            g0Var.y(1431, 4);
                        } else if (i36 == 2) {
                            g0Var.y(1431, 7);
                        } else if (i36 == 3) {
                            g0Var.y(1431, 10);
                            if (eVar2.f8622b.f8647m > 26214400) {
                                g0Var.y(1431, 13);
                            }
                        }
                        f fVar2 = eVar2.f8622b.f8637c;
                        if (fVar2 != null) {
                            fVar2.c(kVar);
                            return;
                        }
                        return;
                    }
                    if (i29 == 1) {
                        eVar2.f8630j = kVar.f8669b;
                        eVar2.f8629i = kVar.f8668a;
                        eVar2.e(24);
                        return;
                    }
                    if (i29 == 2) {
                        eVar2.f8626f = kVar.f8668a;
                        eVar2.f8627g = kVar.f8669b;
                        if (i28 == 25) {
                            eVar2.e(1);
                            return;
                        } else {
                            eVar2.e(i28);
                            return;
                        }
                    }
                    if (i29 != 3) {
                        if (i29 != 24) {
                            eVar2.e(i28);
                            return;
                        }
                        eVar2.f8631k = kVar.f8668a;
                        eVar2.f8632l = kVar.f8669b;
                        eVar2.e(25);
                        return;
                    }
                    eVar2.f8624d = kVar.f8668a;
                    eVar2.f8625e = kVar.f8669b;
                    if (i28 == 1 || i28 == 24 || i28 == 25) {
                        eVar2.e(2);
                    } else {
                        eVar2.e(i28);
                    }
                }
            }
        }
    }
}

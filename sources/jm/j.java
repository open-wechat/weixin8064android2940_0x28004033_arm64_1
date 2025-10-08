package jm;

import com.tencent.mm.autogen.mmdata.rpt.OpenImMigrateStruct;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Future;
import rd5.t0;
import rg0.j1;

/* loaded from: classes7.dex */
public class j {

    /* renamed from: a */
    public Future f280941a = null;

    /* renamed from: b */
    public final ConcurrentLinkedDeque f280942b = new ConcurrentLinkedDeque();

    /* renamed from: c */
    public final ConcurrentHashMap f280943c = new ConcurrentHashMap();

    /* renamed from: d */
    public String f280944d = "";

    /* renamed from: e */
    public final q3 f280945e = new h(this, "OpenImMigrateService");

    /* renamed from: f */
    public final Runnable f280946f = new i(this);

    public static void a(j jVar, String str) {
        jVar.getClass();
        e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(str);
        if (e2VarG0 != null) {
            e2VarG0.field_openIMRoomMigrateStatus = 3;
            ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().replace(e2VarG0);
        }
    }

    public static void d(String str, String str2, int i16) {
        OpenImMigrateStruct openImMigrateStruct = new OpenImMigrateStruct();
        openImMigrateStruct.f56884d = openImMigrateStruct.b("roomID", str, true);
        openImMigrateStruct.f56885e = openImMigrateStruct.b("oldRoomID", str2, true);
        openImMigrateStruct.f56886f = i16;
        openImMigrateStruct.k();
    }

    public void b(String str, String str2) {
        Object[] objArr = new Object[2];
        boolean z16 = x8.f182599a;
        objArr[0] = str == null ? "" : str;
        objArr[1] = str2 == null ? "" : str2;
        m2.j("MicroMsg.openIm.OpenImMigrateService", "addFirstMigrateTask %s %s", objArr);
        if (x8.K0(str) || x8.K0(str2)) {
            return;
        }
        if (x8.D0(str2, this.f280944d)) {
            m2.s("MicroMsg.openIm.OpenImMigrateService", "addFirstMigrateTask in curChatName", null);
            return;
        }
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f280942b;
        if (concurrentLinkedDeque.contains(str)) {
            Object[] objArr2 = new Object[1];
            objArr2[0] = str != null ? str : "";
            m2.j("MicroMsg.openIm.OpenImMigrateService", "addFirstMigrateTask %s exist", objArr2);
            concurrentLinkedDeque.remove(str);
        } else {
            this.f280943c.put(str, str2);
        }
        concurrentLinkedDeque.addFirst(str);
        e();
    }

    public void c(String str, String str2) {
        Object[] objArr = new Object[2];
        boolean z16 = x8.f182599a;
        objArr[0] = str == null ? "" : str;
        objArr[1] = str2 == null ? "" : str2;
        m2.j("MicroMsg.openIm.OpenImMigrateService", "addMigrateTask %s %s", objArr);
        if (x8.K0(str) || x8.K0(str2)) {
            return;
        }
        if (x8.D0(str2, this.f280944d)) {
            m2.s("MicroMsg.openIm.OpenImMigrateService", "addMigrateTask in curChatName", null);
            return;
        }
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f280942b;
        if (!concurrentLinkedDeque.contains(str)) {
            this.f280943c.put(str, str2);
            concurrentLinkedDeque.add(str);
            e();
        } else {
            Object[] objArr2 = new Object[1];
            if (str == null) {
                str = "";
            }
            objArr2[0] = str;
            m2.j("MicroMsg.openIm.OpenImMigrateService", "addMigrateTask %s exist", objArr2);
        }
    }

    public final void e() {
        Future future = this.f280941a;
        if (future != null && !future.isDone()) {
            boolean z16 = x8.f182599a;
            m2.s("MicroMsg.openIm.OpenImMigrateService", "running stack:%s", new c4());
            return;
        }
        this.f280941a = ((t0) t0.f344539d).h(this.f280946f, "migrate_tag");
        boolean z17 = x8.f182599a;
        m2.s("MicroMsg.openIm.OpenImMigrateService", "run stack:%s", new c4());
    }
}

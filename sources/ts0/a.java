package ts0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import gl.ab;
import ht4.i0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import lt4.d0;
import lt4.e;
import lt4.h0;
import lt4.v;

/* loaded from: classes4.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f366761d;

    public a(long j16) {
        this.f366761d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = d.f366763a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = this.f366761d;
        i0 i0VarA = dVar.a();
        d0 d0VarI = ab.f248292y.i();
        d0VarI.f300464c = "MicroMsg.TemplateBackgroundVideoInfoStorageManager";
        d0VarI.f300465d = ab.A.i(0).d(ab.B.x(Long.valueOf(jCurrentTimeMillis - j16)));
        List<ab> listK = d0VarI.a().k(i0VarA, ab.class);
        m2.j("MicroMsg.TemplateBackgroundVideoInfoStorageManager", "getWorkSuccessFinish >> size: " + ((ArrayList) listK).size() + ", " + j16, null);
        m2.j("MicroMsg.TemplateBackgroundStorageClearManager", "startClear >> " + Thread.currentThread().getName() + ", size: " + ((ArrayList) listK).size() + ", " + j16, null);
        for (ab abVar : listK) {
            String str = abVar.field_clip_bundle_local_path;
            boolean zG = w6.g(str, true);
            if (zG) {
                String field_work_id = abVar.field_work_id;
                o.f(field_work_id, "field_work_id");
                i0 i0VarA2 = dVar.a();
                h0 h0VarJ = ab.f248293z.j(field_work_id);
                lt4.i0 i0Var = ab.f248292y;
                i0Var.getClass();
                if (i0Var instanceof v) {
                    throw new IllegalArgumentException("Not support multi table delete");
                }
                String table = i0Var.c();
                e eVar = (e) h0VarJ;
                String strC = eVar.c();
                String[] strArrE = eVar.e();
                o.g(table, "table");
                m2.j("MicroMsg.TemplateBackgroundVideoInfoStorageManager", "deleteVideoInfoByWorkTagId >> workTagId: " + field_work_id + ", result: " + (i0VarA2.delete(table, strC, strArrE) != -1), null);
            }
            m2.j("MicroMsg.TemplateBackgroundStorageClearManager", "clipBundlePath: " + str + ", workId:" + abVar.field_work_id + ", result: " + zG, null);
        }
    }
}

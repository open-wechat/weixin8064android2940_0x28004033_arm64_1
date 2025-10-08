package wv;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hu0.a1;
import hu0.c1;
import hu0.c3;
import hu0.d1;
import hu0.e1;
import java.util.Iterator;

@cv4.b
/* loaded from: classes7.dex */
public final class j extends bv4.w implements xv.y {
    public void aa(d1 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        c1 c1VarFa = c3.Fa();
        if (c1VarFa != null) {
            Iterator it = c1VarFa.M3().iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b((d1) it.next(), listener)) {
                    m2.j("MicroMsg.CdnMediaFSC", "try add listener " + listener + ", but already add this listener, now listener count:" + c1VarFa.M3().size(), null);
                    return;
                }
            }
            synchronized (c1VarFa.M3()) {
                c1VarFa.M3().add(listener);
            }
            m2.j("MicroMsg.CdnMediaFSC", "add listener " + listener + ", now listener count:" + c1VarFa.M3().size(), null);
        }
    }

    public dm.l da(e1 taskInfo) {
        kotlin.jvm.internal.o.g(taskInfo, "taskInfo");
        c1 c1VarFa = c3.Fa();
        if (c1VarFa == null) {
            return null;
        }
        if (!((x8.N0(taskInfo.f264900c, taskInfo.f264901d, taskInfo.f264905h) || taskInfo.f264906i <= 0 || (x8.N0(taskInfo.f264899b, taskInfo.f264898a) && x8.N0(taskInfo.f264910m, taskInfo.f264908k))) ? false : true)) {
            m2.j("MicroMsg.CdnMediaFSC", "add task illegal, task mediaId:" + taskInfo.f264901d, null);
            return null;
        }
        dm.l lVar = new dm.l();
        String str = taskInfo.f264901d;
        lVar.field_mediaId = str;
        lVar.f214947d = "task_RecordMsgCDNService";
        lVar.f214948e = false;
        lVar.field_priority = 2;
        lVar.field_needStorage = false;
        lVar.field_totalLen = taskInfo.f264903f;
        lVar.field_aesKey = taskInfo.f264898a;
        lVar.field_fileId = taskInfo.f264899b;
        String strK3 = c1VarFa.K3(str);
        if (strK3 == null) {
            strK3 = "";
        }
        lVar.field_fullpath = strK3;
        lVar.field_fileType = taskInfo.f264906i;
        lVar.field_filemd5 = taskInfo.f264911n;
        if (!x8.K0(taskInfo.f264910m)) {
            lVar.field_fileType = 19;
            lVar.field_authKey = taskInfo.f264909l;
            lVar.field_aesKey = taskInfo.f264908k;
            lVar.f214975z = taskInfo.f264910m;
            lVar.field_fileId = "";
        }
        us4.i.d((LifecycleScope) ((oh5.n) c1VarFa.f264875i).getValue(), null, new a1(c1VarFa, lVar, taskInfo, null), 1, null);
        return lVar;
    }

    public void fa(d1 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        c1 c1VarFa = c3.Fa();
        if (c1VarFa != null) {
            synchronized (c1VarFa.M3()) {
                c1VarFa.M3().remove(listener);
            }
            m2.j("MicroMsg.CdnMediaFSC", "remove listener " + listener + ", now listener count:" + c1VarFa.M3().size(), null);
        }
    }
}

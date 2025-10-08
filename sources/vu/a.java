package vu;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.i8;
import com.tencent.wcdb.core.Database;
import com.tencent.wechat.mm.brand_service.e0;
import cv.n2;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public static final a f386153d = new a();

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.mm.brand_service.i iVarC;
        if (gu.r.f256012a.f()) {
            ku.h.f294039a.a();
            ArrayList arrayList = new ArrayList();
            e0 e0VarC = n2.f206282a.c();
            LinkedList linkedList = (e0VarC == null || (iVarC = e0VarC.c(Database.DictDefaultMatchValue, 1)) == null) ? null : iVarC.f203825d;
            if (linkedList != null) {
                for (int size = linkedList.size() - 1; -1 < size; size--) {
                    l lVar = l.f386164a;
                    Object obj = linkedList.get(size);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    arrayList.add(lVar.b((com.tencent.wechat.mm.brand_service.h) obj));
                }
            }
            i8 i8Var = arrayList.size() == 1 ? (i8) arrayList.get(0) : null;
            if (i8Var != null) {
                a3.d().edit().putLong("brand_service_time_line_last_notify_msg_id", i8Var.getMsgId()).apply();
            }
        }
    }
}

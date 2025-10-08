package fz4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.wcdb.core.Database;
import com.tencent.wechat.mm.brand_service.e0;
import cv.n2;
import gu.t0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c implements n {

    /* renamed from: a, reason: collision with root package name */
    public final int f234407a;

    /* renamed from: b, reason: collision with root package name */
    public final int f234408b;

    public c(int i16, int i17) {
        this.f234407a = i16;
        this.f234408b = i17;
    }

    @Override // fz4.n
    public int a() {
        return this.f234408b;
    }

    @Override // fz4.n
    public void b(hy4.n nVar) {
        if (nVar != null) {
            nVar.next();
        }
    }

    @Override // fz4.n
    public void c(List list, m mVar) {
        com.tencent.wechat.mm.brand_service.i iVarC;
        if (list == null) {
            return;
        }
        ((t0) ((iu.i) n0.c(iu.i.class))).getClass();
        ArrayList<i8> arrayList = new ArrayList();
        e0 e0VarC = n2.f206282a.c();
        LinkedList linkedList = (e0VarC == null || (iVarC = e0VarC.c(Database.DictDefaultMatchValue, this.f234407a)) == null) ? null : iVarC.f203825d;
        if (linkedList != null) {
            for (int size = linkedList.size() - 1; -1 < size; size--) {
                vu.l lVar = vu.l.f386164a;
                Object obj = linkedList.get(size);
                o.f(obj, "get(...)");
                arrayList.add(lVar.b((com.tencent.wechat.mm.brand_service.h) obj));
            }
        }
        for (i8 i8Var : arrayList) {
            o.d(i8Var);
            list.add(i8Var);
        }
        m2.j("MicroMsg.ChattingBrandEcsTemplateMsgDataSource", "fillItem size:%d", Integer.valueOf(list.size()));
        if (mVar != null) {
            ((hy4.e) mVar).a();
        }
    }

    @Override // fz4.n
    public void close() {
    }

    @Override // fz4.n
    public long d() {
        return 0L;
    }
}

package xx2;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import ht4.i0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.q;
import oh5.f0;
import r53.i3;
import rg0.j1;
import xu4.a0;

/* loaded from: classes7.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f428211d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jt4.b f428212e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(j jVar, jt4.b bVar) {
        super(0);
        this.f428211d = jVar;
        this.f428212e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.HashInfo.HashUserNameMapStorage", "init start", null);
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_LAST_SYNC_COMM_USERNAMEMAP_V1_LONG_SYNC;
        long jT = r2VarD.t(y2Var, 0L);
        if (System.currentTimeMillis() - jT < 604800000) {
            m2.s("MicroMsg.HashInfo.HashUserNameMapStorage", "lastSyncTime: " + jT + ", not need to sync now~", null);
        } else {
            j1.u().d().x(y2Var, Long.valueOf(System.currentTimeMillis()));
            j jVar = this.f428211d;
            String strO3 = jVar.O3();
            if (strO3 == null || strO3.length() == 0) {
                m2.e("MicroMsg.HashInfo.HashUserNameMapStorage", "salt is empty", null);
            } else {
                LinkedHashSet<b> linkedHashSet = new LinkedHashSet();
                Cursor cursorK = ((u1) ((i3) j1.s(i3.class))).fa().K();
                if (cursorK != null) {
                    d3 d3Var = new d3();
                    while (cursorK.moveToNext()) {
                        d3Var.convertFrom(cursorK);
                        b bVar = new b();
                        bVar.field_UserName = d3Var.h1();
                        linkedHashSet.add(bVar);
                    }
                    cursorK.close();
                }
                b bVar2 = new b();
                bVar2.field_UserName = tf1.a.a();
                linkedHashSet.add(bVar2);
                m2.j("MicroMsg.HashInfo.HashUserNameMapStorage", "get contact done", null);
                for (b bVar3 : linkedHashSet) {
                    bVar3.field_HashUserName = jVar.L3(bVar3.field_UserName, jVar.O3());
                    bVar3.field_CommHashUserName = jVar.L3(bVar3.field_UserName, jVar.N3());
                    bVar3.field_HardCodeHashUserName = jVar.L3(bVar3.field_UserName, jVar.P3());
                }
                m2.j("MicroMsg.HashInfo.HashUserNameMapStorage", "compute salt done", null);
                i0 i0VarL2 = this.f428212e.L2();
                a0 a0Var = i0VarL2 instanceof a0 ? (a0) i0VarL2 : null;
                if (a0Var != null) {
                    j jVar2 = this.f428211d;
                    long jB = a0Var.b(Thread.currentThread().getId());
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        MvvmStorage.J3(jVar2, (b) it.next(), false, false, 6, null);
                    }
                    a0Var.h(jB);
                    m2.j("MicroMsg.HashInfo.HashUserNameMapStorage", "init end size:" + linkedHashSet.size(), null);
                } else {
                    m2.j("MicroMsg.HashInfo.HashUserNameMapStorage", "init end db is null size:" + linkedHashSet.size(), null);
                }
            }
        }
        return f0.f319900a;
    }
}

package qy4;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f340940a = new e();

    public final List a(String talker, int i16, long j16, long j17) {
        String str;
        String str2;
        o.g(talker, "talker");
        long jCurrentTimeMillis = System.currentTimeMillis();
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        StringBuilder sb6 = new StringBuilder("SELECT * FROM ( SELECT * FROM ");
        sb6.append(k8VarKa.ya(talker));
        sb6.append(" WHERE");
        sb6.append(k8VarKa.Ba(talker));
        if (j16 > 0) {
            str = " AND createTime > " + j16;
        } else {
            str = "";
        }
        sb6.append(str);
        if (j17 > 0) {
            str2 = " AND createTime >= " + j17;
        } else {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(" ORDER BY createTime ASC LIMIT ");
        sb6.append(i16);
        sb6.append(") ORDER BY createTime ASC");
        String string = sb6.toString();
        m2.j("MicroMsg.MsgInfoStorage", "getMsgAfterTimeCursor talk:%s limitCount:%d ", talker, Integer.valueOf(i16));
        Cursor cursorA = k8VarKa.f183579r.a(string, null, 0);
        ArrayList arrayList = new ArrayList();
        try {
            cursorA.moveToFirst();
            while (!cursorA.isAfterLast()) {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorA);
                arrayList.add(i8Var);
                cursorA.moveToNext();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MvvmMsgDataRepo", e16, "", new Object[0]);
        }
        if (m2.k()) {
            m2.j("MicroMsg.MvvmMsgDataRepo", "getMsgListAfter after fillItem:%s, cost:%s", Integer.valueOf(arrayList.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
        cursorA.close();
        return arrayList;
    }

    public final List b(String talker, int i16, long j16, long j17) {
        o.g(talker, "talker");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorH8 = ((u1) ((i3) j1.s(i3.class))).Ka().h8(talker, i16, j16, j17);
        ArrayList arrayList = new ArrayList();
        try {
            cursorH8.moveToFirst();
            while (!cursorH8.isAfterLast()) {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorH8);
                arrayList.add(i8Var);
                cursorH8.moveToNext();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MvvmMsgDataRepo", e16, "", new Object[0]);
        }
        if (m2.k()) {
            m2.j("MicroMsg.MvvmMsgDataRepo", "getMsgListBefore after fillItem:%s, cost:%s", Integer.valueOf(arrayList.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
        cursorH8.close();
        return arrayList;
    }

    public final List c(String talker, long j16, long j17, long j18) {
        o.g(talker, "talker");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j19 = j16 + 1;
        Cursor cursorK3 = ((u1) ((i3) j1.s(i3.class))).Ka().k3(talker, Math.max(j19, j17), Math.max(j19, j18));
        ArrayList arrayList = new ArrayList();
        try {
            cursorK3.moveToFirst();
            while (!cursorK3.isAfterLast()) {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursorK3);
                arrayList.add(i8Var);
                cursorK3.moveToNext();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MvvmMsgDataRepo", e16, "", new Object[0]);
        }
        if (m2.k()) {
            m2.j("MicroMsg.MvvmMsgDataRepo", "getMsgListCreateRange after fillItem:%s, cost:%s", Integer.valueOf(arrayList.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
        cursorK3.close();
        return arrayList;
    }
}

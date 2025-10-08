package hh1;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import ho1.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
import r53.i3;
import rg0.j1;
import vl1.x;

/* loaded from: classes7.dex */
public final class g {

    /* renamed from: d */
    public static final f f261617d = new f(null);

    /* renamed from: e */
    public static final oh5.g f261618e = oh5.h.a(e.f261616d);

    /* renamed from: f */
    public static final AtomicLong f261619f = new AtomicLong(-1);

    /* renamed from: a */
    public boolean f261620a;

    /* renamed from: b */
    public long f261621b = 1024;

    /* renamed from: c */
    public final HashMap f261622c = new HashMap();

    public final long a(String talker, long j16, long j17) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(talker, "talker");
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        k8VarKa.getClass();
        System.currentTimeMillis();
        int i16 = 0;
        Cursor cursorA = k8VarKa.f183579r.a("select * from message where talker=? AND createTime>=" + j16 + " AND createTime<=" + j17 + " AND (type IN (3,43,62,44) OR type & 65535 = 49)", new String[]{talker}, 0);
        System.currentTimeMillis();
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                try {
                    i8 i8Var = new i8();
                    i8Var.convertFrom(cursorA);
                    wg1.b bVarA = vg1.d.f381511a.a(i8Var.getType());
                    if (bVarA != null) {
                        i16++;
                        if (bVarA.c(i8Var, j17)) {
                            m2.j("MicroMsg.RoamBackup.BackupConversationsCalc", "Find a modified media, count=" + i16 + ", talker=" + talker + ", msgType=" + i8Var.getType() + ", createTime=" + i8Var.getCreateTime(), null);
                            long createTime = i8Var.getCreateTime();
                            ai5.b.a(cursorA, null);
                            return createTime;
                        }
                    }
                } finally {
                }
            }
            m2.j("MicroMsg.RoamBackup.BackupConversationsCalc", "[getConvMediaTimeMap] Query completed. Process item count=" + i16, null);
            ai5.b.a(cursorA, null);
        }
        return j17;
    }

    public final oh5.o b(String talker, long j16, long j17) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long j18;
        String str;
        String str2;
        f fVar;
        String str3;
        kotlin.jvm.internal.o.g(talker, "talker");
        String str4 = talker + '-' + ((int) (j16 / 1000));
        String str5 = str4 + "-media_size";
        String str6 = str4 + "-msg_count";
        f fVar2 = f261617d;
        long jP = fVar2.a().p(str5, 0L);
        long[] jArr = (long[]) this.f261622c.get(talker);
        long j19 = jArr != null ? jArr[0] : 0L;
        if (this.f261620a) {
            j18 = jP;
            str = str5;
            str2 = str6;
            fVar = fVar2;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jC = l0.c("EnMicroMsg");
            str = str5;
            Cursor cursorA = j1.u().f345459f.a("pragma freelist_count", null, 0);
            try {
                if (!cursorA.moveToFirst()) {
                    throw new RuntimeException("fail to execute 'pragma freelist_count'");
                }
                str2 = str6;
                fVar = fVar2;
                long j26 = cursorA.getInt(0);
                ai5.b.a(cursorA, null);
                cursorA = j1.u().f345459f.a("pragma page_size", null, 0);
                try {
                    if (!cursorA.moveToFirst()) {
                        throw new RuntimeException("fail to execute 'pragma page_size'");
                    }
                    j18 = jP;
                    long j27 = cursorA.getInt(0);
                    ai5.b.a(cursorA, null);
                    long j28 = j26 * j27;
                    m2.j("MicroMsg.RoamBackup.BackupConversationsCalc", "dbSize=" + jC + ", freelistCount=" + j26 + ", pageSize=" + j27 + ", freelistSize=" + j28 + ", elapsed=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                    cursorA = j1.u().f345459f.a("select count(*) from message", null, 0);
                    try {
                        if (!cursorA.moveToFirst()) {
                            throw new RuntimeException("fail to execute 'select count(msgId) from message'");
                        }
                        long j29 = cursorA.getInt(0);
                        ai5.b.a(cursorA, null);
                        this.f261621b = j29 != 0 ? (jC - j28) / j29 : 1L;
                        m2.j("MicroMsg.RoamBackup.BackupConversationsCalc", "messageCount=" + j29 + ", sizePerMsg=" + this.f261621b + ", elapsed=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                        this.f261620a = true;
                    } finally {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        if (j18 == j19) {
            str3 = str2;
            if (fVar.a().n(str3, 0) > 0) {
                m2.j("MicroMsg.RoamBackup.BackupConversationsCalc", "getEstimatedSize talker = %s, startTime = %s, endTime = %s, mmkv.decodeInt(msgKey) = %s, sizePerMsg = %s, savedMediaSize = %s", talker, Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(fVar.a().m(str3)), Long.valueOf(this.f261621b), Long.valueOf(j18));
                return new oh5.o(Long.valueOf((fVar.a().m(str3) * this.f261621b) + j19), Long.valueOf(fVar.a().m(str3) * this.f261621b), Long.valueOf(j19));
            }
        } else {
            str3 = str2;
        }
        int iW2 = ((u1) ((i3) j1.s(i3.class))).Ka().W2(talker, j16, j17);
        fVar.a().y(str, j19);
        fVar.a().x(str3, iW2);
        m2.j("MicroMsg.RoamBackup.BackupConversationsCalc", "getEstimatedSize talker = %s, startTime = %s, endTime = %s, msgCount = %s, sizePerMsg = %s, mediaSize = %s", talker, Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(iW2), Long.valueOf(this.f261621b), Long.valueOf(j19));
        long j36 = iW2;
        return new oh5.o(Long.valueOf((this.f261621b * j36) + j19), Long.valueOf(j36 * this.f261621b), Long.valueOf(j19));
    }

    public final long c(long j16, long j17) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m2.j("MicroMsg.RoamBackup.BackupConversationsCalc", "start prepareMediaInfo", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        f261617d.b(true);
        HashMap map = this.f261622c;
        map.clear();
        Cursor cursorI2 = x.f384279a.l().i2(j16, j17);
        long j18 = 0;
        if (cursorI2 != null) {
            while (cursorI2.moveToNext()) {
                try {
                    String string = cursorI2.getString(0);
                    long[] jArr = {cursorI2.getLong(1), cursorI2.getLong(2), cursorI2.getLong(3)};
                    j18 += jArr[0];
                    kotlin.jvm.internal.o.d(string);
                    map.put(string, jArr);
                } finally {
                }
            }
            ai5.b.a(cursorI2, null);
        }
        m2.j("MicroMsg.RoamBackup.BackupConversationsCalc", "prepareMediaInfo done, mediaTotalSize=" + j18 + ", mapSize=" + map.size() + ", elapsed=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return j18;
    }
}

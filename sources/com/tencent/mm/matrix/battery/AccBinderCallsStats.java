package com.tencent.mm.matrix.battery;

import android.os.Parcelable;
import bv4.n0;
import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import fl0.a;
import fl0.b;
import gl0.m;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sg.l;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001%B\u0007\u00a2\u0006\u0004\b\"\u0010#J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000J\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R:\u0010\u001c\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001b0\u001a0\u001a8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/matrix/battery/AccBinderCallsStats;", "Lcom/tencent/matrix/battery/accumulate/persist/FlattParcelable;", "", "getCurrVer", "getSize", "describeContents", "another", "Loh5/f0;", "merge", "", "isExpired", "isInvalid", "", "accProcName", "Ljava/lang/String;", "getAccProcName", "()Ljava/lang/String;", "setAccProcName", "(Ljava/lang/String;)V", "", "accBeginTime", "J", "getAccBeginTime", "()J", "setAccBeginTime", "(J)V", "", "Lcom/tencent/mm/matrix/battery/BinderTracker$Timer;", "accBinderCallsStats", "Ljava/util/Map;", "getAccBinderCallsStats", "()Ljava/util/Map;", "setAccBinderCallsStats", "(Ljava/util/Map;)V", "<init>", "()V", "Companion", "fl0/b", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class AccBinderCallsStats extends FlattParcelable {
    private static final int ACC_FIELD_COUNT = 3;
    private static final int VERSION = 4;

    @FlattProperty(index = 2, type = long.class, workProc = FlattProperty.PROC_ALL)
    private long accBeginTime;
    public static final b Companion = new b(null);
    public static final Parcelable.Creator<AccBinderCallsStats> CREATOR = new a();

    @FlattProperty(index = 1, type = String.class, workProc = FlattProperty.PROC_ALL)
    private String accProcName = "";

    @FlattProperty(index = 3, type = Map.class, workProc = FlattProperty.PROC_ALL)
    private Map<String, ? extends Map<String, BinderTracker$Timer>> accBinderCallsStats = new LinkedHashMap();

    @Override // com.tencent.matrix.battery.accumulate.persist.FlattParcelable, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final long getAccBeginTime() {
        return this.accBeginTime;
    }

    public final Map<String, Map<String, BinderTracker$Timer>> getAccBinderCallsStats() {
        return this.accBinderCallsStats;
    }

    public final String getAccProcName() {
        return this.accProcName;
    }

    @Override // com.tencent.matrix.battery.accumulate.persist.FlattParcelable
    public int getCurrVer() {
        return 4;
    }

    @Override // com.tencent.matrix.battery.accumulate.persist.FlattParcelable
    public int getSize() {
        return 3;
    }

    public final boolean isExpired() {
        return this.accBeginTime < ((m) ((l) n0.c(l.class))).sa();
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[LOOP:2: B:95:0x001f->B:162:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isInvalid() {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.matrix.battery.AccBinderCallsStats.isInvalid():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void merge(com.tencent.mm.matrix.battery.AccBinderCallsStats r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            java.lang.String r2 = "another"
            kotlin.jvm.internal.o.g(r1, r2)
            long r2 = r1.accBeginTime
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            long r3 = r2.longValue()
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r8 = 1
            r9 = 0
            if (r7 <= 0) goto L27
            long r10 = r0.accBeginTime
            int r7 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r7 <= 0) goto L25
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 >= 0) goto L27
        L25:
            r3 = r8
            goto L28
        L27:
            r3 = r9
        L28:
            if (r3 == 0) goto L2b
            goto L2c
        L2b:
            r2 = 0
        L2c:
            if (r2 == 0) goto L34
            long r2 = r2.longValue()
            r0.accBeginTime = r2
        L34:
            java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, com.tencent.mm.matrix.battery.BinderTracker$Timer>> r1 = r1.accBinderCallsStats
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L3e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lc6
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            java.util.Map r2 = (java.util.Map) r2
            boolean r4 = r2.isEmpty()
            r4 = r4 ^ r8
            if (r4 == 0) goto L3e
            java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, com.tencent.mm.matrix.battery.BinderTracker$Timer>> r4 = r0.accBinderCallsStats
            java.util.Map r4 = r0.asMutable(r4)
            java.lang.Object r7 = r4.get(r3)
            if (r7 != 0) goto L71
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            r4.put(r3, r7)
        L71:
            java.util.Map r7 = (java.util.Map) r7
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L7b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3e
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.getValue()
            com.tencent.mm.matrix.battery.BinderTracker$Timer r3 = (com.tencent.mm.matrix.battery.BinderTracker$Timer) r3
            java.util.Map r10 = r0.asMutable(r7)
            java.lang.Object r11 = r10.get(r4)
            if (r11 != 0) goto Lad
            com.tencent.mm.matrix.battery.BinderTracker$Timer r11 = new com.tencent.mm.matrix.battery.BinderTracker$Timer
            r13 = 0
            r14 = 0
            r16 = 3
            r17 = 0
            r12 = r11
            r12.<init>(r13, r14, r16, r17)
            r10.put(r4, r11)
        Lad:
            com.tencent.mm.matrix.battery.BinderTracker$Timer r11 = (com.tencent.mm.matrix.battery.BinderTracker$Timer) r11
            int r4 = r11.f64681d
            int r10 = r3.f64681d
            if (r10 >= 0) goto Lb6
            r10 = r9
        Lb6:
            int r4 = r4 + r10
            r11.f64681d = r4
            long r12 = r11.f64682e
            long r3 = r3.f64682e
            int r10 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r10 >= 0) goto Lc2
            r3 = r5
        Lc2:
            long r12 = r12 + r3
            r11.f64682e = r12
            goto L7b
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.matrix.battery.AccBinderCallsStats.merge(com.tencent.mm.matrix.battery.AccBinderCallsStats):void");
    }

    public final void setAccBeginTime(long j16) {
        this.accBeginTime = j16;
    }

    public final void setAccBinderCallsStats(Map<String, ? extends Map<String, BinderTracker$Timer>> map) {
        o.g(map, "<set-?>");
        this.accBinderCallsStats = map;
    }

    public final void setAccProcName(String str) {
        o.g(str, "<set-?>");
        this.accProcName = str;
    }
}

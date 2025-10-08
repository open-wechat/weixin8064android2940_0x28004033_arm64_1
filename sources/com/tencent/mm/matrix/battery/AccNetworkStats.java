package com.tencent.mm.matrix.battery;

import android.os.Parcelable;
import bv4.n0;
import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import fl0.c;
import fl0.d;
import gl0.m;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sg.l;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u000e\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007\u00a2\u0006\u0004\b$\u0010%J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0000R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R:\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00130\u001a0\u001a8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R:\u0010!\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00130\u001a0\u001a8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 \u00a8\u0006("}, d2 = {"Lcom/tencent/mm/matrix/battery/AccNetworkStats;", "Lcom/tencent/matrix/battery/accumulate/persist/FlattParcelable;", "", "getCurrVer", "getSize", "describeContents", "", "isExpired", "isInvalid", "another", "Loh5/f0;", "merge", "", "accProcName", "Ljava/lang/String;", "getAccProcName", "()Ljava/lang/String;", "setAccProcName", "(Ljava/lang/String;)V", "", "accBeginTime", "J", "getAccBeginTime", "()J", "setAccBeginTime", "(J)V", "", "accRxStats", "Ljava/util/Map;", "getAccRxStats", "()Ljava/util/Map;", "setAccRxStats", "(Ljava/util/Map;)V", "accTxStats", "getAccTxStats", "setAccTxStats", "<init>", "()V", "Companion", "fl0/d", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class AccNetworkStats extends FlattParcelable {
    private static final int ACC_FIELD_COUNT = 4;
    private static final int VERSION = 1;

    @FlattProperty(index = 2, type = long.class, workProc = FlattProperty.PROC_ALL)
    private long accBeginTime;

    @FlattProperty(index = 1, type = String.class, workProc = FlattProperty.PROC_ALL)
    private String accProcName = "";

    @FlattProperty(index = 3, type = Map.class, workProc = FlattProperty.PROC_ALL)
    private Map<String, ? extends Map<String, Long>> accRxStats = new LinkedHashMap();

    @FlattProperty(index = 4, type = Map.class, workProc = FlattProperty.PROC_ALL)
    private Map<String, ? extends Map<String, Long>> accTxStats = new LinkedHashMap();
    public static final d Companion = new d(null);
    public static final Parcelable.Creator<AccNetworkStats> CREATOR = new c();

    @Override // com.tencent.matrix.battery.accumulate.persist.FlattParcelable, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final long getAccBeginTime() {
        return this.accBeginTime;
    }

    public final String getAccProcName() {
        return this.accProcName;
    }

    public final Map<String, Map<String, Long>> getAccRxStats() {
        return this.accRxStats;
    }

    public final Map<String, Map<String, Long>> getAccTxStats() {
        return this.accTxStats;
    }

    @Override // com.tencent.matrix.battery.accumulate.persist.FlattParcelable
    public int getCurrVer() {
        return 1;
    }

    @Override // com.tencent.matrix.battery.accumulate.persist.FlattParcelable
    public int getSize() {
        return 4;
    }

    public final boolean isExpired() {
        return this.accBeginTime < ((m) ((l) n0.c(l.class))).sa();
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[LOOP:4: B:47:0x009d->B:123:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[LOOP:6: B:11:0x0022->B:133:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isInvalid() {
        /*
            Method dump skipped, instructions count: 591
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.matrix.battery.AccNetworkStats.isInvalid():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void merge(com.tencent.mm.matrix.battery.AccNetworkStats r13) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.matrix.battery.AccNetworkStats.merge(com.tencent.mm.matrix.battery.AccNetworkStats):void");
    }

    public final void setAccBeginTime(long j16) {
        this.accBeginTime = j16;
    }

    public final void setAccProcName(String str) {
        o.g(str, "<set-?>");
        this.accProcName = str;
    }

    public final void setAccRxStats(Map<String, ? extends Map<String, Long>> map) {
        o.g(map, "<set-?>");
        this.accRxStats = map;
    }

    public final void setAccTxStats(Map<String, ? extends Map<String, Long>> map) {
        o.g(map, "<set-?>");
        this.accTxStats = map;
    }
}

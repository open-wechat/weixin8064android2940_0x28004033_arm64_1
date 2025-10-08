package com.tencent.matrix.battery;

import android.os.Parcelable;
import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rg.l1;
import rg.m1;

@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007\u00a2\u0006\u0004\b\u001f\u0010 J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R.\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u00148\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u00148\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001a\u00a8\u0006#"}, d2 = {"com/tencent/matrix/battery/TaskProfiler$AccTaskJiffyStats", "Lcom/tencent/matrix/battery/accumulate/persist/FlattParcelable;", "", "getCurrVer", "getSize", "describeContents", "", "accProcName", "Ljava/lang/String;", "getAccProcName", "()Ljava/lang/String;", "setAccProcName", "(Ljava/lang/String;)V", "", "accBeginTime", "J", "getAccBeginTime", "()J", "setAccBeginTime", "(J)V", "", "accRunTaskStats", "Ljava/util/Map;", "getAccRunTaskStats", "()Ljava/util/Map;", "setAccRunTaskStats", "(Ljava/util/Map;)V", "Lcom/tencent/matrix/battery/TaskProfiler$Timer;", "accFinTaskStats", "getAccFinTaskStats", "setAccFinTaskStats", "<init>", "()V", "Companion", "rg/m1", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class TaskProfiler$AccTaskJiffyStats extends FlattParcelable {
    private static final int ACC_FIELD_COUNT = 4;
    private static final int VERSION = 1;

    @FlattProperty(index = 2, type = long.class, workProc = FlattProperty.PROC_ALL)
    private long accBeginTime;
    public static final m1 Companion = new m1(null);
    public static final Parcelable.Creator<TaskProfiler$AccTaskJiffyStats> CREATOR = new l1();

    @FlattProperty(index = 1, type = String.class, workProc = FlattProperty.PROC_ALL)
    private String accProcName = "";

    @FlattProperty(index = 3, type = Map.class, workProc = FlattProperty.PROC_ALL)
    private Map<String, Long> accRunTaskStats = new LinkedHashMap();

    @FlattProperty(index = 4, type = Map.class, workProc = FlattProperty.PROC_ALL)
    private Map<String, TaskProfiler$Timer> accFinTaskStats = new LinkedHashMap();

    @Override // com.tencent.matrix.battery.accumulate.persist.FlattParcelable, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final long getAccBeginTime() {
        return this.accBeginTime;
    }

    public final Map<String, TaskProfiler$Timer> getAccFinTaskStats() {
        return this.accFinTaskStats;
    }

    public final String getAccProcName() {
        return this.accProcName;
    }

    public final Map<String, Long> getAccRunTaskStats() {
        return this.accRunTaskStats;
    }

    @Override // com.tencent.matrix.battery.accumulate.persist.FlattParcelable
    public int getCurrVer() {
        return 1;
    }

    @Override // com.tencent.matrix.battery.accumulate.persist.FlattParcelable
    public int getSize() {
        return 4;
    }

    public final void setAccBeginTime(long j16) {
        this.accBeginTime = j16;
    }

    public final void setAccFinTaskStats(Map<String, TaskProfiler$Timer> map) {
        o.g(map, "<set-?>");
        this.accFinTaskStats = map;
    }

    public final void setAccProcName(String str) {
        o.g(str, "<set-?>");
        this.accProcName = str;
    }

    public final void setAccRunTaskStats(Map<String, Long> map) {
        o.g(map, "<set-?>");
        this.accRunTaskStats = map;
    }
}

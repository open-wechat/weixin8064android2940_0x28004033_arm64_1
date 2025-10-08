package com.tencent.mm.matrix.battery;

import android.os.Parcelable;
import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import fl0.t2;
import fl0.u2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007\u00a2\u0006\u0004\b\u001f\u0010 J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R:\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u00140\u00148\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR:\u0010\u001c\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u00140\u00148\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001a\u00a8\u0006#"}, d2 = {"com/tencent/mm/matrix/battery/NetSceneProfiler$AccCgiStats", "Lcom/tencent/matrix/battery/accumulate/persist/FlattParcelable;", "", "getCurrVer", "getSize", "describeContents", "", "accProcName", "Ljava/lang/String;", "getAccProcName", "()Ljava/lang/String;", "setAccProcName", "(Ljava/lang/String;)V", "", "accBeginTime", "J", "getAccBeginTime", "()J", "setAccBeginTime", "(J)V", "", "accRunCgiStats", "Ljava/util/Map;", "getAccRunCgiStats", "()Ljava/util/Map;", "setAccRunCgiStats", "(Ljava/util/Map;)V", "Lcom/tencent/mm/matrix/battery/BinderTracker$Timer;", "accFinCgiStats", "getAccFinCgiStats", "setAccFinCgiStats", "<init>", "()V", "Companion", "fl0/u2", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class NetSceneProfiler$AccCgiStats extends FlattParcelable {
    private static final int ACC_FIELD_COUNT = 4;
    private static final int VERSION = 1;

    @FlattProperty(index = 2, type = long.class, workProc = FlattProperty.PROC_ALL)
    private long accBeginTime;
    public static final u2 Companion = new u2(null);
    public static final Parcelable.Creator<NetSceneProfiler$AccCgiStats> CREATOR = new t2();

    @FlattProperty(index = 1, type = String.class, workProc = FlattProperty.PROC_ALL)
    private String accProcName = "";

    @FlattProperty(index = 3, type = Map.class, workProc = FlattProperty.PROC_ALL)
    private Map<String, ? extends Map<String, Long>> accRunCgiStats = new LinkedHashMap();

    @FlattProperty(index = 4, type = Map.class, workProc = FlattProperty.PROC_ALL)
    private Map<String, ? extends Map<String, BinderTracker$Timer>> accFinCgiStats = new LinkedHashMap();

    @Override // com.tencent.matrix.battery.accumulate.persist.FlattParcelable, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final long getAccBeginTime() {
        return this.accBeginTime;
    }

    public final Map<String, Map<String, BinderTracker$Timer>> getAccFinCgiStats() {
        return this.accFinCgiStats;
    }

    public final String getAccProcName() {
        return this.accProcName;
    }

    public final Map<String, Map<String, Long>> getAccRunCgiStats() {
        return this.accRunCgiStats;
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

    public final void setAccFinCgiStats(Map<String, ? extends Map<String, BinderTracker$Timer>> map) {
        o.g(map, "<set-?>");
        this.accFinCgiStats = map;
    }

    public final void setAccProcName(String str) {
        o.g(str, "<set-?>");
        this.accProcName = str;
    }

    public final void setAccRunCgiStats(Map<String, ? extends Map<String, Long>> map) {
        o.g(map, "<set-?>");
        this.accRunCgiStats = map;
    }
}

package com.tencent.pigeon.weapm;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/pigeon/weapm/FlutterStartUpTransitionReportInfo;", "", "transitionStartMills", "", "transitionEndMills", "transitionMode", "(JJJ)V", "getTransitionEndMills", "()J", "getTransitionMode", "getTransitionStartMills", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class FlutterStartUpTransitionReportInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long transitionEndMills;
    private final long transitionMode;
    private final long transitionStartMills;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/weapm/FlutterStartUpTransitionReportInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/weapm/FlutterStartUpTransitionReportInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FlutterStartUpTransitionReportInfo fromList(List<? extends Object> list) {
            long jLongValue;
            long jLongValue2;
            long jLongValue3;
            o.g(list, "list");
            Object obj = list.get(0);
            if (obj instanceof Integer) {
                jLongValue = ((Number) obj).intValue();
            } else {
                o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj).longValue();
            }
            long j16 = jLongValue;
            Object obj2 = list.get(1);
            if (obj2 instanceof Integer) {
                jLongValue2 = ((Number) obj2).intValue();
            } else {
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue2 = ((Long) obj2).longValue();
            }
            long j17 = jLongValue2;
            Object obj3 = list.get(2);
            if (obj3 instanceof Integer) {
                jLongValue3 = ((Number) obj3).intValue();
            } else {
                o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                jLongValue3 = ((Long) obj3).longValue();
            }
            return new FlutterStartUpTransitionReportInfo(j16, j17, jLongValue3);
        }
    }

    public FlutterStartUpTransitionReportInfo(long j16, long j17, long j18) {
        this.transitionStartMills = j16;
        this.transitionEndMills = j17;
        this.transitionMode = j18;
    }

    public static /* synthetic */ FlutterStartUpTransitionReportInfo copy$default(FlutterStartUpTransitionReportInfo flutterStartUpTransitionReportInfo, long j16, long j17, long j18, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = flutterStartUpTransitionReportInfo.transitionStartMills;
        }
        long j19 = j16;
        if ((i16 & 2) != 0) {
            j17 = flutterStartUpTransitionReportInfo.transitionEndMills;
        }
        long j26 = j17;
        if ((i16 & 4) != 0) {
            j18 = flutterStartUpTransitionReportInfo.transitionMode;
        }
        return flutterStartUpTransitionReportInfo.copy(j19, j26, j18);
    }

    /* renamed from: component1, reason: from getter */
    public final long getTransitionStartMills() {
        return this.transitionStartMills;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTransitionEndMills() {
        return this.transitionEndMills;
    }

    /* renamed from: component3, reason: from getter */
    public final long getTransitionMode() {
        return this.transitionMode;
    }

    public final FlutterStartUpTransitionReportInfo copy(long transitionStartMills, long transitionEndMills, long transitionMode) {
        return new FlutterStartUpTransitionReportInfo(transitionStartMills, transitionEndMills, transitionMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlutterStartUpTransitionReportInfo)) {
            return false;
        }
        FlutterStartUpTransitionReportInfo flutterStartUpTransitionReportInfo = (FlutterStartUpTransitionReportInfo) other;
        return this.transitionStartMills == flutterStartUpTransitionReportInfo.transitionStartMills && this.transitionEndMills == flutterStartUpTransitionReportInfo.transitionEndMills && this.transitionMode == flutterStartUpTransitionReportInfo.transitionMode;
    }

    public final long getTransitionEndMills() {
        return this.transitionEndMills;
    }

    public final long getTransitionMode() {
        return this.transitionMode;
    }

    public final long getTransitionStartMills() {
        return this.transitionStartMills;
    }

    public int hashCode() {
        return (((Long.hashCode(this.transitionStartMills) * 31) + Long.hashCode(this.transitionEndMills)) * 31) + Long.hashCode(this.transitionMode);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.transitionStartMills), Long.valueOf(this.transitionEndMills), Long.valueOf(this.transitionMode));
    }

    public String toString() {
        return "FlutterStartUpTransitionReportInfo(transitionStartMills=" + this.transitionStartMills + ", transitionEndMills=" + this.transitionEndMills + ", transitionMode=" + this.transitionMode + ')';
    }
}

package cg;

import com.google.protobuf.d4;
import com.google.protobuf.j6;
import com.google.protobuf.r3;

/* loaded from: classes14.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final r3 f23551a;

    /* renamed from: b, reason: collision with root package name */
    public static final j6 f23552b;

    /* renamed from: c, reason: collision with root package name */
    public static final r3 f23553c;

    /* renamed from: d, reason: collision with root package name */
    public static final j6 f23554d;

    static {
        d4 d4VarN = d4.n(new String[]{"\n\u000bPFS12.proto\u0012\u0005PFS12\"\u0095\u0001\n\rTaskTimeTrace\u0012\u000f\n\u0007task_id\u0018\u0001 \u0001(\r\u0012\u0011\n\ttask_name\u0018\u0002 \u0001(\t\u0012\u0010\n\btask_tag\u0018\u0003 \u0001(\t\u0012\u0012\n\nstart_time\u0018\u0004 \u0001(\u0001\u0012\u0010\n\bduration\u0018\u0005 \u0001(\u0001\u0012\u0013\n\u000btask_traits\u0018\u0006 \u0001(\u0004\u0012\u0013\n\u000bsub_task_id\u0018\n \u0003(\r\"v\n\tTimeTrace\u0012\u0010\n\btrace_id\u0018\u0001 \u0001(\t\u0012\u0012\n\ntrace_name\u0018\u0002 \u0001(\t\u0012\u0014\n\froot_task_id\u0018\u0003 \u0001(\r\u0012-\n\u000ftask_time_trace\u0018\u0004 \u0003(\u000b2\u0014.PFS12.TaskTimeTraceB#\n\u001acom.tencent.maas.profilingB\u0005PFS12b\u0006proto3"}, new d4[0]);
        r3 r3Var = (r3) d4VarN.l().get(0);
        f23551a = r3Var;
        f23552b = new j6(r3Var, new String[]{"TaskId", "TaskName", "TaskTag", "StartTime", "Duration", "TaskTraits", "SubTaskId"});
        r3 r3Var2 = (r3) d4VarN.l().get(1);
        f23553c = r3Var2;
        f23554d = new j6(r3Var2, new String[]{"TraceId", "TraceName", "RootTaskId", "TaskTimeTrace"});
    }
}

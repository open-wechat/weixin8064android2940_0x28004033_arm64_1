package qh;

import com.tencent.matrix.util.MemInfo;
import di5.r;
import java.util.Arrays;
import oh5.f0;

/* loaded from: classes10.dex */
public final class f extends kotlin.jvm.internal.q implements r {

    /* renamed from: d, reason: collision with root package name */
    public static final f f336942d = new f();

    public f() {
        super(4);
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        MemInfo[] amsMemInfos = (MemInfo[]) obj3;
        MemInfo[] debugMemInfos = (MemInfo[]) obj4;
        kotlin.jvm.internal.o.g(amsMemInfos, "amsMemInfos");
        kotlin.jvm.internal.o.g(debugMemInfos, "debugMemInfos");
        StringBuilder sb6 = new StringBuilder("sum pss of all process over threshold: amsSumPss = ");
        sb6.append(iIntValue);
        sb6.append(" KB, debugSumPss = ");
        sb6.append(iIntValue2);
        sb6.append(" KB amsMemDetail: ");
        String string = Arrays.toString(amsMemInfos);
        kotlin.jvm.internal.o.f(string, "java.util.Arrays.toString(this)");
        sb6.append(string);
        sb6.append("\n==========\ndebugMemDetail: ");
        String string2 = Arrays.toString(debugMemInfos);
        kotlin.jvm.internal.o.f(string2, "java.util.Arrays.toString(this)");
        sb6.append(string2);
        vi.j.b("Matrix.monitor.AppBgSumPssMonitor", sb6.toString(), new Object[0]);
        return f0.f319900a;
    }
}

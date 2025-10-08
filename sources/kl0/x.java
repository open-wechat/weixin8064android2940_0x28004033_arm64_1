package kl0;

import android.util.Log;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wxperf.thread.ThreadInspect;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final x f291301d = new x();

    public x() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String[] strArr = (String[]) obj;
        Throwable th6 = new Throwable();
        String localCurrentThread = ThreadInspect.init() ? ThreadInspect.getLocalCurrentThread() : null;
        StringBuilder sb6 = new StringBuilder("onSetHiddenApiExemptions: ");
        String string = Arrays.toString(strArr);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append(",java=");
        sb6.append(Log.getStackTraceString(th6));
        sb6.append(", native=");
        sb6.append(localCurrentThread);
        m2.s("MicroMsg.JniHookHandler", sb6.toString(), null);
        if ((strArr != null && strArr.length == 1) && kotlin.jvm.internal.o.b(strArr[0], "L") && nl.o.j(false, 1, null)) {
            ((rd5.t0) rd5.t0.f344539d).j(new w(th6, strArr, localCurrentThread), 10000L);
        }
        return Integer.valueOf((kotlin.jvm.internal.o.b(strArr, new String[]{"L"}) && nl.o.b()) ? 1 : 0);
    }
}

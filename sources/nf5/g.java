package nf5;

import com.tencent.shadow.dynamic.host.ErrorInfo;
import com.tencent.wva.hostsdk.WVAException;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class g {
    public g(i iVar) {
    }

    public final WVAException a(ErrorInfo errorInfo, Object obj) {
        o.g(errorInfo, "errorInfo");
        return obj == null ? new WVAException(errorInfo) : obj instanceof Throwable ? new WVAException(errorInfo, (Throwable) obj) : obj instanceof String ? new WVAException(errorInfo, (String) obj) : new WVAException(errorInfo, obj, null, null);
    }
}

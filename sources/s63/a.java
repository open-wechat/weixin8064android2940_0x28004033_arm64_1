package s63;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes7.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentSkipListSet f352257a = new ConcurrentSkipListSet();

    public static synchronized boolean a(long j16) {
        try {
        } catch (Exception e16) {
            m2.e("MicroMsg.MMSightCaptureVideoRemuxStatus", "isMsgRemuxing error: %s", e16.getMessage());
            return false;
        }
        return f352257a.contains(Long.valueOf(j16));
    }
}

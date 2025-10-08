package d84;

import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.unit_rc.BaseObject;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.y0;
import wk5.n0;

/* loaded from: classes.dex */
public final class s extends BaseObject {

    /* renamed from: d */
    public static final s f209078d = new s();

    /* renamed from: e */
    public static final oh5.g f209079e = oh5.h.a(r.f209077d);

    static {
        new LinkedList();
        new ConcurrentHashMap();
        y0.b();
    }

    public final String g0(String listenId, int i16, String audioUrl, String str) {
        kotlin.jvm.internal.o.g(listenId, "listenId");
        kotlin.jvm.internal.o.g(audioUrl, "audioUrl");
        boolean z16 = false;
        if (str != null && (!n0.K(str))) {
            z16 = true;
        }
        if (z16) {
            return "ting_" + i16 + '_' + listenId + "_cacheKey_" + str;
        }
        char[] cArr = z2.f182641a;
        return "ting_" + i16 + '_' + listenId + '_' + z2.b(audioUrl.getBytes());
    }

    public final String j0(String taskKeyId) {
        kotlin.jvm.internal.o.g(taskKeyId, "taskKeyId");
        return ((String) ((oh5.n) f209079e).getValue()) + '/' + taskKeyId + ".player";
    }
}

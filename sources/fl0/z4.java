package fl0;

import com.tencent.mm.feature.performance.api.IThreadProfiler$PthreadHookMsg;
import com.tencent.mm.sdk.platformtools.d8;
import java.util.Comparator;

/* loaded from: classes9.dex */
public final class z4 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(d8.a(((IThreadProfiler$PthreadHookMsg.PthreadMsg) obj2).getCount())), Integer.valueOf(d8.a(((IThreadProfiler$PthreadHookMsg.PthreadMsg) obj).getCount())));
    }
}

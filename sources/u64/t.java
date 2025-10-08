package u64;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f370380a;

    public t(List trackList) {
        kotlin.jvm.internal.o.g(trackList, "trackList");
        ArrayList arrayList = new ArrayList();
        this.f370380a = arrayList;
        arrayList.addAll(trackList);
        if (arrayList.isEmpty()) {
            return;
        }
        long j16 = 0;
        int i16 = 0;
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            s sVar = (s) obj;
            long j17 = (long) ((sVar.f370376e - sVar.f370375d) / sVar.f370377f);
            sVar.f370373b = j16;
            j16 += j17;
            sVar.f370374c = j16;
            i16 = i17;
        }
    }
}

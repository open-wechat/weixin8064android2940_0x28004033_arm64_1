package b24;

import java.util.Comparator;

/* loaded from: classes4.dex */
public final class m implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long j16 = ((e24.f) obj2).field_updateTime;
        if (j16 == 0) {
            j16 = r9.field_storyPostTime * 1000;
        }
        Long lValueOf = Long.valueOf(j16);
        long j17 = ((e24.f) obj).field_updateTime;
        if (j17 == 0) {
            j17 = r8.field_storyPostTime * 1000;
        }
        return rh5.a.b(lValueOf, Long.valueOf(j17));
    }
}

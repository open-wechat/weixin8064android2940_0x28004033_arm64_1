package hs2;

import fs2.w;
import java.util.Comparator;

/* loaded from: classes7.dex */
public class e implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final e f264702d = new e();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long j16 = ((w) obj2).f233146f;
        long j17 = ((w) obj).f233146f;
        if (j16 < j17) {
            return -1;
        }
        return j16 == j17 ? 0 : 1;
    }
}

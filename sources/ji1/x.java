package ji1;

import com.tencent.mm.plugin.ball.model.BallInfo;
import java.util.Comparator;

/* loaded from: classes6.dex */
public class x implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        BallInfo ballInfo = (BallInfo) obj;
        BallInfo ballInfo2 = (BallInfo) obj2;
        boolean z16 = ballInfo.I;
        if (z16 && !ballInfo2.I) {
            return 1;
        }
        if (z16 || !ballInfo2.I) {
            long j16 = ballInfo.C;
            long j17 = ballInfo2.C;
            if (j16 <= j17) {
                return j16 < j17 ? 1 : 0;
            }
        }
        return -1;
    }
}

package ji1;

import com.tencent.mm.plugin.ball.model.BallInfo;
import java.util.Comparator;

/* loaded from: classes6.dex */
public class y implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long j16 = ((BallInfo) obj).C;
        long j17 = ((BallInfo) obj2).C;
        if (j16 > j17) {
            return -1;
        }
        return j16 < j17 ? 1 : 0;
    }
}

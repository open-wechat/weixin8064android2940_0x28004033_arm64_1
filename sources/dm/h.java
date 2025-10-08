package dm;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes4.dex */
public class h extends i {
    public String I1;
    public int J1;
    public int K1;
    public CdnLogic.BatchSnsReqImageData[] L1;
    public int M1 = 0;
    public volatile boolean N1 = false;

    @Override // dm.i
    public String toString() {
        return String.format("feedId: %s, count:%d", this.I1, Integer.valueOf(this.K1));
    }
}

package dm;

/* loaded from: classes4.dex */
public class i extends l {
    public int A1;
    public int B1;
    public boolean C1;
    public String D1;
    public String E1;
    public String F1 = "";
    public int G1 = -1;
    public int H1 = 0;

    /* renamed from: u1, reason: collision with root package name */
    public String f214940u1;

    /* renamed from: v1, reason: collision with root package name */
    public String f214941v1;

    /* renamed from: w1, reason: collision with root package name */
    public String f214942w1;

    /* renamed from: x1, reason: collision with root package name */
    public String f214943x1;

    /* renamed from: y1, reason: collision with root package name */
    public String[] f214944y1;

    /* renamed from: z1, reason: collision with root package name */
    public String[] f214945z1;

    public i() {
        this.K = true;
    }

    public final String k(String[] strArr) {
        String str = "";
        if (strArr != null && strArr.length != 0) {
            for (String str2 : strArr) {
                str = str + str2 + ",";
            }
        }
        return str;
    }

    public String toString() {
        return String.format("mediaId:%s, url:%s, host:%s, referer:%s, savepath:%s, iplist:%s, slaveIplist:%siplistSource:%d, dcSource:%d, isColdSnsData:%b, signalQuality:%s, snsScene:%s", this.field_mediaId, this.f214940u1, this.f214941v1, this.f214942w1, this.f214943x1, k(this.f214944y1), k(this.f214945z1), Integer.valueOf(this.A1), Integer.valueOf(this.B1), Boolean.valueOf(this.C1), this.D1, this.E1);
    }
}

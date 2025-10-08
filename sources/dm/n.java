package dm;

/* loaded from: classes14.dex */
public class n extends l {
    public String A1;
    public int B1;
    public int C1;
    public String D1;
    public String E1;
    public long F1 = 0;
    public long G1 = 0;
    public String H1 = "";
    public boolean I1 = false;
    public String J1 = "";
    public String K1 = "";
    public String L1 = "";
    public int M1 = 0;
    public long N1 = 0;
    public String O1;
    public String P1;
    public boolean Q1;
    public boolean R1;
    public String S1;
    public m T1;

    /* renamed from: u1, reason: collision with root package name */
    public long f214976u1;

    /* renamed from: v1, reason: collision with root package name */
    public String f214977v1;

    /* renamed from: w1, reason: collision with root package name */
    public String f214978w1;

    /* renamed from: x1, reason: collision with root package name */
    public int f214979x1;

    /* renamed from: y1, reason: collision with root package name */
    public int f214980y1;

    /* renamed from: z1, reason: collision with root package name */
    public String f214981z1;

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("{isPlayMode: ");
        stringBuffer.append(this.f214980y1);
        stringBuffer.append(" videoFormat: ");
        stringBuffer.append(this.field_requestVideoFormat);
        stringBuffer.append(" initialDownloadLength : ");
        stringBuffer.append(this.f214969v);
        stringBuffer.append(" initialDownloadOffset : ");
        stringBuffer.append(this.f214970w);
        stringBuffer.append(" videoXmlTotalLen : ");
        stringBuffer.append(this.f214979x1);
        stringBuffer.append(" videoTaskType : ");
        stringBuffer.append(this.W);
        stringBuffer.append(" filename : ");
        stringBuffer.append(this.f214977v1);
        if (i()) {
            stringBuffer.append(" url : ");
            stringBuffer.append(this.D1);
            stringBuffer.append(" host : null referer : ");
            stringBuffer.append(this.E1);
            stringBuffer.append(" ip size : ");
            stringBuffer.append(0);
            stringBuffer.append(" isColdSnsData : ");
            stringBuffer.append(this.I1);
            stringBuffer.append(" signalQuality : ");
            stringBuffer.append(this.J1);
            stringBuffer.append(" snsScene : ");
            stringBuffer.append(this.K1);
            stringBuffer.append(" snsId : ");
            stringBuffer.append(this.H1);
        } else {
            stringBuffer.append(" field_mediaId : ");
            stringBuffer.append(this.field_mediaId);
        }
        stringBuffer.append(" fileid : ");
        stringBuffer.append(this.field_fileId);
        stringBuffer.append(" fileaeskey: ");
        stringBuffer.append(this.field_aesKey);
        stringBuffer.append(" field_preloadRatio:");
        stringBuffer.append(this.field_preloadRatio);
        stringBuffer.append(" newmd5: ");
        stringBuffer.append(this.L1);
        stringBuffer.append(" snsCipherKey: ");
        stringBuffer.append(this.P1);
        stringBuffer.append(" snsMediaId: ");
        stringBuffer.append(this.S1);
        stringBuffer.append(" concurrentCount: ");
        stringBuffer.append(this.Z);
        stringBuffer.append("}");
        return stringBuffer.toString();
    }
}

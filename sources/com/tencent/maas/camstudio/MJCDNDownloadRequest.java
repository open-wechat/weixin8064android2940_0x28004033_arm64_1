package com.tencent.maas.camstudio;

/* loaded from: classes6.dex */
public class MJCDNDownloadRequest {

    /* renamed from: a, reason: collision with root package name */
    public final String f29377a;

    /* renamed from: b, reason: collision with root package name */
    public final n f29378b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29379c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29380d;

    public MJCDNDownloadRequest(String str, int i16, String str2, String str3) {
        n nVar;
        this.f29377a = str;
        n[] nVarArrValues = n.values();
        int length = nVarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                nVar = n.AIGC;
                break;
            }
            nVar = nVarArrValues[i17];
            nVar.getClass();
            if (i16 == 0) {
                break;
            } else {
                i17++;
            }
        }
        this.f29378b = nVar;
        this.f29379c = str2;
        this.f29380d = str3;
    }

    public String toString() {
        return "MJCDNUploadRequest{taskKey='" + this.f29377a + "', cdnScene=" + this.f29378b + ", resultFilePath='" + this.f29380d + "'}";
    }
}

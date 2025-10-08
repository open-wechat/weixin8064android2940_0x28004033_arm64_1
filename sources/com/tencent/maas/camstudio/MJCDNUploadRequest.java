package com.tencent.maas.camstudio;

/* loaded from: classes6.dex */
public class MJCDNUploadRequest {

    /* renamed from: a, reason: collision with root package name */
    public final String f29381a;

    /* renamed from: b, reason: collision with root package name */
    public final n f29382b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29383c;

    public MJCDNUploadRequest(String str, int i16, String str2) {
        n nVar;
        this.f29381a = str;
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
        this.f29382b = nVar;
        this.f29383c = str2;
    }

    public String toString() {
        return "MJCDNUploadRequest{taskKey='" + this.f29381a + "', cdnScene=" + this.f29382b + ", filePath='" + this.f29383c + "'}";
    }
}

package com.tencent.maas.camstudio;

/* loaded from: classes6.dex */
public class MJAIGCServiceMediaFile {

    /* renamed from: a, reason: collision with root package name */
    public final g f29360a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29361b;

    public MJAIGCServiceMediaFile(g gVar, String str) {
        this.f29360a = gVar;
        this.f29361b = str;
    }

    public String getMediaFileURL() {
        return this.f29361b;
    }

    public int getMediaTypeValue() {
        return this.f29360a.f29450d;
    }

    public String toString() {
        return "MJAIGCServiceMediaFile{mediaType=" + this.f29360a + ", mediaFileURL='" + this.f29361b + "'}";
    }

    public MJAIGCServiceMediaFile(int i16, String str) {
        g gVar;
        g[] gVarArrValues = g.values();
        int length = gVarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 < length) {
                gVar = gVarArrValues[i17];
                if (gVar.f29450d == i16) {
                    break;
                } else {
                    i17++;
                }
            } else {
                gVar = g.nMJAIMediaTypeInvalid;
                break;
            }
        }
        this.f29360a = gVar;
        this.f29361b = str;
    }
}

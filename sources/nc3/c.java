package nc3;

/* loaded from: classes8.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f309911a;

    /* renamed from: b, reason: collision with root package name */
    public final int f309912b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f309913c;

    public c(int i16) {
        this.f309911a = "";
        this.f309913c = false;
        this.f309912b = i16;
        this.f309913c = false;
    }

    public String toString() {
        return "NewTipsPath{dynamicPath='" + this.f309911a + "', path=" + this.f309912b + ", isDynamicPtch=" + this.f309913c + '}';
    }

    public c(String str) {
        this.f309911a = "";
        this.f309913c = false;
        this.f309911a = str;
        this.f309913c = true;
    }
}

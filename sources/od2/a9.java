package od2;

import wq4.df1;

/* loaded from: classes.dex */
public final class a9 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f317990a;

    /* renamed from: b, reason: collision with root package name */
    public final df1 f317991b;

    /* renamed from: c, reason: collision with root package name */
    public final int f317992c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f317993d;

    public a9(boolean z16, df1 audienceFile, int i16, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 1) != 0 ? false : z16;
        i16 = (i17 & 4) != 0 ? 1 : i16;
        z17 = (i17 & 8) != 0 ? true : z17;
        kotlin.jvm.internal.o.g(audienceFile, "audienceFile");
        this.f317990a = z16;
        this.f317991b = audienceFile;
        this.f317992c = i16;
        this.f317993d = z17;
    }
}

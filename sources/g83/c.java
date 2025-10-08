package g83;

import e83.g;
import f83.e;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c extends w73.b {

    /* renamed from: b, reason: collision with root package name */
    public final g f236764b;

    /* renamed from: c, reason: collision with root package name */
    public final e f236765c;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(boolean z16, g renderInfo, e yuvTextureGroupWrapper, String str, int i16, i iVar) {
        str = (i16 & 8) != 0 ? null : str;
        o.g(renderInfo, "renderInfo");
        o.g(yuvTextureGroupWrapper, "yuvTextureGroupWrapper");
        super(z16, str);
        this.f236764b = renderInfo;
        this.f236765c = yuvTextureGroupWrapper;
    }
}

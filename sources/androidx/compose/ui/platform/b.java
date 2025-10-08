package androidx.compose.ui.platform;

import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;

/* loaded from: classes12.dex */
public abstract class b implements g {

    /* renamed from: a, reason: collision with root package name */
    public String f6194a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f6195b = new int[2];

    public final int[] c(int i16, int i17) {
        if (i16 < 0 || i17 < 0 || i16 == i17) {
            return null;
        }
        int[] iArr = this.f6195b;
        iArr[0] = i16;
        iArr[1] = i17;
        return iArr;
    }

    public final String d() {
        String str = this.f6194a;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.o.o(MimeTypes.BASE_TYPE_TEXT);
        throw null;
    }
}

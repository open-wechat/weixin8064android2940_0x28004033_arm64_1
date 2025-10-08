package qx;

import com.tencent.mm.storage.d3;
import wk5.i0;

/* loaded from: classes8.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f340791a = new f();

    public final int a(String str, String str2, boolean z16) {
        return (str == null || str2 == null) ? z16 ? 10 : 9 : (i0.w(str, "gh_", false) || i0.w(str2, "gh_", false)) ? z16 ? 14 : 4 : (d3.g4(str) || d3.g4(str2)) ? z16 ? 16 : 15 : (d3.E4(str) || d3.E4(str2)) ? z16 ? 13 : 12 : z16 ? 10 : 9;
    }
}

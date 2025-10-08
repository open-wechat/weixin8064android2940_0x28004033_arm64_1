package xu1;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    public final String a() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(lq.s.f299225a.c() + "/temp/");
        sb6.append("capture_emoji/");
        String string = sb6.toString();
        w6.v(string);
        return string;
    }

    public final String b() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(a());
        sb6.append("temp_thumb");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        return sb6.toString();
    }

    public final String c() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(a());
        sb6.append("video_");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        return sb6.toString();
    }
}

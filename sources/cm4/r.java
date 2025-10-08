package cm4;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;

/* loaded from: classes6.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f25335d;

    public r(String str) {
        this.f25335d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        HashSet hashSet = new HashSet();
        String str = this.f25335d;
        if (!x8.K0(str)) {
            hashSet.add(str);
        }
        if (!x8.K0(b.c())) {
            hashSet.add(b.c());
        }
        com.tencent.mm.plugin.wepkg.version.f.b(hashSet, 0, -1, false);
    }
}

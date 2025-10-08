package u33;

import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import com.tencent.mm.plugin.magicbrush.pkg.MagicPkgCheckerListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MagicPkgCheckerListener f369560d;

    public b(MagicPkgCheckerListener magicPkgCheckerListener) {
        this.f369560d = magicPkgCheckerListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        Set set = MagicPkgCheckerListener.f139368e;
        this.f369560d.getClass();
        HashSet hashSet = new HashSet();
        List<WxaMagicPkgInfo> listI = j.f().i();
        if (listI != null && !listI.isEmpty()) {
            for (WxaMagicPkgInfo wxaMagicPkgInfo : listI) {
                if (j.f().c(wxaMagicPkgInfo.f139145d)) {
                    j.f().d(wxaMagicPkgInfo.f139145d, "", true, null);
                }
                hashSet.add(wxaMagicPkgInfo.f139145d);
            }
        }
        Iterator it = ((CopyOnWriteArraySet) MagicPkgCheckerListener.f139368e).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!hashSet.contains(str) && j.f().c(str)) {
                j.f().d(str, "", true, null);
            }
        }
    }
}

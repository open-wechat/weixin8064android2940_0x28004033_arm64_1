package da1;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionModuleInfo;
import java.util.Comparator;

/* loaded from: classes8.dex */
public final class g0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int length;
        int length2;
        if (obj2 instanceof WxaAttributes$WxaVersionModuleInfo) {
            length = ((WxaAttributes$WxaVersionModuleInfo) obj2).f73043d.length();
        } else {
            if (!(obj2 instanceof ModulePkgInfo)) {
                throw new IllegalStateException("Only WxaAttributes.WxaVersionModuleInfo or ModulePkgInfo supported here.".toString());
            }
            length = ((ModulePkgInfo) obj2).name.length();
        }
        Integer numValueOf = Integer.valueOf(length);
        if (obj instanceof WxaAttributes$WxaVersionModuleInfo) {
            length2 = ((WxaAttributes$WxaVersionModuleInfo) obj).f73043d.length();
        } else {
            if (!(obj instanceof ModulePkgInfo)) {
                throw new IllegalStateException("Only WxaAttributes.WxaVersionModuleInfo or ModulePkgInfo supported here.".toString());
            }
            length2 = ((ModulePkgInfo) obj).name.length();
        }
        return rh5.a.b(numValueOf, Integer.valueOf(length2));
    }
}

package ho;

import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class i extends h {

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f263483f;

    public i(int i16) {
        super(i16);
        this.f263483f = new HashMap();
        f fVar = new f(1, "MPConfig", new String[]{"reportOnLeaveDomains", "domain"}, true, false);
        if (1 == this.f263479a) {
            ((ArrayList) this.f263481c).add(fVar);
        }
        f fVar2 = new f(1, "MPConfig", new String[]{"FullScreenMpLinkPrefixList", "MpLinkPrefix"}, true, true);
        if (1 == this.f263479a) {
            ((ArrayList) this.f263481c).add(fVar2);
        }
    }
}

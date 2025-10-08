package td1;

import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopView;
import di5.l;
import java.util.List;

/* loaded from: classes9.dex */
public class r implements l {

    /* renamed from: d */
    public final /* synthetic */ AppBrandDesktopView f363670d;

    public r(AppBrandDesktopView appBrandDesktopView) {
        this.f363670d = appBrandDesktopView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f363670d.post(new q(this, (List) obj));
        return oh5.f0.f319900a;
    }
}

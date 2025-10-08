package we2;

import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.Map;

/* loaded from: classes2.dex */
public final class v0 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ FinderVideoLayout f391438a;

    public v0(FinderVideoLayout finderVideoLayout) {
        this.f391438a = finderVideoLayout;
    }

    @Override // tq1.a
    public final Map b(String str) {
        FinderVideoLayout finderVideoLayout = this.f391438a;
        return ph5.b1.d(new oh5.l("click_playpercent", Integer.valueOf(finderVideoLayout != null ? finderVideoLayout.getPlayPercent() : 0)));
    }
}

package h32;

import com.tencent.mm.sdk.platformtools.m2;
import g32.k3;

/* loaded from: classes2.dex */
public final class z implements k3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f258842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f258843e;

    public z(b0 b0Var, a0 a0Var) {
        this.f258842d = b0Var;
        this.f258843e = a0Var;
    }

    @Override // g32.k3
    public void a(com.tencent.mm.plugin.finder.feed.model.e info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f258842d.f258702n = info.f101929g > 0;
        this.f258842d.f258704p = info.f101929g == 1;
        boolean z16 = info.f101932j;
        boolean z17 = info.f101931i;
        m2.j("Finder.FinderLbsFeedFetcher", "[getStream] tabType=" + this.f258842d.f258698g + " isGetHistory=" + this.f258842d.f258702n + " isShowHistoryTip=" + this.f258842d.f258704p + " ret_flag=" + info.f101929g + " pullType=" + i16 + " isNeedClear=" + z17 + " isFetchHistoryNow=" + info.f101932j + " size=" + info.f101927e.size() + " errorType=" + info.f101923a + " errorCode=" + info.f101924b, null);
        b0 b0Var = this.f258842d;
        boolean z18 = info.f101931i;
        int size = info.f101927e.size();
        int i17 = info.f101929g;
        b0Var.getClass();
        if (z18 && size <= 0 && i17 == 0) {
            m2.e("Finder.FinderLbsFeedFetcher", "isNeedClear && incrementSize <= 0 && retFlag == 0", null);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        } else if (!z18 && size > 0 && i16 != 2) {
            m2.e("Finder.FinderLbsFeedFetcher", "!isNeedClear && incrementSize > 0 pullType=" + i16, null);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (info.f101923a == 0 && info.f101924b == 0 && this.f258842d.f258702n && z16) {
            b0 b0Var2 = this.f258842d;
            b0Var2.f258703o = true;
            b0Var2.f258700i.f258830a = 3;
            b0.l0(b0Var2, this.f258843e, true, i16, info.f101928f, z17, b0Var2.f258704p, null, 64, null);
            m2.j("Finder.FinderLbsFeedFetcher", "get history to fill... tabType=" + this.f258842d.f258698g + " pullType=" + i16 + " isHistoryFirstPage=" + this.f258842d.f258703o, null);
            this.f258842d.f258703o = false;
            return;
        }
        if (info.f101923a == 0 && info.f101924b == 0) {
            ql3.f.INSTANCE.idkeyStat(1279L, 1L, 1L, false);
            if (info.f101927e.isEmpty() && !this.f258842d.f258702n) {
                info.f101930h = 1;
                b0 b0Var3 = this.f258842d;
                String str3 = "[finderstream]tabType=" + this.f258842d.f258698g + " server error[list=0:ret_flag=0]";
                b0Var3.getClass();
                m2.e("Finder.FinderLbsFeedFetcher", str3, null);
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            } else if (!info.f101927e.isEmpty()) {
                info.f101930h = 1;
            } else {
                info.f101930h = 1;
            }
            m2.j("Finder.FinderLbsFeedFetcher", "tabType=" + this.f258842d.f258698g + " this time get finderstream return list=" + info.f101927e.size() + " continue_flag=" + info.f101930h + " pullType=" + i16, null);
        } else {
            ql3.f.INSTANCE.idkeyStat(1279L, 2L, 1L, false);
            info.f101930h = 1;
        }
        this.f258843e.a(info, i16);
    }
}

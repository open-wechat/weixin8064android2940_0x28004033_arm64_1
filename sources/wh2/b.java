package wh2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.coremedia.TimeUtil;
import d05.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import qp4.m1;
import wq4.br2;
import wq4.dr2;

/* loaded from: classes9.dex */
public final class b extends o0 {

    /* renamed from: e */
    public final ConcurrentHashMap f392071e = new ConcurrentHashMap();

    /* renamed from: f */
    public final int f392072f;

    /* renamed from: g */
    public final HashMap f392073g;

    /* renamed from: h */
    public long f392074h;

    /* renamed from: i */
    public final HashMap f392075i;

    /* renamed from: m */
    public final ConcurrentHashMap f392076m;

    public b() {
        int iIntValue = ((Number) a20.f118939a.u0().p()).intValue();
        this.f392072f = iIntValue;
        this.f392073g = new HashMap();
        this.f392074h = iIntValue;
        this.f392075i = new HashMap();
        this.f392076m = new ConcurrentHashMap();
    }

    public final a A3(String themeId, String themeTag) {
        o.g(themeId, "themeId");
        o.g(themeTag, "themeTag");
        String str = themeId + '_' + themeTag;
        ConcurrentHashMap concurrentHashMap = this.f392071e;
        if (concurrentHashMap.get(str) == null) {
            concurrentHashMap.put(str, new a(themeId, themeTag));
        }
        Object obj = concurrentHashMap.get(str);
        o.d(obj);
        return (a) obj;
    }

    public final long B3(String themeId) {
        o.g(themeId, "themeId");
        long j16 = (((br2) this.f392075i.get(themeId)) != null ? r5.f395873f : 0) * 1000;
        if (j16 == 0) {
            j16 = this.f392072f;
        }
        if (j16 < 10000) {
            return 10000L;
        }
        return j16;
    }

    public final boolean C3(String themeId, String themeTag) {
        o.g(themeId, "themeId");
        o.g(themeTag, "themeTag");
        return System.currentTimeMillis() - A3(themeId, themeTag).f392069g > B3(themeId);
    }

    public final void D3(String themeId, String themeTag, int i16, int i17, ArrayList lastDataList, g gVar, dr2 dr2Var) {
        o.g(themeId, "themeId");
        o.g(themeTag, "themeTag");
        o.g(lastDataList, "lastDataList");
        a aVarA3 = A3(themeId, themeTag);
        aVarA3.f392067e = i16;
        aVarA3.f392068f = i17;
        aVarA3.f392065c = lastDataList;
        List list = aVarA3.f392066d;
        o.g(list, "<set-?>");
        aVarA3.f392066d = list;
        aVarA3.f392069g = System.currentTimeMillis();
        aVarA3.f392070h = dr2Var;
        m2.j("LiveThemePreloadCacheVM", "[store] themeId=" + themeId + " themeTag=" + themeTag + " lastExitPosition=" + i16 + " lastExitFromTopPx=" + i17 + " current=" + m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, aVarA3.f392069g / 1000), null);
    }

    public final void E3(long j16) {
        m2.j("LiveThemePreloadCacheVM", "storePrefetchInterval: globalPrefetchIntervalMap=" + j16, null);
        this.f392074h = j16;
    }
}

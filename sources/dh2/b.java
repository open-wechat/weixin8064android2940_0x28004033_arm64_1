package dh2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.coremedia.TimeUtil;
import d05.o0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import qp4.m1;
import wq4.ac2;

/* loaded from: classes9.dex */
public final class b extends o0 {

    /* renamed from: e */
    public final ConcurrentHashMap f211493e = new ConcurrentHashMap();

    /* renamed from: f */
    public final ConcurrentHashMap f211494f = new ConcurrentHashMap();

    /* renamed from: g */
    public int f211495g = ((Number) a20.f118939a.u0().p()).intValue();

    public final a A3(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('_');
        sb6.append(i17);
        String string = sb6.toString();
        ConcurrentHashMap concurrentHashMap = this.f211493e;
        if (concurrentHashMap.get(string) == null) {
            concurrentHashMap.put(string, new a(i16, i17));
        }
        Object obj = concurrentHashMap.get(string);
        o.d(obj);
        return (a) obj;
    }

    public final void B3(int i16, int i17, int i18, int i19, int i26, ArrayList lastDataList, g gVar, ac2 ac2Var) {
        o.g(lastDataList, "lastDataList");
        this.f211495g = ((Number) a20.f118939a.u0().p()).intValue();
        this.f211494f.put(Integer.valueOf(i16), Integer.valueOf(i18));
        a aVarA3 = A3(i16, i17);
        aVarA3.f211489c = i19;
        aVarA3.f211490d = i26;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(lastDataList);
        aVarA3.f211487a = arrayList;
        List list = aVarA3.f211488b;
        o.g(list, "<set-?>");
        aVarA3.f211488b = list;
        aVarA3.f211491e = System.currentTimeMillis();
        aVarA3.f211492f = ac2Var;
        m2.j("LiveThemePreloadCacheVM", "[store] tabId=" + i16 + " lastExitPosition=" + i19 + " lastExitFromTopPx=" + i26 + " subTabId=" + i17 + " subTabIndex=" + i18 + " current=" + m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, aVarA3.f211491e / 1000), null);
    }
}

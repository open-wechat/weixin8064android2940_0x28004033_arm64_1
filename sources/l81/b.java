package l81;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f296567d;

    /* renamed from: e */
    public final /* synthetic */ e f296568e;

    public b(String str, e eVar) {
        this.f296567d = str;
        this.f296568e = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = f.f296576b;
        String str = this.f296567d;
        if (!((HashMap) map).containsKey(str)) {
            ((HashMap) map).put(str, new ArrayList());
        }
        ((List) ((HashMap) map).get(str)).add(this.f296568e);
    }
}

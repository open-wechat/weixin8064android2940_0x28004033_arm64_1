package l81;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes6.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f296573d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f296574e;

    public d(String str, String str2) {
        this.f296573d = str;
        this.f296574e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f296573d;
        String str2 = this.f296574e;
        m2.j("MicroMsg.AppBrandLiveFileLoadHelper", "doCallback url:%s, localPath:%s", str, str2);
        HashMap map = (HashMap) f.f296576b;
        List list = (List) map.get(str);
        if (list == null || list.size() == 0) {
            m2.j("MicroMsg.AppBrandLiveFileLoadHelper", "doCallback callbacks nil", null);
            return;
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            ((e) list.get(i16)).a(str2);
        }
        map.remove(str);
    }
}

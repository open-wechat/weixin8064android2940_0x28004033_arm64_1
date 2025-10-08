package s1;

import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class t implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f351414a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f351415b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.a f351416c;

    public t(u uVar, String str, di5.a aVar) {
        this.f351414a = uVar;
        this.f351415b = str;
        this.f351416c = aVar;
    }

    public void a() {
        u uVar = this.f351414a;
        Map map = uVar.f351419c;
        String str = this.f351415b;
        List list = (List) map.remove(str);
        if (list != null) {
            list.remove(this.f351416c);
        }
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        uVar.f351419c.put(str, list);
    }
}

package ah3;

import com.tencent.mm.plugin.qqmail.stub.ReadMailProxy;
import java.util.Map;
import ug3.j;

/* loaded from: classes6.dex */
public class b extends j {

    /* renamed from: a */
    public final /* synthetic */ ReadMailProxy f3550a;

    public b(ReadMailProxy readMailProxy) {
        this.f3550a = readMailProxy;
    }

    @Override // ug3.j
    public void a() {
        this.f3550a.CLIENT_CALL("onComplete", new Object[0]);
    }

    @Override // ug3.j
    public void b(int i16, String str) {
        this.f3550a.CLIENT_CALL("onError", Integer.valueOf(i16), str);
    }

    @Override // ug3.j
    public boolean c() {
        return ((Boolean) this.f3550a.CLIENT_CALL("onReady", new Object[0])).booleanValue();
    }

    @Override // ug3.j
    public void d(String str, Map map) {
        this.f3550a.CLIENT_CALL("onSuccess", str, map);
    }
}

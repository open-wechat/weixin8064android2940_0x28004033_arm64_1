package ah3;

import com.tencent.mm.plugin.qqmail.stub.ReadMailProxy;
import java.util.Map;
import ug3.j;

/* loaded from: classes6.dex */
public class c extends j {

    /* renamed from: a */
    public final /* synthetic */ ReadMailProxy f3551a;

    public c(ReadMailProxy readMailProxy) {
        this.f3551a = readMailProxy;
    }

    @Override // ug3.j
    public void a() {
        this.f3551a.CLIENT_CALL("onComplete", new Object[0]);
    }

    @Override // ug3.j
    public void b(int i16, String str) {
        this.f3551a.CLIENT_CALL("onError", Integer.valueOf(i16), str);
    }

    @Override // ug3.j
    public boolean c() {
        return ((Boolean) this.f3551a.CLIENT_CALL("onReady", new Object[0])).booleanValue();
    }

    @Override // ug3.j
    public void d(String str, Map map) {
        this.f3551a.CLIENT_CALL("onSuccess", str, map);
    }
}

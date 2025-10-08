package bu2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public class j0 extends bv4.w implements cu2.f {

    /* renamed from: d, reason: collision with root package name */
    public String f18058d;

    /* renamed from: e, reason: collision with root package name */
    public xu4.a0 f18059e;

    /* renamed from: f, reason: collision with root package name */
    public String f18060f;

    /* renamed from: g, reason: collision with root package name */
    public hu2.f f18061g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f18062h = false;

    public hu2.f aa() {
        j1.b().c();
        if (this.f18061g == null) {
            this.f18061g = new hu2.f(da());
        }
        return this.f18061g;
    }

    public xu4.a0 da() {
        if (!this.f18062h) {
            synchronized (this) {
                if (!this.f18062h) {
                    this.f18060f = j1.u().h() + "GameChatRoom.db";
                    xu4.a0 a0Var = new xu4.a0();
                    this.f18059e = a0Var;
                    String str = this.f18060f;
                    HashMap map = new HashMap();
                    map.put(-1129824805, new e0(this));
                    map.put(-1899647075, new f0(this));
                    if (a0Var.x(str, map, true, true)) {
                        this.f18062h = true;
                    } else {
                        m2.j("GameChatRoom.PluginGameChatRoom", "GameChatRoom db init failed", null);
                    }
                }
            }
        }
        return this.f18059e;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        m2.j("GameChatRoom.PluginGameChatRoom", "onAccountRelease", null);
        xu4.a0 a0Var = this.f18059e;
        if (a0Var != null) {
            a0Var.o();
            this.f18059e = null;
        }
        this.f18061g = null;
    }
}

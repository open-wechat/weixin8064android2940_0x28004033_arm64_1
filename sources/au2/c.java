package au2;

import com.tencent.mm.sdk.platformtools.m2;
import i40.f0;
import java.util.HashMap;
import vt2.h1;
import vv2.t3;

/* loaded from: classes9.dex */
public class c implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9290a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t3 f9291b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f9292c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f9293d;

    public c(f fVar, String str, t3 t3Var, h1 h1Var) {
        this.f9293d = fVar;
        this.f9290a = str;
        this.f9291b = t3Var;
        this.f9292c = h1Var;
    }

    @Override // i40.f0
    public void fail() {
        m2.e("MicroMsg.CgiGetLaunchGameInfo", "openLiteApp fail " + this.f9290a, null);
        HashMap map = new HashMap();
        map.put("error", "openLiteApp fail");
        this.f9292c.a(map);
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.CgiGetLaunchGameInfo", "openLiteApp success " + this.f9290a, null);
        this.f9293d.a(3, this.f9291b, this.f9292c);
    }
}

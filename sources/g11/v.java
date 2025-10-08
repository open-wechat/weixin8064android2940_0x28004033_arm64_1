package g11;

import com.tencent.mm.plugin.appbrand.fc;
import com.tencent.mm.plugin.appbrand.jsapi.se;

/* loaded from: classes8.dex */
public class v implements fc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f235086a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f235087b;

    public v(r rVar, String str, String str2) {
        this.f235086a = str;
        this.f235087b = str2;
    }

    @Override // com.tencent.mm.plugin.appbrand.fc
    public void a(com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, oh5.l lVar, String str) {
        if (c0Var == null) {
            return;
        }
        se.a(c0Var, this.f235086a, this.f235087b, 0, 0);
    }
}

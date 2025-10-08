package g11;

import com.tencent.mm.plugin.appbrand.fc;
import com.tencent.mm.plugin.appbrand.jsapi.se;

/* loaded from: classes8.dex */
public class t implements fc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f235081a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f235082b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f235083c;

    public t(r rVar, String str, String str2, int i16) {
        this.f235081a = str;
        this.f235082b = str2;
        this.f235083c = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.fc
    public void a(com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, oh5.l lVar, String str) {
        if (c0Var == null) {
            return;
        }
        se.a(c0Var, this.f235081a, this.f235082b, this.f235083c, 0);
    }
}

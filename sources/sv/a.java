package sv;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f359257d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.mm.biz.b f359258e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xj.j f359259f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f359260g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f359261h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z16, com.tencent.wechat.mm.biz.b bVar, xj.j jVar, h hVar, Context context) {
        super(0);
        this.f359257d = z16;
        this.f359258e = bVar;
        this.f359259f = jVar;
        this.f359260g = hVar;
        this.f359261h = context;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        xj.j jVar = this.f359259f;
        com.tencent.wechat.mm.biz.b bVar = this.f359258e;
        boolean z16 = this.f359257d;
        if (z16) {
            this.f359260g.ga(this.f359261h, bVar, jVar);
        } else {
            StringBuilder sb6 = new StringBuilder("fetchAcctMessagesAsync failed, ret=");
            sb6.append(z16);
            sb6.append(" resp.biz=");
            String str = bVar.f203049e;
            if (str == null) {
                str = "null";
            }
            sb6.append(str);
            m2.e("MicroMsg.BizPublishApiFeatureService", sb6.toString(), null);
            jVar.a(false, "cgi error", null);
        }
        return f0.f319900a;
    }
}

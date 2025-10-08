package kk2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes3.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f290873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f290874e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f290875f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f290876g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f290877h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f290878i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, di5.l lVar, String str, String str2, String str3, boolean z16) {
        super(0);
        this.f290873d = xVar;
        this.f290874e = lVar;
        this.f290875f = str;
        this.f290876g = str2;
        this.f290877h = str3;
        this.f290878i = z16;
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = this.f290873d;
        xVar.da();
        String strFa = xVar.fa();
        di5.l lVar = this.f290874e;
        if (strFa == null) {
            lVar.invoke(yb5.h.f433686i);
        } else {
            int andIncrement = x.f290880s.getAndIncrement();
            xVar.f290890o.put(andIncrement, lVar);
            StringBuilder sb6 = new StringBuilder("start prepare resource ");
            String str = this.f290875f;
            sb6.append(str);
            sb6.append(" with url: ");
            String str2 = this.f290876g;
            sb6.append(str2);
            sb6.append(", md5: ");
            String str3 = this.f290877h;
            sb6.append(str3);
            sb6.append(", callbackId: ");
            sb6.append(andIncrement);
            m2.j("MagicRewardFeatureService", sb6.toString(), null);
            String string = new JSONObject(c1.j(new oh5.l("resourceName", str), new oh5.l("url", str2), new oh5.l("md5", str3), new oh5.l("force", Boolean.valueOf(this.f290878i)), new oh5.l("callbackId", Integer.valueOf(andIncrement)))).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            xVar.aa("OnPrepareResource", string);
        }
        return f0.f319900a;
    }
}

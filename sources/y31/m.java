package y31;

import com.tencent.mm.plugin.appbrand.page.p5;
import java.util.List;
import lb1.j2;
import lb1.l2;

/* loaded from: classes8.dex */
public final class m implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ j0 f428998a;

    /* renamed from: b */
    public final /* synthetic */ p5 f428999b;

    /* renamed from: c */
    public final /* synthetic */ String f429000c;

    /* renamed from: d */
    public final /* synthetic */ boolean f429001d;

    public m(j0 j0Var, p5 p5Var, String str, boolean z16) {
        this.f428998a = j0Var;
        this.f428999b = p5Var;
        this.f429000c = str;
        this.f429001d = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        List list = (List) obj;
        String apiName = this.f429000c;
        kotlin.jvm.internal.o.f(apiName, "$apiName");
        l2 l2Var = l2.f297218a;
        p5 p5Var = this.f428999b;
        String appId = p5Var.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        j2 j2VarA = l2Var.a(appId);
        this.f428998a.getClass();
        e65.b bVarC = e65.u.c();
        if (j2VarA != null) {
            j2VarA.f297171c++;
        }
        String appId2 = p5Var.getAppId();
        kotlin.jvm.internal.o.f(appId2, "getAppId(...)");
        new lb1.m(appId2, apiName, this.f429001d).a(new j(bVarC, list));
        return null;
    }
}

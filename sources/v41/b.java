package v41;

import java.util.LinkedList;
import wq4.cf;
import wq4.df;

/* loaded from: classes2.dex */
public final class b extends com.tencent.mm.ipcinvoker.wx_extension.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f378218d;

    /* renamed from: e, reason: collision with root package name */
    public final String f378219e;

    /* renamed from: f, reason: collision with root package name */
    public final int f378220f;

    public b(String appId, LinkedList groupOpenIdList) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(groupOpenIdList, "groupOpenIdList");
        cf cfVar = new cf();
        cfVar.f396352d = appId;
        cfVar.f396353e = groupOpenIdList;
        super(cfVar, new df());
        this.f378218d = "CgiGetWxaUserName";
        this.f378219e = "/cgi-bin/mmbiz-bin/wxaapp_batchgetwxausername";
        this.f378220f = 24847;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public int a() {
        return this.f378220f;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String b() {
        return this.f378218d;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String c() {
        return this.f378219e;
    }
}

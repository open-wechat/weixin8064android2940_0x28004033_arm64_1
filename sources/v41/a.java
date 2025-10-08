package v41;

import java.util.LinkedList;
import wq4.af;
import wq4.bf;

/* loaded from: classes4.dex */
public final class a extends com.tencent.mm.ipcinvoker.wx_extension.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f378215d;

    /* renamed from: e, reason: collision with root package name */
    public final String f378216e;

    /* renamed from: f, reason: collision with root package name */
    public final int f378217f;

    public a(String appId, String chatroomName, LinkedList userNameList, String toUserName) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(chatroomName, "chatroomName");
        kotlin.jvm.internal.o.g(userNameList, "userNameList");
        kotlin.jvm.internal.o.g(toUserName, "toUserName");
        af afVar = new af();
        afVar.f394709d = appId;
        afVar.f394710e = chatroomName;
        afVar.f394711f = userNameList;
        afVar.f394712g = toUserName;
        super(afVar, new bf());
        this.f378215d = "CgiGetWxaGroupId";
        this.f378216e = "/cgi-bin/mmbiz-bin/wxaapp_batchgetwxagroupopenid";
        this.f378217f = 13534;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public int a() {
        return this.f378217f;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String b() {
        return this.f378215d;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String c() {
        return this.f378216e;
    }
}

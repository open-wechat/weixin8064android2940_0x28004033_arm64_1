package c20;

import bv4.w;
import hu2.j;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.n;

@cv4.b
/* loaded from: classes9.dex */
public final class f extends w implements hu2.h {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f19089d = oh5.h.a(e.f19088d);

    @Override // hu2.h
    public List D1(List userNameList, String chatroomName) {
        o.g(userNameList, "userNameList");
        o.g(chatroomName, "chatroomName");
        return aa().D1(userNameList, chatroomName);
    }

    @Override // hu2.h
    public long I2(String chatroomName) {
        o.g(chatroomName, "chatroomName");
        return aa().I2(chatroomName);
    }

    @Override // hu2.h
    public List Sb(String chatroomName, int i16) {
        o.g(chatroomName, "chatroomName");
        return aa().Sb(chatroomName, i16);
    }

    @Override // hu2.h
    public void Ya(String chatroomName) {
        o.g(chatroomName, "chatroomName");
        aa().Ya(chatroomName);
    }

    public final j aa() {
        return (j) ((n) this.f19089d).getValue();
    }

    @Override // hu2.h
    public List d(String userName) {
        o.g(userName, "userName");
        return aa().d(userName);
    }

    @Override // hu2.h
    public void j2(List users, String chatroomName) {
        o.g(users, "users");
        o.g(chatroomName, "chatroomName");
        aa().j2(users, chatroomName);
    }

    @Override // hu2.h
    public void t8(String chatroomName, String userName) {
        o.g(chatroomName, "chatroomName");
        o.g(userName, "userName");
        aa().t8(chatroomName, userName);
    }

    @Override // hu2.h
    public List vc(String keyword, String chatroomName) {
        o.g(keyword, "keyword");
        o.g(chatroomName, "chatroomName");
        return aa().vc(keyword, chatroomName);
    }
}

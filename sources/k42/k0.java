package k42;

import b32.s1;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.jy0;
import wq4.ms0;

/* loaded from: classes2.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ms0 f286210d;

    /* renamed from: e */
    public final /* synthetic */ m0 f286211e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(ms0 ms0Var, m0 m0Var) {
        super(0);
        this.f286210d = ms0Var;
        this.f286211e = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        jy0 jy0Var = new jy0();
        com.tencent.mm.protobuf.g byteString = this.f286210d.getByteString(1);
        if (byteString != null) {
            jy0Var.parseFrom(byteString.g());
            this.f286211e.getClass();
            StringBuilder sb6 = new StringBuilder("processGetFollower: follow contact size = ");
            int i16 = 0;
            sb6.append(jy0Var.getList(0).size());
            m2.j("Finder.SyncHandler", sb6.toString(), null);
            LinkedList list = jy0Var.getList(0);
            kotlin.jvm.internal.o.f(list, "getFollowers(...)");
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                FinderContact finderContact = (FinderContact) obj;
                b32.g gVar = b32.h.f11556a;
                s1 s1VarB = gVar.b(finderContact.getUsername());
                m2.j("Finder.SyncHandler", "sync follow contact index=" + i16 + " username=" + finderContact.getUsername() + " nickname=" + finderContact.getNickname() + " followFlag=" + finderContact.getFollowFlag() + " user_flag=" + finderContact.getUser_flag() + " avatarUrl=" + finderContact.getHeadUrl(), null);
                if (s1VarB != null) {
                    s1VarB.field_nickname = finderContact.getNickname();
                    s1VarB.field_user_flag = finderContact.getUser_flag();
                    s1VarB.field_follow_Flag = finderContact.getFollowFlag();
                    s1VarB.field_authInfo = finderContact.getAuthInfo();
                    s1VarB.field_avatarUrl = finderContact.getHeadUrl();
                    gVar.j(s1VarB);
                } else {
                    gVar.k(finderContact);
                }
                i16 = i17;
            }
        }
        return oh5.f0.f319900a;
    }
}

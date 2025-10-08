package cm2;

import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes2.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ fm2.i f25203d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(fm2.i iVar, c1 c1Var) {
        super(1);
        this.f25203d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        FinderContact reply_contact = this.f25203d.f231789d.D0().getReply_contact();
        if (reply_contact != null) {
            b32.d.a(b32.d.h(reply_contact, null, false, 3, null), false);
        }
        return oh5.f0.f319900a;
    }
}

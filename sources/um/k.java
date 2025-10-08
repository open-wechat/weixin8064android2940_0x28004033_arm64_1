package um;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import rg0.j1;
import wq4.f04;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f374193d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar) {
        super(0);
        this.f374193d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        f04 f04Var;
        f2 f2VarA = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a();
        String strQ3 = this.f374193d.Q3();
        boolean z16 = x8.f182599a;
        if (strQ3 == null) {
            strQ3 = "";
        }
        e2 e2VarG0 = f2VarA.G0(strQ3);
        if (e2VarG0 == null || (f04Var = e2VarG0.field_localChatRoomWatchMembers) == null) {
            return null;
        }
        return f04Var.f398686e;
    }
}

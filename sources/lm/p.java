package lm;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.f2;
import nt0.y7;
import rg0.j1;

/* loaded from: classes.dex */
public class p implements y7 {

    /* renamed from: a */
    public final /* synthetic */ String f298727a;

    /* renamed from: b */
    public final /* synthetic */ String f298728b;

    /* renamed from: c */
    public final /* synthetic */ q f298729c;

    public p(q qVar, String str, String str2) {
        this.f298729c = qVar;
        this.f298727a = str;
        this.f298728b = str2;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        Object[] objArr = new Object[2];
        boolean z17 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        objArr[1] = Boolean.valueOf(z16);
        m2.j("MicroMsg.IMUnionRoom2AssociateRoomNewXmlConsumer", "getContactCallBack username:%s succ:%s", objArr);
        if (z16) {
            f2 f2VarA = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a();
            String str2 = this.f298727a;
            this.f298729c.b(f2VarA.G0(str2), str2, this.f298728b);
        }
    }
}

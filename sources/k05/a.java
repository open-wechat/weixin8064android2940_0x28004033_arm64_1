package k05;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.p3;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f285507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f285508e;

    public a(b bVar, long j16) {
        this.f285508e = bVar;
        this.f285507d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object[] objArr = new Object[5];
        b bVar = this.f285508e;
        objArr[0] = Boolean.valueOf(bVar.f285509a != null);
        objArr[1] = Boolean.valueOf(bVar.f285510b);
        objArr[2] = bVar.f285511c;
        objArr[3] = Long.valueOf(bVar.f285512d);
        long j16 = this.f285507d;
        objArr[4] = Long.valueOf(j16);
        m2.j("MicroMsg.ConvBoxConversationService", "refreshConversationTime thread run boxConv:%s isUpdate:%s child_username:%s callTime:%s convTime:%s", objArr);
        p3 p3Var = bVar.f285509a;
        if (p3Var != null) {
            p3Var.u1(j16);
            if (bVar.f285510b) {
                ((u1) ((i3) j1.s(i3.class))).ga().Y(bVar.f285509a, "conversationboxservice");
            } else {
                ((u1) ((i3) j1.s(i3.class))).ga().I(bVar.f285509a);
            }
        }
    }
}

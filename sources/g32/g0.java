package g32;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import dl.ka;
import wq4.gy0;

/* loaded from: classes2.dex */
public final class g0 extends qp2.j {

    /* renamed from: v */
    public static final /* synthetic */ int f235462v = 0;

    /* renamed from: t */
    public final jm2.a0 f235463t;

    /* renamed from: u */
    public final String f235464u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:201:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public g0(jm2.a0 r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 954
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.g0.<init>(jm2.a0, boolean):void");
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        gy0 resp = (gy0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        String str2 = this.f235464u;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
        int i18 = 0;
        jm2.a0 a0Var = this.f235463t;
        if (i16 == 0 && i17 == 0) {
            FinderContact finderContact = (FinderContact) resp.getCustom(1);
            if (finderContact != null) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "newContact.followFlag: " + Integer.valueOf(finderContact.getFollowFlag()), null);
                b32.h.f11556a.i(a0Var.f281042d, finderContact.getFollowFlag());
                return;
            }
            b32.g gVar = b32.h.f11556a;
            String str3 = a0Var.f281042d;
            if (a0Var.f281043e == 1) {
                i18 = b32.s1.G2;
            } else {
                ht4.e0 e0Var = b32.s1.E2;
            }
            gVar.i(str3, i18);
            return;
        }
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        xp2.d.f425846a.h(i16, i17, str);
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        long j16 = a0Var.f281044f;
        ka kaVar = feedUpdateEvent.f51600g;
        kaVar.f213389a = j16;
        kaVar.f213390b = 1;
        feedUpdateEvent.e();
        b32.g gVar2 = b32.h.f11556a;
        if (a0Var.f281043e == 1) {
            ht4.e0 e0Var2 = b32.s1.E2;
        } else {
            i18 = b32.s1.G2;
        }
        gVar2.i(a0Var.f281042d, i18);
    }
}

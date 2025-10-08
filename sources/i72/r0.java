package i72;

import android.util.Log;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import md2.j4;
import wq4.fd1;
import wq4.th1;
import wq4.v61;
import zd2.d4;

/* loaded from: classes3.dex */
public final class r0 extends d72.b implements h72.c {

    /* renamed from: m */
    public int f267914m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f267914m = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object O3(i72.r0 r17, long r18, java.lang.String r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.r0.O3(i72.r0, long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void Q3(r0 r0Var, th1 finderLiveContact, fd1 fd1Var, int i16, byte[] bArr, di5.a aVar, int i17, Object obj) {
        fd1 fd1Var2 = (i17 & 2) != 0 ? null : fd1Var;
        int i18 = (i17 & 4) != 0 ? 0 : i16;
        byte[] bArr2 = (i17 & 8) != 0 ? null : bArr;
        di5.a aVar2 = (i17 & 16) != 0 ? null : aVar;
        r0Var.getClass();
        kotlin.jvm.internal.o.g(finderLiveContact, "finderLiveContact");
        ld2.u.d(r0Var, null, null, new v(r0Var, finderLiveContact, fd1Var2, i18, bArr2, aVar2, null), 3, null);
    }

    public static /* synthetic */ void S3(r0 r0Var, String str, boolean z16, boolean z17, di5.l lVar, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        if ((i16 & 8) != 0) {
            lVar = null;
        }
        r0Var.R3(str, z16, z17, lVar);
    }

    public final void N3(xd2.p micUser) {
        kotlin.jvm.internal.o.g(micUser, "micUser");
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "acceptMicReport acceptMicTimeOut: " + micUser.f422718J + " user: " + micUser, null);
        ld2.u.d(this, null, null, new k(this, micUser, null), 3, null);
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) {
        kotlin.jvm.internal.o.g(micInfoData, "micInfoData");
        ld2.u.d(this, null, null, new n0(this, null), 3, null);
    }

    public final void P3(th1 th1Var) {
        Object next;
        FinderContact finderContact;
        List list = ((d4) business(d4.class)).f443698o;
        kotlin.jvm.internal.o.f(list, "<get-linkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (x8.D0(((xd2.p) next).f422721c, (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername())) {
                        break;
                    }
                }
            }
        }
        xd2.p pVar = (xd2.p) next;
        if (pVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "anchorAcceptWithAnchorMicTrtc fail userData = null", null);
        } else {
            ((d4) business(d4.class)).w4(pVar);
            ld2.u.d(this, null, null, new s(pVar, this, null), 3, null);
        }
    }

    public final void R3(String userName, boolean z16, boolean z17, di5.l lVar) {
        kotlin.jvm.internal.o.g(userName, "userName");
        if (j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "close trace: " + Log.getStackTraceString(new Throwable("Pk mic close")), null);
        }
        ld2.u.d(this, null, null, new h0(this, userName, z16, z17, lVar, null), 3, null);
    }

    public final void T3() {
        HashMap map = new HashMap();
        zb2.h hVar = zb2.h.f443354a;
        map.putAll(zb2.h.f443356c);
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "cancelAllAnchorApply task: " + map.size(), null);
        Set<Map.Entry> setEntrySet = map.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            Runnable runnable = (Runnable) entry.getValue();
            if (runnable != null) {
                com.tencent.mm.sdk.platformtools.x3.l(runnable);
            }
            String str = (String) entry.getKey();
            if (str != null) {
                S3(this, str, false, false, null, 14, null);
            }
        }
        zb2.h hVar2 = zb2.h.f443354a;
        zb2.h.f443356c.clear();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        ld2.u.d(this, null, null, new m0(this, null), 3, null);
    }
}

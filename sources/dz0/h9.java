package dz0;

import com.eclipsesource.mmv8.Platform;
import com.tencent.pigeon.mm_foundation.FlutterAccountHost;
import com.tencent.pigeon.mm_foundation.FlutterUserInfo;
import com.tencent.pigeon.mm_foundation.UserInfoResponse;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes12.dex */
public final class h9 implements FlutterAccountHost, FlutterPlugin {

    /* renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.x0 f217207d;

    public h9() {
        kotlinx.coroutines.x0 x0VarB = kotlinx.coroutines.y0.b();
        kotlinx.coroutines.y0.c(x0VarB, null);
        this.f217207d = x0VarB;
        oh5.h.a(a9.f217063d);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02a9  */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(dz0.h9 r27, java.lang.String r28, boolean r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.h9.a(dz0.h9, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterAccountHost
    public void getAvatarInfo(String username, boolean z16, di5.l callback) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlinx.coroutines.l.d(this.f217207d, kotlinx.coroutines.p1.f293216c, null, new b9(this, username, z16, callback, null), 2, null);
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterAccountHost
    public String getDisplayName(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strC = nt0.x1.c(username);
        kotlin.jvm.internal.o.f(strC, "getDisplayName(...)");
        return strC;
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterAccountHost
    public void getRecentForwardUserInfo(long j16, boolean z16, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ArrayList arrayListYa = ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).ya();
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListYa.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            qo4.k2 k2Var = (qo4.k2) it.next();
            if (i16 >= j16) {
                break;
            }
            arrayList.add(new FlutterUserInfo(k2Var.f338532a, k2Var.f338533b));
            i16++;
        }
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(arrayList)));
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterAccountHost
    public String getSelfUsername() {
        String strS = nt0.w1.s();
        return strS == null ? "" : strS;
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterAccountHost
    public String getUin() {
        String strJ = rg0.j1.b().j();
        kotlin.jvm.internal.o.f(strJ, "getUinString(...)");
        return strJ;
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterAccountHost
    public void getUserInfo(String username, boolean z16, di5.l callback) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(username, true);
        com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(username, true);
        try {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.y yVarDa = com.tencent.mm.modelavatar.b1.da();
            String strG = yVarDa.g(username, z16);
            if ((strG.length() == 0) || !com.tencent.mm.vfs.w6.k(strG)) {
                com.tencent.mm.vfs.w6.k(yVarDa.g(username, z16));
            }
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strC = nt0.x1.c(username);
            Integer numValueOf = d3VarN != null ? Integer.valueOf(d3VarN.I) : null;
            String str = (numValueOf != null && numValueOf.intValue() == 1) ? "male" : (numValueOf != null && numValueOf.intValue() == 2) ? "female" : Platform.UNKNOWN;
            String strA = vx0.g.a(d3VarN2);
            if (strA == null) {
                strA = "";
            }
            boolean zD4 = com.tencent.mm.storage.d3.d4(username);
            kotlin.jvm.internal.o.d(strC);
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(new UserInfoResponse(username, null, strC, str, zD4, strA, 2, null))));
        } catch (Exception e16) {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(e16))));
        }
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterAccountHost
    public boolean isLogin() {
        return rg0.j1.a();
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterAccountHost
    public boolean isOverseaUser() {
        return nt0.b2.X();
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterAccountHost
    public boolean isTeenMode() {
        return ((m44.f) ((jp1.q) bv4.n0.c(jp1.q.class))).isTeenMode();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FlutterAccountHost.Companion companion = FlutterAccountHost.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterAccountHost.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        this.f217207d = kotlinx.coroutines.y0.b();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        FlutterAccountHost.Companion companion = FlutterAccountHost.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterAccountHost.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        kotlinx.coroutines.y0.e(this.f217207d, null, 1, null);
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterAccountHost
    public void removeForwardUser(FlutterUserInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).Ma(info.getUserName());
    }
}

package sg1;

import android.content.Context;
import android.os.Looper;
import android.util.Base64;
import bv4.n0;
import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.autogen.events.MigrationBannerEntryEvent;
import com.tencent.mm.plugin.backup.migration.MigrationAccountService$exptListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.f2;
import nt0.vb;
import nt0.wb;
import org.json.JSONException;
import org.json.JSONObject;
import sg1.s1;
import sg1.t;
import sg1.x1;
import tt.v;
import wq4.sa4;

@cv4.b
/* loaded from: classes9.dex */
public final class t extends bv4.w implements tt.u {

    /* renamed from: d, reason: collision with root package name */
    public final MigrationAccountService$exptListener$1 f355944d;

    /* renamed from: e, reason: collision with root package name */
    public b0 f355945e;

    /* renamed from: f, reason: collision with root package name */
    public x1 f355946f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f355947g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f355948h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f355949i;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.backup.migration.MigrationAccountService$exptListener$1] */
    public t() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f355944d = new IListener<ExptChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.backup.migration.MigrationAccountService$exptListener$1
            {
                this.__eventId = -31521245;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExptChangeEvent event = (ExptChangeEvent) iEvent;
                o.g(event, "event");
                boolean zFa = ((s1) ((v) n0.c(v.class))).fa();
                t tVar = this.f87126d;
                if (tVar.f355947g == zFa) {
                    return false;
                }
                m2.j("MM.Mig.MigrationAccountService", "Change isPomEnable from " + tVar.f355947g + " to " + zFa, null);
                tVar.f355947g = zFa;
                x1 x1Var = tVar.f355946f;
                if (x1Var != null) {
                    x1Var.a();
                    return false;
                }
                o.o("accountInfoUpdater");
                throw null;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object aa(sg1.t r22, kotlin.coroutines.Continuation r23) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 523
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg1.t.aa(sg1.t, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public sa4 da(String usernameHash) {
        kotlin.jvm.internal.o.g(usernameHash, "usernameHash");
        byte[] bArrJ = r4.I("migration_account", 1, null).j(ma(usernameHash));
        if (bArrJ == null) {
            return null;
        }
        sa4 sa4Var = new sa4();
        sa4Var.parseFrom(bArrJ);
        return sa4Var;
    }

    public void fa() throws NoSuchAlgorithmException {
        String strK = rg0.j1.b().k();
        m2.j("MM.Mig.MigrationAccountService", "[hideBannerForever] shouldShowBanner=" + this.f355948h + ", hasBannerShown=" + this.f355949i + ", username=" + strK, null);
        if (this.f355948h) {
            this.f355948h = false;
            new MigrationBannerEntryEvent().b(Looper.getMainLooper());
        }
        kotlin.jvm.internal.o.d(strK);
        String strK1 = x8.K1(strK);
        kotlin.jvm.internal.o.f(strK1, "sha256(...)");
        sa4 sa4VarDa = da(strK1);
        if (sa4VarDa == null) {
            m2.e("MM.Mig.MigrationAccountService", "Fail to get accountInfo by username=".concat(strK), null);
            return;
        }
        if (sa4VarDa.f409757f > 0) {
            m2.j("MM.Mig.MigrationAccountService", "Change remainBannerCount from " + sa4VarDa.f409757f + " to 0", null);
            sa4VarDa.f409757f = 0;
            r4 r4VarI = r4.I("migration_account", 1, null);
            String username = sa4VarDa.f409755d;
            kotlin.jvm.internal.o.f(username, "username");
            String strK12 = x8.K1(username);
            kotlin.jvm.internal.o.f(strK12, "sha256(...)");
            r4VarI.D(ma(strK12), sa4VarDa.toByteArray());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ga(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof sg1.r
            if (r0 == 0) goto L13
            r0 = r12
            sg1.r r0 = (sg1.r) r0
            int r1 = r0.f355927f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f355927f = r1
            goto L18
        L13:
            sg1.r r0 = new sg1.r
            r0.<init>(r11, r12)
        L18:
            r7 = r0
            java.lang.Object r12 = r7.f355925d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f355927f
            r10 = 1
            if (r1 == 0) goto L30
            if (r1 != r10) goto L28
            kotlin.ResultKt.throwOnFailure(r12)
            goto L50
        L28:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L30:
            kotlin.ResultKt.throwOnFailure(r12)
            hg1.z r1 = hg1.z.f261454a
            r7.f355927f = r10
            r2 = 850(0x352, float:1.191E-42)
            java.lang.String r3 = "/cgi-bin/micromsg-bin/getsafetyinfo"
            wq4.wd3 r4 = new wq4.wd3
            r4.<init>()
            wq4.xd3 r5 = new wq4.xd3
            r5.<init>()
            r6 = 0
            r8 = 16
            r9 = 0
            java.lang.Object r12 = hg1.z.b(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r12 != r0) goto L50
            return r0
        L50:
            hg1.j r12 = (hg1.j) r12
            com.tencent.mm.protobuf.f r0 = r12.f261369a
            wq4.xd3 r0 = (wq4.xd3) r0
            r1 = 0
            java.lang.String r2 = "MM.Mig.MigrationAccountService"
            int r3 = r12.f261370b
            int r4 = r12.f261371c
            if (r3 != 0) goto Lba
            if (r4 != 0) goto Lba
            if (r0 != 0) goto L64
            goto Lba
        L64:
            java.lang.String r12 = vn.w0.k()
            wq4.th5 r0 = r0.f414224d
            java.util.LinkedList r0 = r0.f410770d
            java.lang.String r3 = "devicelist"
            kotlin.jvm.internal.o.f(r0, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r0 = r0.iterator()
        L7a:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L98
            java.lang.Object r4 = r0.next()
            r5 = r4
            wq4.q24 r5 = (wq4.q24) r5
            vc5.h r6 = vc5.h.f380943a
            java.lang.String r5 = r5.f407961d
            java.lang.String r7 = "MigrationAccountService"
            r8 = 0
            boolean r5 = r6.a(r5, r12, r7, r8)
            if (r5 == 0) goto L7a
            r3.add(r4)
            goto L7a
        L98:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "[isSafeDeviceEmpty] deviceId="
            r0.<init>(r4)
            r0.append(r12)
            java.lang.String r12 = ", historyDeviceCount="
            r0.append(r12)
            int r12 = r3.size()
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r12, r1)
            boolean r10 = r3.isEmpty()
            goto Ldd
        Lba:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "[isSafeDeviceEmpty] errTye="
            r0.<init>(r5)
            r0.append(r3)
            java.lang.String r3 = ", errCode="
            r0.append(r3)
            r0.append(r4)
            java.lang.String r3 = ", errMsg="
            r0.append(r3)
            java.lang.String r12 = r12.f261372d
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r12, r1)
        Ldd:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: sg1.t.ga(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String ma(String str) {
        return "hashUsernamePrefix#" + str;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        i0 i0Var = i0.f355834a;
        String strK = rg0.j1.b().k();
        kotlin.jvm.internal.o.f(strK, "getUserName(...)");
        if (i0Var.g(strK)) {
            m2.j("MM.Mig.MigrationAccountService", "[MigrationService.onAccountInitialized] Nothing to do.", null);
            return;
        }
        this.f355949i = false;
        this.f355948h = false;
        this.f355947g = ((s1) ((tt.v) bv4.n0.c(tt.v.class))).fa();
        alive();
        b0 b0Var = new b0(new f2(((rd5.t0) rd5.t0.f344539d).o("MigrationAccountService")), null, "MM.Mig.MigrationAccountService", 2, null);
        this.f355945e = b0Var;
        x1 x1Var = new x1(b0Var, new s(this, null));
        this.f355946f = x1Var;
        x1Var.a();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) throws IOException {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        i0 i0Var = i0.f355834a;
        String strK = rg0.j1.b().k();
        kotlin.jvm.internal.o.f(strK, "getUserName(...)");
        boolean zG = i0Var.g(strK);
        boolean z16 = this.f355945e != null;
        m2.j("MM.Mig.MigrationAccountService", "[onAccountReleased] isVirtualLogin=" + zG + ", isInitialized=" + z16, null);
        if (z16) {
            b0 b0Var = this.f355945e;
            if (b0Var == null) {
                kotlin.jvm.internal.o.o("accountScope");
                throw null;
            }
            kotlinx.coroutines.y0.c(b0Var, null);
            kotlinx.coroutines.o0 o0Var = b0Var.f355802d;
            if (o0Var instanceof e2) {
                ((e2) o0Var).close();
            }
            dead();
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        if (rg0.j1.a()) {
            m2.j("MM.Mig.MigrationAccountService", "[initIfNecessary] Account has ready, skip init", null);
            return;
        }
        r4 r4VarI = r4.I("migration_account", 1, null);
        if (r4VarI.i("isInitialized", false)) {
            m2.j("MM.Mig.MigrationAccountService", "[initIfNecessary] Current device has already initialized", null);
            return;
        }
        wb wbVar = wb.f314525c;
        HashSet hashSet = (HashSet) wbVar.e();
        ArrayList arrayList = new ArrayList(hashSet.size());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String string = wbVar.f314528b.getString(str, "");
            if (string != null && !string.isEmpty()) {
                try {
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(string, 0)));
                    String strOptString = jSONObject.optString("last_login_uin", "0");
                    String strOptString2 = jSONObject.optString("last_avatar_path", "");
                    int iF1 = (int) x8.F1(strOptString, 0L);
                    if (iF1 != 0) {
                        arrayList.add(new vb(str, iF1, strOptString2));
                    }
                } catch (JSONException unused) {
                    m2.e("MicroMsg.SwitchAccountInfo", "Fail to parse jsonObject from str=%s", string);
                }
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            vb vbVar = (vb) it5.next();
            sa4 sa4Var = new sa4();
            sa4Var.f409755d = vbVar.f314513a;
            int i16 = vbVar.f314514b;
            sa4Var.f409756e = i16;
            sa4Var.f409757f = 0;
            sa4Var.f409758g = false;
            StringBuilder sb6 = new StringBuilder("[initIfNecessary] Save account(");
            String username = vbVar.f314513a;
            sb6.append(username);
            sb6.append(", ");
            sb6.append(i16);
            sb6.append(')');
            m2.j("MM.Mig.MigrationAccountService", sb6.toString(), null);
            kotlin.jvm.internal.o.f(username, "username");
            String strK1 = x8.K1(username);
            kotlin.jvm.internal.o.f(strK1, "sha256(...)");
            r4VarI.D(ma(strK1), sa4Var.toByteArray());
        }
        r4VarI.C("isInitialized", true);
        m2.j("MM.Mig.MigrationAccountService", "[initIfNecessary] init done", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean sa() throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            r12 = this;
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            java.lang.String r0 = "migration_account"
            r1 = 1
            r2 = 0
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.sdk.platformtools.r4.I(r0, r1, r2)
            java.lang.String[] r3 = r0.b()
            java.lang.String r4 = "allKeys(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            int r4 = r3.length
            r5 = 0
            r6 = r5
        L17:
            if (r6 >= r4) goto L9a
            r7 = r3[r6]
            kotlin.jvm.internal.o.d(r7)
            java.lang.String r8 = "hashUsernamePrefix#"
            boolean r8 = wk5.i0.w(r7, r8, r5)
            if (r8 == 0) goto L96
            boolean r8 = r0.f(r7)
            if (r8 == 0) goto L54
            byte[] r8 = r0.j(r7)
            if (r8 == 0) goto L54
            int r9 = r8.length
            if (r9 != 0) goto L37
            r9 = r1
            goto L38
        L37:
            r9 = r5
        L38:
            r9 = r9 ^ r1
            if (r9 == 0) goto L54
            java.lang.Class<wq4.sa4> r9 = wq4.sa4.class
            java.lang.Object r9 = r9.newInstance()     // Catch: java.lang.Exception -> L4a
            r10 = r9
            com.tencent.mm.protobuf.f r10 = (com.tencent.mm.protobuf.f) r10     // Catch: java.lang.Exception -> L4a
            r10.parseFrom(r8)     // Catch: java.lang.Exception -> L4a
            com.tencent.mm.protobuf.f r9 = (com.tencent.mm.protobuf.f) r9     // Catch: java.lang.Exception -> L4a
            goto L55
        L4a:
            r8 = move-exception
            java.lang.Object[] r9 = new java.lang.Object[r5]
            java.lang.String r10 = "MultiProcessMMKV.decodeProtoBuffer"
            java.lang.String r11 = "decode ProtoBuffer"
            com.tencent.mm.sdk.platformtools.m2.n(r10, r8, r11, r9)
        L54:
            r9 = r2
        L55:
            wq4.sa4 r9 = (wq4.sa4) r9
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "[shouldShowPomEntryOnLoginPage] Key="
            r8.<init>(r10)
            r8.append(r7)
            java.lang.String r7 = ", username="
            r8.append(r7)
            if (r9 == 0) goto L6b
            java.lang.String r7 = r9.f409755d
            goto L6c
        L6b:
            r7 = r2
        L6c:
            r8.append(r7)
            java.lang.String r7 = ", isPomEnable="
            r8.append(r7)
            if (r9 == 0) goto L7d
            boolean r7 = r9.f409758g
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto L7e
        L7d:
            r7 = r2
        L7e:
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "MM.Mig.MigrationAccountService"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r7, r2)
            if (r9 == 0) goto L92
            boolean r7 = r9.f409758g
            if (r7 != r1) goto L92
            r7 = r1
            goto L93
        L92:
            r7 = r5
        L93:
            if (r7 == 0) goto L96
            return r1
        L96:
            int r6 = r6 + 1
            goto L17
        L9a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: sg1.t.sa():boolean");
    }
}

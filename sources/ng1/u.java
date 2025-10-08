package ng1;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.autogen.events.PCManagerBakEvent;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui.BakFinishUI;
import com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui.BakToPcUI;
import com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui.BakWaitingUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import nt0.w1;
import qg1.e0;
import qg1.f0;
import qg1.v;
import rd5.t0;
import rg0.j1;
import tq4.lf;
import vn.w0;

/* loaded from: classes14.dex */
public class u implements hg1.h {

    /* renamed from: d */
    public r f311118d;

    /* renamed from: e */
    public p f311119e;

    /* renamed from: f */
    public s f311120f;

    /* renamed from: g */
    public t f311121g;

    /* renamed from: m */
    public og1.e f311124m;

    /* renamed from: o */
    public String f311126o;

    /* renamed from: p */
    public String f311127p;

    /* renamed from: h */
    public final j f311122h = new j();

    /* renamed from: i */
    public d0 f311123i = new d0();

    /* renamed from: n */
    public int f311125n = -1;

    /* renamed from: q */
    public int f311128q = -1;

    /* renamed from: r */
    public int f311129r = 1;

    /* renamed from: s */
    public boolean f311130s = false;

    public static String c(int i16) {
        switch (i16) {
            case -1:
                return "COMMAND_NOT_SUPPORT";
            case 0:
                return "AUTHORIZE";
            case 1:
                return "BACKUP_INFO";
            case 2:
                return "RESTORE_INFO";
            case 3:
                return "BACKUP_START";
            case 4:
                return "BACKUP_CANCEL";
            case 5:
                return "BACKUP_FINISH";
            case 6:
                return "RESTORE_START";
            case 7:
                return "RESTORE_CANCE";
            case 8:
                return "RESTORE_FINISH";
            case 9:
                return "BACKUP_PAUSE";
            case 10:
                return "RESTORE_PAUSE";
            case 11:
                return "BACKUP_RESUME";
            case 12:
                return "RESTORE_RESUME";
            case 13:
                return "MERGE_PROGRESS";
            case 14:
                return "LOGOFF";
            case 15:
                return "EXIT";
            case 16:
                return "SHOW_BACKUP_RESTORE";
            case 17:
                return "COMMAND_WECHAT_LEAVE";
            default:
                return "" + i16;
        }
    }

    public static void f() {
        new PCManagerBakEvent().e();
    }

    @Override // hg1.h
    public void a(boolean z16, int i16, byte[] bArr, int i17) {
        if (z16 && bArr != null) {
            b(i16, new String(bArr));
        }
        if (i16 == 10001 || i16 == 10002) {
            a.h().j().f311092b = 1;
            new og1.a(a.h().f444535c, a.h().f444536d, zf1.f.f444531h, a.h().f444534b, 0, -1).P();
        }
        if (i16 == 3) {
            this.f311125n = -1;
            e0 e0Var = new e0();
            try {
                e0Var.parseFrom(bArr);
                m2.j("MicroMsg.BakPcProcessMgr", "recv cmd:%d (%s)", Integer.valueOf(e0Var.f336746d), c(e0Var.f336746d));
                int i18 = e0Var.f336746d;
                switch (i18) {
                    case 0:
                        if (!j1.a()) {
                            m2.s("MicroMsg.BakPcProcessMgr", "acc is not ready, not support pcmgr's auth", null);
                            i(e0Var.f336746d, 1, null);
                            return;
                        }
                        this.f311125n = e0Var.f336746d;
                        p pVar = this.f311119e;
                        if (pVar != null) {
                            BakToPcUI bakToPcUI = (BakToPcUI) pVar;
                            bakToPcUI.f87079f = 0;
                            bakToPcUI.f87080g.setVisibility(0);
                            bakToPcUI.f87081h.setVisibility(0);
                            new q3(Looper.getMainLooper()).post(new com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui.y(bakToPcUI));
                        } else {
                            m2.j("MicroMsg.BakPcProcessMgr", "authCallback is null", null);
                            l();
                        }
                        this.f311128q = 0;
                        this.f311129r = 1;
                        return;
                    case 1:
                        a.h().i().h();
                        a.h().j().a();
                        b(-1, null);
                        m2.e("MicroMsg.BakPcProcessMgr", "summerback new version not support old pc backup request toast upgrade pc", null);
                        return;
                    case 2:
                    case 5:
                    case 8:
                    case 13:
                    case 14:
                    default:
                        return;
                    case 3:
                        this.f311129r = 2;
                        this.f311128q = 3;
                        f();
                        h(e0Var.f336746d);
                        j jVar = this.f311122h;
                        jVar.getClass();
                        ((t0) t0.f344539d).p(new h(jVar));
                        return;
                    case 4:
                        this.f311128q = -1;
                        this.f311129r = 1;
                        f();
                        h(e0Var.f336746d);
                        og1.e eVar = this.f311124m;
                        if (eVar != null) {
                            eVar.cancel();
                            this.f311124m = null;
                        }
                        j jVar2 = this.f311122h;
                        if (jVar2 != null) {
                            jVar2.a();
                        }
                        s sVar = this.f311120f;
                        if (sVar != null) {
                            sVar.K2();
                            return;
                        }
                        return;
                    case 6:
                        this.f311128q = 5;
                        this.f311129r = 4;
                        f();
                        int i19 = e0Var.f336746d;
                        this.f311125n = i19;
                        r rVar = this.f311118d;
                        if (rVar != null) {
                            BakWaitingUI bakWaitingUI = (BakWaitingUI) rVar;
                            bakWaitingUI.f87084f = i19;
                            bakWaitingUI.f87086h.post(new com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui.b0(bakWaitingUI));
                        } else {
                            m2.j("MicroMsg.BakPcProcessMgr", "callback is null", null);
                        }
                        a.h().j().f311095e++;
                        pg1.k.g().e(new k(this), false, -1);
                        return;
                    case 7:
                        this.f311128q = -1;
                        this.f311129r = 1;
                        f();
                        h(e0Var.f336746d);
                        og1.e eVar2 = this.f311124m;
                        if (eVar2 != null) {
                            eVar2.cancel();
                            this.f311124m = null;
                        }
                        d0 d0Var = this.f311123i;
                        if (d0Var != null) {
                            d0Var.c();
                        }
                        s sVar2 = this.f311120f;
                        if (sVar2 != null) {
                            sVar2.K2();
                            return;
                        }
                        return;
                    case 9:
                        h(i18);
                        j jVar3 = this.f311122h;
                        if (jVar3 != null) {
                            m2.j("MicroMsg.BakPCServer", "pause", null);
                            jVar3.f311102f = true;
                            return;
                        }
                        return;
                    case 10:
                        h(i18);
                        d0 d0Var2 = this.f311123i;
                        if (d0Var2 != null) {
                            m2.j("MicroMsg.RecoverPCServer", "pause", null);
                            d0Var2.f311065g = true;
                            return;
                        }
                        return;
                    case 11:
                        h(i18);
                        j jVar4 = this.f311122h;
                        if (jVar4 != null) {
                            m2.j("MicroMsg.BakPCServer", "resume", null);
                            jVar4.f311102f = false;
                            synchronized (jVar4.f311100d) {
                                jVar4.f311100d.notifyAll();
                            }
                            return;
                        }
                        return;
                    case 12:
                        h(i18);
                        d0 d0Var3 = this.f311123i;
                        if (d0Var3 != null) {
                            m2.j("MicroMsg.RecoverPCServer", "resume", null);
                            d0Var3.f311065g = false;
                            synchronized (d0Var3.f311064f) {
                                d0Var3.f311064f.notifyAll();
                            }
                            return;
                        }
                        return;
                    case 15:
                        a.h().i().h();
                        a.h().j().a();
                        b(15, null);
                        return;
                    case 16:
                        h(i18);
                        t tVar = this.f311121g;
                        if (tVar != null) {
                            BakFinishUI bakFinishUI = (BakFinishUI) tVar;
                            bakFinishUI.f87066g.post(new com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui.h(bakFinishUI));
                            return;
                        }
                        return;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.BakPcProcessMgr", e16, "buf to PacketCommandReq error", new Object[0]);
            }
            m2.n("MicroMsg.BakPcProcessMgr", e16, "buf to PacketCommandReq error", new Object[0]);
        }
    }

    public final synchronized void b(int i16, String str) {
        m2.e("MicroMsg.BakPcProcessMgr", "callbackErr type:%d,  %s", Integer.valueOf(i16), str);
        if (i16 == 10006 || i16 == 10008) {
            m2.e("MicroMsg.BakPcProcessMgr", "callbackErr socketClose", null);
            this.f311128q = -1;
            this.f311129r = 1;
            f();
            a.h().j().f311092b = 2;
            a.h().j().a();
            r rVar = this.f311118d;
            if (rVar != null) {
                ((BakWaitingUI) rVar).b(i16);
            }
            p pVar = this.f311119e;
            if (pVar != null) {
                ((BakToPcUI) pVar).b(i16);
            }
            s sVar = this.f311120f;
            if (sVar != null) {
                sVar.b(i16);
            }
            t tVar = this.f311121g;
            if (tVar != null) {
                ((BakFinishUI) tVar).b(i16);
            }
        }
        if (i16 != 10009 && i16 != 10004) {
            p pVar2 = this.f311119e;
            if (i16 == 15) {
                if (pVar2 != null) {
                    ((BakToPcUI) pVar2).b(i16);
                }
                s sVar2 = this.f311120f;
                if (sVar2 != null) {
                    sVar2.b(i16);
                }
                r rVar2 = this.f311118d;
                if (rVar2 != null) {
                    BakWaitingUI bakWaitingUI = (BakWaitingUI) rVar2;
                    bakWaitingUI.f87086h.post(new com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui.c0(bakWaitingUI, i16));
                }
            }
            if (i16 == -1) {
                p pVar3 = this.f311119e;
                if (pVar3 != null) {
                    ((BakToPcUI) pVar3).b(i16);
                } else {
                    s sVar3 = this.f311120f;
                    if (sVar3 != null) {
                        sVar3.b(i16);
                    } else {
                        r rVar3 = this.f311118d;
                        if (rVar3 != null) {
                            BakWaitingUI bakWaitingUI2 = (BakWaitingUI) rVar3;
                            bakWaitingUI2.f87086h.post(new com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui.c0(bakWaitingUI2, i16));
                        }
                    }
                }
            }
            return;
        }
        m2.e("MicroMsg.BakPcProcessMgr", "callbackErr ip not match or connect failed: %d", Integer.valueOf(i16));
        a.h().j().f311092b = 2;
        a.h().j().a();
        k();
    }

    public int d() {
        m2.j("MicroMsg.BakPcProcessMgr", "getPCProgressPercent now progress:%d", Integer.valueOf(this.f311129r));
        int i16 = this.f311129r;
        if (i16 == 2 || i16 == 3) {
            this.f311122h.getClass();
            return 0;
        }
        if (i16 == 4 || i16 == 5) {
            return this.f311123i.f311076u;
        }
        if (i16 == 6 || i16 == 7) {
            return this.f311123i.f311071p;
        }
        m2.s("MicroMsg.BakPcProcessMgr", "wrong operatorStatus", null);
        return 0;
    }

    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v3 */
    public void e(int i16) {
        int i17;
        if (i16 == 0) {
            this.f311128q = 1;
        } else {
            this.f311128q = -1;
        }
        if (i16 == 1) {
            f0 f0Var = new f0();
            f0Var.f336754d = 0;
            f0Var.f336755e = i16;
            try {
                m2.j("MicroMsg.BakPcProcessMgr", "send auth cmd resp, status:%d", Integer.valueOf(i16));
                hg1.i.W(f0Var.toByteArray(), 4);
                return;
            } catch (Exception e16) {
                m2.n("MicroMsg.BakPcProcessMgr", e16, "buf to PacketCommandResponse err", new Object[0]);
                return;
            }
        }
        qg1.t tVar = new qg1.t();
        tVar.f336847h = 0L;
        tVar.f336849m = Build.MANUFACTURER;
        tVar.f336850n = w0.m();
        tVar.f336848i = 0L;
        tVar.f336851o = Build.VERSION.RELEASE;
        String strD = z2.f184811a;
        z7 z7VarA = z7.a(vj0.b.f0());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = a3.f199467a;
        byte[] byteArray = null;
        com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
        if ((!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) && eo.i.b()) {
            z7 z7VarA2 = z7.a(vj0.b.D());
            String str2 = z7VarA2.f199965f;
            if (str2 != null) {
                String strK2 = e8.k(str2, false, false);
                if (!str2.equals(strK2)) {
                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA2, null);
            if (!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b)) {
                strD = vj0.b.D();
            } else {
                com.tencent.mm.vfs.z2 z2VarO3 = b3Var.o(z7VarA2, z2VarO2);
                if (!z2VarO3.a() ? false : z2VarO3.f199952a.t(z2VarO3.f199953b)) {
                    strD = vj0.b.D();
                }
            }
        }
        tVar.f336846g = strD;
        tVar.f336845f = w1.m();
        tVar.f336844e = w1.s();
        tVar.f336843d = "" + lf.f366626g;
        try {
            PackageInfo packageInfo = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().getPackageInfo(com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageName(), 0);
            tVar.f336843d = packageInfo.versionName + ";" + packageInfo.versionCode + ";" + lf.f366626g;
            i17 = 0;
        } catch (Exception e17) {
            i17 = 0;
            m2.n("MicroMsg.BakPcProcessMgr", e17, "get packageInfo failed", new Object[0]);
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.y yVarDa = b1.da();
        String str3 = tVar.f336844e;
        Bitmap bitmapE = com.tencent.mm.modelavatar.y.e(yVarDa.g(str3, i17), str3, i17);
        if (bitmapE != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapE.compress(Bitmap.CompressFormat.PNG, i17, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Exception e18) {
                m2.n("MicroMsg.BakPcProcessMgr", e18, "close", new Object[i17]);
            }
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
        String strF = b1.da().f(tVar.f336844e, true, i17);
        Object[] objArr = new Object[2];
        objArr[i17] = strF;
        objArr[1] = Integer.valueOf(byteArray == null ? 0 : byteArray.length);
        m2.j("MicroMsg.BakPcProcessMgr", ", bmHDPath:%s, bm.buf.len:%d", objArr);
        if (!x8.M0(byteArray)) {
            tVar.f336852p = new com.tencent.mm.protobuf.g(byteArray);
        }
        byte[] bArrO = w6.O(strF, 0, -1);
        if (!x8.M0(bArrO)) {
            tVar.f336853q = new com.tencent.mm.protobuf.g(bArrO);
        }
        f0 f0Var2 = new f0();
        f0Var2.f336754d = 0;
        f0Var2.f336755e = i16;
        f0Var2.f336756f = tVar;
        try {
            m2.j("MicroMsg.BakPcProcessMgr", "send auth cmd resp, status:%d", Integer.valueOf(i16));
            hg1.i.W(f0Var2.toByteArray(), 4);
        } catch (Exception e19) {
            m2.n("MicroMsg.BakPcProcessMgr", e19, "buf to PacketCommandResponse err", new Object[0]);
        }
    }

    public void g(int i16) {
        e0 e0Var = new e0();
        e0Var.f336746d = i16;
        try {
            m2.j("MicroMsg.BakPcProcessMgr", "sendNormalReq cmd :%d (%s)", Integer.valueOf(i16), c(i16));
            hg1.i.W(e0Var.toByteArray(), 3);
        } catch (Exception e16) {
            m2.n("MicroMsg.BakPcProcessMgr", e16, "buf to PacketCommandRequest err", new Object[0]);
        }
    }

    public final void h(int i16) {
        i(i16, 0, null);
    }

    public void i(int i16, int i17, v vVar) {
        f0 f0Var = new f0();
        f0Var.f336754d = i16;
        f0Var.f336755e = i17;
        f0Var.f336759i = vVar;
        try {
            m2.j("MicroMsg.BakPcProcessMgr", "send cmd resp, status:%d, cmd:%d (%s)", Integer.valueOf(i17), Integer.valueOf(i16), c(i16));
            hg1.i.W(f0Var.toByteArray(), 4);
        } catch (Exception e16) {
            m2.n("MicroMsg.BakPcProcessMgr", e16, "buf to PacketCommandResponse err", new Object[0]);
        }
    }

    public synchronized void j(s sVar) {
        if (sVar != null) {
            this.f311120f = sVar;
            this.f311122h.f311106m = sVar;
            this.f311123i.f311070o = sVar;
            return;
        } else {
            if (this.f311120f instanceof com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui.e) {
                return;
            }
            this.f311120f = sVar;
            this.f311122h.f311106m = sVar;
            this.f311123i.f311070o = sVar;
            return;
        }
    }

    public void k() {
        Intent className = new Intent().setClassName(com.tencent.mm.sdk.platformtools.a3.f181960a, "com.tencent.mm.ui.LauncherUI");
        className.addFlags(335544320);
        className.putExtra("nofification_type", "back_to_pcmgr_error_notification");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(className);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcmodel/BakPcProcessMgr", "skipToBakErrorUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcmodel/BakPcProcessMgr", "skipToBakErrorUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void l() {
        Intent className = new Intent().setClassName(com.tencent.mm.sdk.platformtools.a3.f181960a, "com.tencent.mm.ui.LauncherUI");
        className.addFlags(335544320);
        className.putExtra("nofification_type", "back_to_pcmgr_notification");
        className.putExtra("newPCBackup", false);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(className);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcmodel/BakPcProcessMgr", "skipToBakToPcUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcmodel/BakPcProcessMgr", "skipToBakToPcUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void m() {
        d0 d0Var = this.f311123i;
        if (!d0Var.f311072q) {
            m2.e("MicroMsg.BakPcProcessMgr", "startMerge err state", null);
            return;
        }
        d0Var.getClass();
        m2.j("MicroMsg.RecoverPCServer", "startMerge", null);
        if (d0Var.f311073r) {
            m2.j("MicroMsg.RecoverPCServer", "hasStartMerge , return", null);
            return;
        }
        d0Var.f311077v = 0;
        a.h().k().f311129r = 6;
        d0Var.f311073r = true;
        pg1.k.g().e(new a0(d0Var), false, -1);
    }
}

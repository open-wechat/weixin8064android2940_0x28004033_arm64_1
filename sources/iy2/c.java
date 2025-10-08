package iy2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import hj1.p;
import hj1.q;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.mr4;
import wq4.or4;
import wq4.pr4;
import wq4.rf5;
import wq4.rr4;

/* loaded from: classes9.dex */
public class c extends a {

    /* renamed from: p */
    public final String f275097p;

    /* renamed from: q */
    public final p f275098q;

    public c(String str, String str2, String str3, boolean z16, p pVar) {
        if (z16) {
            this.f275094o = 0;
        } else {
            this.f275094o = 1;
        }
        this.f275097p = str;
        this.f275088f = str2;
        this.f275089g = str3;
        this.f275091i = "mbconfig_" + str;
        this.f275098q = pVar;
        this.f275090h.addAll(f.c());
        LinkedList linkedList = this.f275090h;
        mr4 mr4Var = new mr4();
        mr4Var.f405113d = "package_id";
        mr4Var.f405114e = "wechat-android";
        linkedList.add(mr4Var);
        m2.j("MicroMsg.Tinker.NetSceneCheckMagicUpdate", "PackageId:%s BaseID:%s type:%s ", str, this.f275088f, this.f275091i);
        g0 g0Var = g0.INSTANCE;
        g0Var.c(24470, this.f275091i, str, Integer.valueOf(this.f275094o), Boolean.FALSE);
        g0Var.y(1821, 3);
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        q qVar;
        m2.j("MicroMsg.Tinker.NetSceneCheckMagicUpdate", "errType:%d errCode:%d errMsg:%s ", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            or4 or4Var = (or4) ((o) v0Var).f66621b.f66604a;
            rr4 rr4Var = or4Var.f406751d;
            qVar = new q();
            if (rr4Var != null) {
                rf5 rf5Var = rr4Var.f409240i;
                if (rf5Var != null) {
                    qVar.f262092e = rf5Var.f409024d;
                    qVar.f262091d = rf5Var.f409026f;
                    qVar.f262095h = rf5Var.f409031n;
                }
                qVar.f262089b = Integer.valueOf(rr4Var.f409236e);
                qVar.f262090c = Integer.valueOf(rr4Var.f409238g);
                qVar.f262093f = rr4Var.f409235d;
                qVar.f262097j = this.f275097p;
                LinkedList linkedList = rr4Var.f409242n;
                if (linkedList != null && !linkedList.isEmpty()) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        pr4 pr4Var = (pr4) it.next();
                        if (pr4Var != null && !x8.K0(pr4Var.f407586d)) {
                            if (pr4Var.f407586d.equalsIgnoreCase("newApkMd5") || pr4Var.f407586d.equalsIgnoreCase("mbMd5")) {
                                qVar.f262098k = pr4Var.f407587e;
                            } else if (!pr4Var.f407586d.equalsIgnoreCase("oldApkMd5")) {
                                if (pr4Var.f407586d.equalsIgnoreCase("clientVersion") || pr4Var.f407586d.equalsIgnoreCase(AssistantStore.DownloadInfos.DownloadInfoColumns.VERSIONCODE)) {
                                    qVar.f262099l = pr4Var.f407587e;
                                } else if (pr4Var.f407586d.equalsIgnoreCase("originalName")) {
                                    qVar.f262100m = pr4Var.f407587e;
                                }
                            }
                        }
                    }
                }
            } else {
                m2.j("MicroMsg.Tinker.NetSceneCheckMagicUpdate", "node is nil prerrcode:%d ", Integer.valueOf(or4Var.f406756i));
            }
            qVar.f262096i = or4Var.f406756i;
        } else {
            qVar = new q();
            qVar.f262096i = -1;
        }
        this.f275098q.a(qVar);
        this.f275087e.onSceneEnd(i17, i18, str, this);
    }
}

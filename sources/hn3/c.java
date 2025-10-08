package hn3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.scanner.model.f1;
import com.tencent.mm.plugin.scanner.model.g1;
import com.tencent.mm.plugin.scanner.model.h1;
import com.tencent.mm.plugin.scanner.model.l0;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import rd5.t0;
import wq4.f44;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n1 f263445d;

    /* renamed from: e */
    public final /* synthetic */ int f263446e;

    /* renamed from: f */
    public final /* synthetic */ int f263447f;

    /* renamed from: g */
    public final /* synthetic */ String f263448g;

    public c(n1 n1Var, int i16, int i17, String str) {
        this.f263445d = n1Var;
        this.f263446e = i16;
        this.f263447f = i17;
        this.f263448g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r4 r4Var;
        r4 r4Var2;
        r4 r4Var3;
        r4 r4Var4;
        n1 n1Var = this.f263445d;
        if (n1Var != null && n1Var.getType() == 1812) {
            if (this.f263445d.isCanceled()) {
                m2.s("MicroMsg.ScanServerConfigManager", "onSceneEnd updateScanConfig is cancelled and ignore", null);
                return;
            }
            int i16 = this.f263446e;
            if (i16 != 0 || this.f263447f != 0) {
                e eVar = e.f263451d;
                int i17 = this.f263447f;
                String str = this.f263448g;
                n1 n1Var2 = this.f263445d;
                if (n1Var2 instanceof l0) {
                    int i18 = ((l0) n1Var2).f149645f;
                    ArrayList arrayList = (ArrayList) e.f263452e.get(Integer.valueOf(i18));
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((f1) ((b) it.next())).getClass();
                            m2.e("MicroMsg.ScanFastFocusEngineManager", "updateScanConfig onFailed errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                        }
                    }
                    e.f263452e.remove(Integer.valueOf(i18));
                    e.f263453f.remove(Integer.valueOf(i18));
                    return;
                }
                return;
            }
            n1 n1Var3 = this.f263445d;
            o.e(n1Var3, "null cannot be cast to non-null type com.tencent.mm.plugin.scanner.model.NetSceneScanConfigSync");
            f fVar = ((l0) n1Var3).f149644e.f66621b.f66604a;
            f44 f44Var = fVar != null ? (f44) fVar : null;
            e eVar2 = e.f263451d;
            n1 n1Var4 = this.f263445d;
            if (n1Var4 instanceof l0) {
                int i19 = ((l0) n1Var4).f149645f;
                ArrayList arrayList2 = (ArrayList) e.f263452e.get(Integer.valueOf(i19));
                if (arrayList2 != null) {
                    arrayList2.size();
                }
                if (arrayList2 != null) {
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        f1 f1Var = (f1) ((b) it5.next());
                        f1Var.getClass();
                        if (f44Var != null) {
                            m2.j("MicroMsg.ScanFastFocusEngineManager", "updateScanConfig onSuccess type: %d, version: %s, config: %s, guide: %s", Integer.valueOf(f44Var.f398756d), f44Var.f398757e, f44Var.f398758f, f44Var.f398759g);
                            h1 h1Var = h1.f149559a;
                            int i26 = f1Var.f149530a;
                            h1Var.n(i26, System.currentTimeMillis());
                            if (i26 == 2) {
                                String str2 = f44Var.f398758f;
                                if (!(str2 == null || str2.length() == 0) && (r4Var4 = h1.f149567i) != null) {
                                    r4Var4.putString("scan_config_focus_engine_config", f44Var.f398758f);
                                }
                            } else if (i26 != 3) {
                                if (i26 == 4) {
                                    String str3 = f44Var.f398758f;
                                    if (!(str3 == null || str3.length() == 0)) {
                                        String str4 = f44Var.f398758f;
                                        h1.f149571m = str4 != null ? str4 : "";
                                        r4 r4Var5 = h1.f149567i;
                                        if (r4Var5 != null) {
                                            r4Var5.putString("scan_config_phash_config", str4);
                                        }
                                    }
                                } else if (i26 == 6) {
                                    String str5 = f44Var.f398758f;
                                    if (!(str5 == null || str5.length() == 0)) {
                                        r4 r4Var6 = h1.f149567i;
                                        if (r4Var6 != null) {
                                            r4Var6.putString("scan_config_scan_merge_engine_config", f44Var.f398758f);
                                        }
                                        String str6 = f44Var.f398758f;
                                        ((t0) t0.f344539d).g(new g1(str6 != null ? str6 : ""));
                                    }
                                    String str7 = f44Var.f398759g;
                                    if (!(str7 == null || str7.length() == 0) && (r4Var2 = h1.f149567i) != null) {
                                        r4Var2.putString("scan_config_scan_merge_wording", f44Var.f398759g);
                                    }
                                    String str8 = f44Var.f398760h;
                                    if (!(str8 == null || str8.length() == 0) && (r4Var = h1.f149567i) != null) {
                                        r4Var.putString("scan_config_scan_retrieval_lite_succ_wording", f44Var.f398760h);
                                    }
                                    int i27 = f44Var.f398761i;
                                    if (i27 > 0) {
                                        m2.j("MicroMsg.ScanFastFocusEngineManager", "updateFrameLimitFromServer:" + i27, null);
                                        h1.f149563e = i27;
                                    }
                                }
                            } else {
                                String str9 = f44Var.f398758f;
                                if (!(str9 == null || str9.length() == 0) && (r4Var3 = h1.f149567i) != null) {
                                    r4Var3.putString("scan_config_guide_wording", f44Var.f398758f);
                                }
                            }
                        }
                    }
                }
                e.f263452e.remove(Integer.valueOf(i19));
                e.f263453f.remove(Integer.valueOf(i19));
            }
        }
    }
}

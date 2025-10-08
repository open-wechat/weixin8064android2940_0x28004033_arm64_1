package qz1;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.p95;
import wq4.q95;

/* loaded from: classes8.dex */
public final class e extends i {
    public e(Integer num, String str, String str2, String str3, String str4, String str5) {
        p95 p95Var = new p95();
        p95Var.f407201e = num != null ? num.intValue() : 0;
        p95Var.f407202f = str == null ? "" : str;
        p95Var.f407203g = str2 == null ? "" : str2;
        p95Var.f407204h = str3 == null ? "" : str3;
        p95Var.f407205i = str4 == null ? "" : str4;
        p95Var.f407206m = str5 == null ? "" : str5;
        m2.j("MicroMsg.NetSceneRecordExtraVideo", "[param] scene: " + p95Var.f407201e + ", package_name: " + p95Var.f407202f + ", package_sign: " + p95Var.f407203g + ", serial_id: " + p95Var.f407204h + ", video_id: " + p95Var.f407205i + ", aes_key: " + p95Var.f407206m, null);
        q95 q95Var = new q95();
        l lVar = new l();
        lVar.f66574a = p95Var;
        lVar.f66575b = q95Var;
        lVar.f66576c = "/cgi-bin/mmpay-bin/sec/recordextravideo";
        lVar.f66577d = 26256;
        lVar.f66588o = 2;
        k(lVar.a());
    }
}

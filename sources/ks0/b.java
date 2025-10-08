package ks0;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.util.Map;
import kotlin.jvm.internal.o;
import ms0.j;
import xs0.b2;
import xs0.n0;
import xs0.o2;

/* loaded from: classes6.dex */
public final class b implements oq1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f293846a;

    public b(e eVar, String str) {
        this.f293846a = eVar;
    }

    @Override // oq1.b
    public final void a(long j16, String str, Map map) {
        Object obj = map.get("udf_kv");
        Map map2 = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map2 != null ? map2.get("REPORT_KEY_DYNAMIC_PARAM_AUDIOINFO") : null;
        AudioCacheInfo audioCacheInfo = obj2 instanceof AudioCacheInfo ? (AudioCacheInfo) obj2 : null;
        Object obj3 = map2 != null ? map2.get("REPORT_KEY_DYNAMIC_PARAM_SOURCEPAGE") : null;
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        e eVar = this.f293846a;
        String str3 = eVar.f293855g;
        boolean zB = o.b(str, "view_exp");
        f fVar = eVar.f293853e;
        if (!zB) {
            if (!o.b(str, "view_clk") || fVar == null) {
                return;
            }
            n0 n0Var = (n0) fVar;
            if (audioCacheInfo == null) {
                return;
            }
            if (o.b(str2, "3") || o.b(str2, PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT)) {
                b2 b2Var = n0Var.f427416a;
                b2Var.r4(b2Var.b4().a(), audioCacheInfo);
                return;
            }
            return;
        }
        if (fVar != null) {
            n0 n0Var2 = (n0) fVar;
            if (audioCacheInfo == null) {
                return;
            }
            boolean z16 = o.b(str2, "3") || o.b(str2, PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT);
            b2 b2Var2 = n0Var2.f427416a;
            if (z16) {
                b2Var2.s4(b2Var2.b4().a(), audioCacheInfo);
                return;
            }
            es0.c cVarV3 = b2Var2.V3();
            if (cVarV3 != null) {
                String songId = audioCacheInfo.C;
                o.g(songId, "songId");
                j.f306493a.a(((o2) cVarV3).f427428a.b4().a(), songId);
            }
        }
    }
}

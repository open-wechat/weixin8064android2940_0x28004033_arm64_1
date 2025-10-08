package nb4;

import android.os.SystemClock;
import com.tencent.mm.plugin.vlog.model.m1;
import com.tencent.mm.plugin.vlog.model.n0;
import com.tencent.mm.plugin.vlog.model.p0;
import com.tencent.mm.plugin.vlog.model.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes13.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i f309671d;

    /* renamed from: e */
    public final /* synthetic */ m1 f309672e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, m1 m1Var) {
        super(0);
        this.f309671d = iVar;
        this.f309672e = m1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object jVar;
        i iVar = this.f309671d;
        r rVar = iVar.f309680e;
        rVar.getClass();
        m1 scriptModel = this.f309672e;
        kotlin.jvm.internal.o.g(scriptModel, "scriptModel");
        rVar.f309719b = scriptModel;
        StringBuilder sb6 = new StringBuilder("setEffectConfig ");
        sb6.append(rVar.hashCode());
        sb6.append(", previewPlay:");
        boolean z16 = rVar.f309718a;
        sb6.append(z16);
        sb6.append(", scale:[");
        sb6.append(iVar.f309686k);
        sb6.append(", ");
        sb6.append(iVar.f309687l);
        sb6.append("] : ");
        sb6.append(scriptModel.f165605d);
        m2.j("MicroMsg.VLogScriptReader", sb6.toString(), null);
        rVar.c(true);
        ArrayList arrayList = rVar.f309722e;
        arrayList.clear();
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (p0 p0Var : scriptModel.f165603b) {
            boolean z18 = p0Var instanceof p1;
            s sVar = rVar.f309723f;
            if (z18) {
                int i16 = sVar.f309731c;
                sVar.f309731c = i16 + 1;
                lm0.c cVar = sVar.f309729a[i16 % 2];
                m2.j("MicroMsg.VLogScriptTexCache", "requestExternalTex: " + cVar, null);
                int i17 = cVar != null ? cVar.f298746e : -1;
                m2.j("MicroMsg.VLogScriptReader", "prepare VideoMaterial:" + p0Var.f165638c + ", texture:" + i17, null);
                jVar = z16 ? new x(i17, rVar.f309727j, rVar.f309728k, (p1) p0Var, rVar.f309721d) : new l(i17, rVar.f309727j, rVar.f309728k, (p1) p0Var);
            } else if (p0Var instanceof n0) {
                int i18 = sVar.f309732d;
                sVar.f309732d = i18 + 1;
                lm0.c cVar2 = sVar.f309730b[i18 % 2];
                m2.j("MicroMsg.VLogScriptTexCache", "requestNormalTex: " + cVar2, null);
                int i19 = cVar2 != null ? cVar2.f298746e : -1;
                m2.j("MicroMsg.VLogScriptReader", "prepare ImageMaterial:" + p0Var.f165638c + ", texture:" + i19, null);
                jVar = new j(i19, rVar.f309727j, rVar.f309728k, (n0) p0Var);
            } else {
                jVar = null;
            }
            if (jVar != null) {
                arrayList.add(jVar);
                m2.j("MicroMsg.VLogScriptReader", "init cacheMaterialPlayer put " + p0Var.f165638c, null);
            }
        }
        Iterator it = ph5.n0.I0(arrayList, 1).iterator();
        while (it.hasNext()) {
            ((b) it.next()).c();
        }
        m2.j("MicroMsg.VLogScriptReader", "init prepare all material player cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", null);
        return f0.f319900a;
    }
}

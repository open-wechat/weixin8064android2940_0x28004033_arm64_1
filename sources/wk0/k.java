package wk0;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import wk5.n0;

/* loaded from: classes8.dex */
public final class k extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f392725b;

    public k(m mVar) {
        this.f392725b = mVar;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        r6[] r6VarArrE;
        m2.j("MagicSclStartupCoverService", "onEnterBackground", null);
        m mVar = this.f392725b;
        mVar.getClass();
        r4 r4Var = mVar.f392730g;
        long jP = r4Var.p("lastCheckFileTimeMagicWxGameDynamicCard", 0L);
        boolean z16 = x8.f182599a;
        if (System.currentTimeMillis() - jP < 604800000) {
            return;
        }
        r4Var.y("lastCheckFileTimeMagicWxGameDynamicCard", System.currentTimeMillis());
        m2.j("MagicSclStartupCoverService", "deleteOldFile realStart, " + jP, null);
        r6[] r6VarArrE2 = new r6(mVar.f392728e.f424352a + "/MagicWxGameDynamicCard").E();
        if (r6VarArrE2 != null) {
            for (r6 r6Var : r6VarArrE2) {
                if (r6Var.w() && (r6VarArrE = r6Var.E()) != null) {
                    for (r6 r6Var2 : r6VarArrE) {
                        if (r6Var2.x()) {
                            String name = r6Var2.getName();
                            kotlin.jvm.internal.o.f(name, "getName(...)");
                            if (!n0.y(name, FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, false)) {
                                m2.j("MagicSclStartupCoverService", "deleteOldFile, unmatched, path: " + r6Var2.getName() + ", ret: " + r6Var2.l(), null);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
    }
}

package x01;

import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import nt0.w1;
import pp2.f5;
import pp2.z8;
import wq4.kr2;

/* loaded from: classes9.dex */
public class b {

    /* renamed from: a */
    public static b f419115a;

    public static b a() {
        if (f419115a == null) {
            f419115a = new b();
        }
        return f419115a;
    }

    public String b(String str) {
        kr2 kr2VarGc;
        try {
            z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
            ra raVarI0 = z8VarKe.I0(str);
            return (raVarI0 == null || (kr2VarGc = ((w6) ((f5) n0.c(f5.class))).gc(raVarI0, str)) == null || kr2VarGc.f403382q == null) ? "" : String.format("{\"tipsid\":\"%s\";\"ctrltype\":%d;\"showtype\":%d;\"expose_count\":%d;\"first_expose_time\":%d;\"rece_time\":%d;\"redDotShowInfoExt\":%s}", raVarI0.field_tipsId, Integer.valueOf(raVarI0.field_ctrType), Integer.valueOf(kr2VarGc.f403372d), Integer.valueOf(kr2VarGc.f403382q.f407905d), Long.valueOf(kr2VarGc.f403382q.f407907f), Long.valueOf(raVarI0.field_time), z8VarKe.w0(raVarI0.field_ctrInfo).toString().replace(",", ";"));
        } catch (Exception unused) {
            return "";
        }
    }

    public boolean c() {
        boolean zXg = ((w6) ((f5) n0.c(f5.class))).xg();
        boolean z16 = !((w1.k() & 34359738368L) != 0);
        boolean z17 = ((l44.a0) n0.c(l44.a0.class)).isTeenMode() && ((l44.a0) n0.c(l44.a0.class)).X7() == 2;
        m2.j("MicroMsg.AiFinderData", "[isShowFinderEntrance] show:%s open:%s, isTeenModeAndNothing:%s", Boolean.valueOf(zXg), Boolean.valueOf(z16), Boolean.valueOf(z17));
        return zXg && z16 && !z17;
    }

    public boolean d() {
        boolean zIsTeenMode = ((l44.a0) n0.c(l44.a0.class)).isTeenMode();
        boolean z16 = !((w1.k() & 9007199254740992L) != 0);
        boolean zDa = ((g12.h) ((op2.e) n0.c(op2.e.class))).da();
        m2.j("MicroMsg.AiFinderData", "[isShowLiveEntrance] openLiveFriends:%s enableFinderLiveEntry:%s, isTeenMode:%s", Boolean.valueOf(zDa), Boolean.valueOf(z16), Boolean.valueOf(zIsTeenMode));
        return z16 && zDa && !zIsTeenMode;
    }
}

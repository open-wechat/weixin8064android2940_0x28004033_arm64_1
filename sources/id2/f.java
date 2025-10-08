package id2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tme.karaoke.lib_singreverb.ReverbNativeBridge;
import com.tme.karaoke.lib_singscore.ScorerNativeBridge;
import kotlin.jvm.internal.o;
import oh5.l;

/* loaded from: classes8.dex */
public final class f extends d {
    @Override // id2.d
    public String c() {
        return "InnerVersion";
    }

    @Override // id2.d
    public int d() {
        return 2;
    }

    @Override // id2.d
    public String e() {
        return "LiveKtvSdk";
    }

    @Override // id2.d
    public String g() {
        return "TMEKTVSoLoader";
    }

    @Override // id2.d
    public boolean i(WxUdrResource res) {
        o.g(res, "res");
        String str = res.postPath + "/lib_ktv_so";
        String strF = f(str, "libktv/lib_singscore-release", "libsingscore.so");
        String strF2 = f(str, "libktv/lib_singreverb-release", "libsingreverb.so");
        m2.j(this.f269350a, "isUnZipFileExit scorePath: " + strF + " reverbPath: " + strF2, null);
        return h(strF) && h(strF2);
    }

    @Override // id2.d
    public b l(WxUdrResource res) {
        String str;
        o.g(res, "res");
        String str2 = res.postPath + "/lib_ktv_so";
        l lVarK = k(f(str2, "libktv/lib_singscore-release", "libsingscore.so"));
        Object obj = lVarK.f319907d;
        if (((Boolean) obj).booleanValue()) {
            ScorerNativeBridge.Companion.getClass();
            vg5.f.f381543b = true;
            ScorerNativeBridge.loadRet = true;
            str = "";
        } else {
            str = "ScoreSoLoadFail_" + ((String) lVarK.f319908e);
        }
        l lVarK2 = k(f(str2, "libktv/lib_singreverb-release", "libsingreverb.so"));
        Object obj2 = lVarK2.f319907d;
        if (((Boolean) obj2).booleanValue()) {
            ReverbNativeBridge.Companion.getClass();
            ReverbNativeBridge.loadRet = true;
            ug5.d.f372934b = true;
        } else {
            if (str.length() > 0) {
                str = str + '\n';
            }
            str = str + "ReverbSoLoadFail" + ((String) lVarK2.f319908e);
        }
        m2.j(this.f269350a, "loadSoResource loadScoreRes: " + lVarK + " loadReverbRes: " + lVarK2, null);
        return new b(((Boolean) obj).booleanValue() && ((Boolean) obj2).booleanValue(), str);
    }
}

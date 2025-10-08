package id2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import kotlin.jvm.internal.o;
import oh5.l;

/* loaded from: classes8.dex */
public final class a extends d {
    @Override // id2.d
    public String c() {
        return "InnerVersion_Karaoke";
    }

    @Override // id2.d
    public int d() {
        return 2;
    }

    @Override // id2.d
    public String e() {
        return "LiveKaraokeSdk";
    }

    @Override // id2.d
    public String g() {
        return "KaraokeKTVSoLoader";
    }

    @Override // id2.d
    public boolean i(WxUdrResource res) {
        o.g(res, "res");
        String strF = f(res.postPath + "/lib_ktv_so", "live_karaoke", "liblive_karaoke.so");
        StringBuilder sb6 = new StringBuilder("isUnZipFileExit karaokePath: ");
        sb6.append(strF);
        m2.j(this.f269350a, sb6.toString(), null);
        return h(strF);
    }

    @Override // id2.d
    public b l(WxUdrResource res) {
        String str;
        o.g(res, "res");
        l lVarK = k(f(res.postPath + "/lib_ktv_so", "live_karaoke", "liblive_karaoke.so"));
        Object obj = lVarK.f319907d;
        if (((Boolean) obj).booleanValue()) {
            oh0.b.f319497b = true;
            str = "";
        } else {
            str = "KaraokeSoLoadFail_" + ((String) lVarK.f319908e);
        }
        m2.j(this.f269350a, "loadSoResource loadKaraokeRes: " + lVarK, null);
        return new b(((Boolean) obj).booleanValue(), str);
    }
}

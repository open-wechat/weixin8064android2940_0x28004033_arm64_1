package eg5;

import gg5.t3;
import gg5.w3;
import java.io.File;

/* loaded from: classes6.dex */
public class f {

    /* renamed from: a */
    public final gg5.m0 f221237a;

    /* renamed from: b */
    public boolean f221238b;

    /* renamed from: c */
    public final String f221239c;

    /* renamed from: d */
    public boolean f221240d;

    /* renamed from: e */
    public int f221241e;

    /* renamed from: f */
    public final String f221242f;

    /* renamed from: g */
    public final String f221243g;

    /* renamed from: h */
    public final int f221244h;

    /* renamed from: i */
    public String f221245i;

    /* renamed from: j */
    public final boolean f221246j;

    /* renamed from: k */
    public final String f221247k;

    /* renamed from: l */
    public final int f221248l;

    /* renamed from: m */
    public final ig5.a f221249m;

    public f(gg5.m0 m0Var, boolean z16, String str, boolean z17, int i16, String str2, String str3, int i17, String str4, boolean z18, boolean z19, String str5, int i18, ig5.a aVar) {
        this.f221237a = m0Var;
        this.f221238b = z16;
        this.f221239c = str;
        this.f221240d = z17;
        this.f221241e = i16;
        this.f221242f = str2;
        this.f221243g = str3;
        this.f221244h = i17;
        this.f221245i = str4;
        this.f221246j = z18;
        this.f221247k = str5;
        this.f221248l = i18;
        this.f221249m = aVar;
        if (a()) {
            return;
        }
        w3.c("UpdateConfig", toString());
        throw new RuntimeException("invalid update config");
    }

    public boolean a() {
        String str;
        String str2;
        String str3;
        if ((this.f221238b && ((str3 = this.f221239c) == null || str3.isEmpty())) || (str = this.f221243g) == null || str.isEmpty() || this.f221244h == -1) {
            return false;
        }
        return (this.f221238b && this.f221240d && ((str2 = this.f221242f) == null || str2.isEmpty())) ? false : true;
    }

    public String b() {
        String str;
        if (!a()) {
            throw new RuntimeException("invalid update config");
        }
        boolean z16 = this.f221240d;
        int i16 = this.f221244h;
        if (!z16) {
            ig5.a aVar = this.f221249m;
            return (aVar == null || ig5.a.SEVEN_ZIP != aVar) ? t3.e(i16) : t3.c(i16);
        }
        int i17 = this.f221248l;
        if (i17 != 1 && i17 != 2) {
            throw new RuntimeException("invalid patchType in updateConfig");
        }
        if (t3.r(i16)) {
            str = t3.n(i16) + File.separator + "zip";
        } else if (t3.a(i16)) {
            w3.f("XWebFileUtil", "getDownloadPatchPath, version:" + i16 + ", use new data dir");
            str = t3.p(i16) + File.separator + "zip";
        } else {
            str = t3.n(i16) + File.separator + "zip";
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (i17 == 1) {
            return str + File.separator + "patch.zip";
        }
        if (i17 != 2) {
            w3.c("XWebFileUtil", "invalid patchType in updateConfig");
            return "";
        }
        return str + File.separator + "hpatch.zip";
    }

    public String toString() {
        return "UpdateConfig{needCheckMd5=" + this.f221238b + ", downloadFileMd5='" + this.f221239c + "', isPatchUpdate=" + this.f221240d + ", nPatchTargetVersion=" + this.f221241e + ", patchEndFileMd5='" + this.f221242f + "', downUrl='" + this.f221243g + "', apkVer=" + this.f221244h + ", fullPackageType=" + this.f221249m + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(e eVar) {
        eVar.getClass();
        boolean z16 = eVar.f221228a;
        eVar.getClass();
        this(null, z16, null, eVar.f221229b, eVar.f221230c, eVar.f221231d, eVar.f221232e, eVar.f221233f, null, false, false, eVar.f221234g, eVar.f221235h, eVar.f221236i);
    }
}

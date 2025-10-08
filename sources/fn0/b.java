package fn0;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.sight.base.e;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a */
    public String f231923a;

    /* renamed from: b */
    public String f231924b;

    /* renamed from: c */
    public boolean f231925c;

    /* renamed from: d */
    public int f231926d;

    /* renamed from: e */
    public int f231927e;

    /* renamed from: f */
    public String f231928f;

    /* renamed from: g */
    public String f231929g;

    /* renamed from: h */
    public int f231930h;

    /* renamed from: i */
    public int f231931i;

    /* renamed from: j */
    public String f231932j;

    /* renamed from: k */
    public ArrayList f231933k;

    /* renamed from: l */
    public ArrayList f231934l;

    /* renamed from: m */
    public boolean f231935m;

    /* renamed from: n */
    public Bundle f231936n;

    /* renamed from: o */
    public Rect f231937o;

    /* renamed from: p */
    public int f231938p;

    public b(String str, String str2, boolean z16, int i16, int i17, String str3, String str4, int i18, int i19, String str5, ArrayList arrayList, ArrayList arrayList2, boolean z17, Bundle bundle, Rect rect, int i26, int i27, i iVar) {
        String sourceVideoPath = (i27 & 1) != 0 ? "" : str;
        String sourceThumb = (i27 & 2) != 0 ? "" : str2;
        boolean z18 = (i27 & 4) != 0 ? false : z16;
        int i28 = (i27 & 8) != 0 ? 0 : i16;
        int i29 = (i27 & 16) != 0 ? 0 : i17;
        String daemonVideoPath = (i27 & 32) != 0 ? "" : str3;
        String daemonSourceThumb = (i27 & 64) != 0 ? "" : str4;
        int i36 = (i27 & 128) != 0 ? 0 : i18;
        int i37 = (i27 & 256) != 0 ? 0 : i19;
        String photoPath = (i27 & 512) == 0 ? str5 : "";
        ArrayList photoList = (i27 & 1024) != 0 ? new ArrayList() : arrayList;
        ArrayList videoList = (i27 & 2048) != 0 ? new ArrayList() : arrayList2;
        boolean z19 = (i27 & 4096) != 0 ? false : z17;
        Bundle bundle2 = (i27 & 8192) != 0 ? null : bundle;
        Rect rect2 = (i27 & 16384) != 0 ? new Rect() : rect;
        int i38 = (i27 & 32768) != 0 ? 0 : i26;
        o.g(sourceVideoPath, "sourceVideoPath");
        o.g(sourceThumb, "sourceThumb");
        o.g(daemonVideoPath, "daemonVideoPath");
        o.g(daemonSourceThumb, "daemonSourceThumb");
        o.g(photoPath, "photoPath");
        o.g(photoList, "photoList");
        o.g(videoList, "videoList");
        o.g(rect2, "rect");
        this.f231923a = sourceVideoPath;
        this.f231924b = sourceThumb;
        this.f231925c = z18;
        this.f231926d = i28;
        this.f231927e = i29;
        this.f231928f = daemonVideoPath;
        this.f231929g = daemonSourceThumb;
        this.f231930h = i36;
        this.f231931i = i37;
        this.f231932j = photoPath;
        this.f231933k = photoList;
        this.f231934l = videoList;
        this.f231935m = z19;
        this.f231936n = bundle2;
        this.f231937o = rect2;
        this.f231938p = i38;
    }

    public final boolean a() {
        return !TextUtils.isEmpty(this.f231923a) && w6.k(this.f231923a);
    }

    public final boolean b() {
        return !TextUtils.isEmpty(this.f231928f) && w6.k(this.f231928f);
    }

    public final ArrayList c() {
        return this.f231933k;
    }

    public final String d() {
        return a() ? this.f231923a : this.f231928f;
    }

    public final String e() {
        return this.f231923a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f231923a, bVar.f231923a) && o.b(this.f231924b, bVar.f231924b) && this.f231925c == bVar.f231925c && this.f231926d == bVar.f231926d && this.f231927e == bVar.f231927e && o.b(this.f231928f, bVar.f231928f) && o.b(this.f231929g, bVar.f231929g) && this.f231930h == bVar.f231930h && this.f231931i == bVar.f231931i && o.b(this.f231932j, bVar.f231932j) && o.b(this.f231933k, bVar.f231933k) && o.b(this.f231934l, bVar.f231934l) && this.f231935m == bVar.f231935m && o.b(this.f231936n, bVar.f231936n) && o.b(this.f231937o, bVar.f231937o) && this.f231938p == bVar.f231938p;
    }

    public final void f() {
        if (this.f231933k.size() == 0 && this.f231934l.size() == 1) {
            String str = (String) n0.V(this.f231934l);
            this.f231923a = str;
            com.tencent.mm.plugin.sight.base.b bVarC = e.c(str, true);
            if (bVarC != null) {
                this.f231927e = bVarC.f152630a;
            }
        }
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((this.f231923a.hashCode() * 31) + this.f231924b.hashCode()) * 31) + Boolean.hashCode(this.f231925c)) * 31) + Integer.hashCode(this.f231926d)) * 31) + Integer.hashCode(this.f231927e)) * 31) + this.f231928f.hashCode()) * 31) + this.f231929g.hashCode()) * 31) + Integer.hashCode(this.f231930h)) * 31) + Integer.hashCode(this.f231931i)) * 31) + this.f231932j.hashCode()) * 31) + this.f231933k.hashCode()) * 31) + this.f231934l.hashCode()) * 31) + Boolean.hashCode(this.f231935m)) * 31;
        Bundle bundle = this.f231936n;
        return ((((iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31) + this.f231937o.hashCode()) * 31) + Integer.hashCode(this.f231938p);
    }

    public String toString() {
        return "MediaCaptureInfo(sourceVideoPath=" + this.f231923a + ", sourceThumb=" + this.f231924b + ", isCaptureVideo=" + this.f231925c + ", startTime=" + this.f231926d + ", endTime=" + this.f231927e + ", daemonVideoPath=" + this.f231928f + ", daemonSourceThumb=" + this.f231929g + ", daemonStartTime=" + this.f231930h + ", daemonEndTime=" + this.f231931i + ", photoPath=" + this.f231932j + ", photoList=" + this.f231933k + ", videoList=" + this.f231934l + ", isLandscape=" + this.f231935m + ", extInfo=" + this.f231936n + ", rect=" + this.f231937o + ", backgroundColor=" + this.f231938p + ')';
    }
}

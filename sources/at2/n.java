package at2;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.GalleryOpeReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nt0.kc;

/* loaded from: classes10.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public int f9125a;

    /* renamed from: b, reason: collision with root package name */
    public int f9126b;

    /* renamed from: c, reason: collision with root package name */
    public int f9127c;

    /* renamed from: d, reason: collision with root package name */
    public int f9128d;

    /* renamed from: e, reason: collision with root package name */
    public int f9129e;

    /* renamed from: f, reason: collision with root package name */
    public int f9130f;

    /* renamed from: g, reason: collision with root package name */
    public int f9131g;

    /* renamed from: h, reason: collision with root package name */
    public int f9132h;

    /* renamed from: i, reason: collision with root package name */
    public int f9133i;

    /* renamed from: j, reason: collision with root package name */
    public int f9134j;

    /* renamed from: k, reason: collision with root package name */
    public int f9135k;

    /* renamed from: l, reason: collision with root package name */
    public int f9136l;

    /* renamed from: m, reason: collision with root package name */
    public int f9137m;

    /* renamed from: n, reason: collision with root package name */
    public int f9138n;

    /* renamed from: o, reason: collision with root package name */
    public int f9139o;

    /* renamed from: p, reason: collision with root package name */
    public String f9140p;

    /* renamed from: q, reason: collision with root package name */
    public long f9141q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f9142r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f9143s = false;

    /* renamed from: t, reason: collision with root package name */
    public String f9144t = "";

    /* renamed from: u, reason: collision with root package name */
    public final List f9145u = new ArrayList(9);

    /* renamed from: v, reason: collision with root package name */
    public final List f9146v = new ArrayList(9);

    /* renamed from: w, reason: collision with root package name */
    public final List f9147w = new ArrayList(9);

    /* renamed from: x, reason: collision with root package name */
    public final List f9148x = new ArrayList(9);

    /* renamed from: y, reason: collision with root package name */
    public final List f9149y = new ArrayList(9);

    /* renamed from: z, reason: collision with root package name */
    public final HashMap f9150z = new HashMap(9);
    public final Set A = new HashSet();
    public final ThreadLocal B = new k(this);
    public boolean C = false;
    public l D = new l();

    public n(k kVar) {
    }

    public void a(String str) {
        m2.j("MicroMsg.GalleryReporter", "path: %s.", str);
        if (x8.K0(str)) {
            return;
        }
        ((ArrayList) this.f9145u).remove(str);
        ((ArrayList) this.f9146v).remove(str);
        ((ArrayList) this.f9147w).remove(str);
        ((ArrayList) this.f9148x).remove(str);
        ((ArrayList) this.f9149y).remove(str);
        this.f9150z.remove(str);
        ((HashSet) this.A).remove(str);
    }

    public void b() {
        List list = this.f9145u;
        this.f9129e = ((ArrayList) list).size();
        List list2 = this.f9146v;
        this.f9130f = ((ArrayList) list2).size();
        List list3 = this.f9147w;
        this.f9131g = ((ArrayList) list3).size();
        List list4 = this.f9148x;
        this.f9132h = ((ArrayList) list4).size();
        List list5 = this.f9149y;
        this.f9133i = ((ArrayList) list5).size();
        long jMax = Math.max(kc.c() - this.f9141q, 0L);
        StringBuilder sb6 = new StringBuilder();
        HashMap map = this.f9150z;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            sb6.append(((Map.Entry) it.next()).getValue());
            sb6.append("|");
        }
        GalleryOpeReportStruct galleryOpeReportStruct = new GalleryOpeReportStruct();
        galleryOpeReportStruct.f55434d = this.f9125a;
        galleryOpeReportStruct.f55435e = this.f9126b;
        galleryOpeReportStruct.f55436f = this.f9127c;
        galleryOpeReportStruct.f55437g = this.f9128d;
        galleryOpeReportStruct.f55438h = this.f9129e;
        galleryOpeReportStruct.f55439i = this.f9130f;
        galleryOpeReportStruct.f55440j = this.f9131g;
        galleryOpeReportStruct.f55441k = this.f9132h;
        galleryOpeReportStruct.f55442l = this.f9133i;
        galleryOpeReportStruct.f55443m = galleryOpeReportStruct.b("sendMediaPoi", sb6.toString(), true);
        galleryOpeReportStruct.f55444n = this.f9134j;
        galleryOpeReportStruct.f55445o = this.f9135k;
        galleryOpeReportStruct.f55446p = this.f9138n;
        galleryOpeReportStruct.f55447q = this.f9139o;
        galleryOpeReportStruct.f55448r = galleryOpeReportStruct.b("SendSessionID", this.f9140p, true);
        galleryOpeReportStruct.f55451u = jMax;
        galleryOpeReportStruct.f55449s = this.f9136l;
        galleryOpeReportStruct.f55450t = this.f9137m;
        galleryOpeReportStruct.f55454x = this.C ? 1 : 0;
        galleryOpeReportStruct.f55452v = this.f9142r ? 1L : 0L;
        galleryOpeReportStruct.f55455y = galleryOpeReportStruct.b("FinalSelectedImageCountDetail", this.f9144t, true);
        if (this.f9143s) {
            galleryOpeReportStruct.B = galleryOpeReportStruct.b("QuickSendActionCount", this.D.b(), true);
            this.D.b();
        } else {
            galleryOpeReportStruct.A = galleryOpeReportStruct.b("BigPhotoActionCount", this.D.b(), true);
            this.D.b();
        }
        galleryOpeReportStruct.k();
        if (m2.k()) {
            galleryOpeReportStruct.n().replace(APLogFileUtil.SEPARATOR_LINE, " ");
        }
        this.f9125a = 0;
        this.f9126b = 0;
        this.f9127c = 0;
        this.f9128d = 0;
        this.f9129e = 0;
        this.f9130f = 0;
        this.f9131g = 0;
        this.f9132h = 0;
        this.f9133i = 0;
        this.f9134j = 0;
        this.f9135k = 0;
        this.f9138n = 0;
        this.f9139o = 0;
        this.f9140p = "";
        this.C = false;
        this.f9142r = false;
        ((ArrayList) list).clear();
        ((ArrayList) list2).clear();
        ((ArrayList) list3).clear();
        ((ArrayList) list4).clear();
        ((ArrayList) list5).clear();
        this.f9144t = "";
        this.D = new l();
        map.clear();
        ((HashSet) this.A).clear();
        this.f9143s = false;
    }

    public void c(String str, int i16, int i17) {
        if (i16 < 0 || i16 > 4) {
            m2.e("MicroMsg.GalleryReporter", "type error, %d.", Integer.valueOf(i16));
            return;
        }
        if (x8.K0(str)) {
            m2.e("MicroMsg.GalleryReporter", "path is invalid!", null);
            return;
        }
        m2.j("MicroMsg.GalleryReporter", "type: %d, path: %s.", Integer.valueOf(i16), str);
        List list = this.f9145u;
        boolean zContains = ((ArrayList) list).contains(str);
        Set set = this.A;
        HashMap map = this.f9150z;
        boolean z16 = true;
        if (zContains) {
            ((ArrayList) list).remove(str);
            m2.j("MicroMsg.GalleryReporter", "sendCountFromSearchUnOCRList, remove.", null);
        } else {
            List list2 = this.f9146v;
            if (((ArrayList) list2).contains(str)) {
                ((ArrayList) list2).remove(str);
                m2.j("MicroMsg.GalleryReporter", "sendCountFromSearchOCRList, remove.", null);
            } else {
                List list3 = this.f9147w;
                if (((ArrayList) list3).contains(str)) {
                    ((ArrayList) list3).remove(str);
                    m2.j("MicroMsg.GalleryReporter", "sendCountFromClassifyList, remove.", null);
                } else {
                    List list4 = this.f9148x;
                    if (((ArrayList) list4).contains(str)) {
                        ((ArrayList) list4).remove(str);
                        m2.j("MicroMsg.GalleryReporter", "sendCountFromDefaultList, remove.", null);
                    } else {
                        List list5 = this.f9149y;
                        if (((ArrayList) list5).contains(str)) {
                            ((ArrayList) list5).remove(str);
                            m2.j("MicroMsg.GalleryReporter", "sendCountFromOtherList, remove.", null);
                        } else {
                            m2.j("MicroMsg.GalleryReporter", "add!!!", null);
                            if (i16 == 0) {
                                ((ArrayList) list).add(str);
                            } else if (i16 == 1) {
                                ((ArrayList) list2).add(str);
                            } else if (i16 == 2) {
                                ((ArrayList) list3).add(str);
                            } else if (i16 == 3) {
                                ((ArrayList) list4).add(str);
                            } else if (i16 == 4) {
                                ((ArrayList) list5).add(str);
                            }
                            map.put(str, Integer.valueOf(i17));
                            if (((Boolean) this.B.get()).booleanValue()) {
                                ((HashSet) set).add(str);
                            }
                            z16 = false;
                        }
                    }
                }
            }
        }
        if (z16) {
            map.remove(str);
            ((HashSet) set).remove(str);
        }
    }
}

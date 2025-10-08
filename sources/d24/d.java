package d24;

import com.tencent.mm.autogen.mmdata.rpt.StoryChatTopBarEntranceExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryComposeReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryDoubleTapHeadViewStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryDownloadReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryEntranceExposeReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryImageVideoRemuxStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryImageVideoZipStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryPageExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryPreviewReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryProfileTabExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.StorySinglePreviewReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryStatusChangeStruct;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a */
    public static final d f207627a = new d();

    /* renamed from: b */
    public static StoryPageExposeStruct f207628b = new StoryPageExposeStruct();

    /* renamed from: c */
    public static int f207629c = -1;

    /* renamed from: d */
    public static StoryPreviewReportStruct f207630d = new StoryPreviewReportStruct();

    /* renamed from: e */
    public static a f207631e = new a();

    /* renamed from: f */
    public static final Set f207632f = Collections.synchronizedSet(new HashSet());

    /* renamed from: g */
    public static final Set f207633g = Collections.synchronizedSet(new HashSet());

    /* renamed from: h */
    public static boolean f207634h = true;

    /* renamed from: i */
    public static boolean f207635i = true;

    /* renamed from: j */
    public static final StoryChatTopBarEntranceExposeStruct f207636j = new StoryChatTopBarEntranceExposeStruct();

    /* renamed from: k */
    public static final StoryDoubleTapHeadViewStruct f207637k = new StoryDoubleTapHeadViewStruct();

    /* renamed from: l */
    public static StoryDownloadReportStruct f207638l;

    /* renamed from: m */
    public static StorySinglePreviewReportStruct f207639m;

    /* renamed from: n */
    public static final StoryProfileTabExposeStruct f207640n;

    /* renamed from: o */
    public static long f207641o;

    /* renamed from: p */
    public static long f207642p;

    /* renamed from: q */
    public static StoryStatusChangeStruct f207643q;

    static {
        new StoryComposeReportStruct();
        new StoryImageVideoRemuxStruct();
        new StoryImageVideoZipStruct();
        f207638l = new StoryDownloadReportStruct();
        new HashMap();
        f207639m = new StorySinglePreviewReportStruct();
        f207640n = new StoryProfileTabExposeStruct();
        new StoryEntranceExposeReportStruct();
        f207643q = new StoryStatusChangeStruct();
    }

    public static void f(d dVar, long j16, String storyId, long j17, long j18, long j19, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            j17 = f207630d.f57998e;
        }
        if ((i16 & 8) != 0) {
            j18 = f207630d.f57999f;
        }
        if ((i16 & 16) != 0) {
            j19 = 0;
        }
        dVar.getClass();
        o.g(storyId, "storyId");
        StoryStatusChangeStruct storyStatusChangeStruct = f207643q;
        storyStatusChangeStruct.f58059d = storyStatusChangeStruct.b("StoryId", storyId, true);
        StoryStatusChangeStruct storyStatusChangeStruct2 = f207643q;
        storyStatusChangeStruct2.f58060e = j16;
        storyStatusChangeStruct2.f58063h = j19;
        storyStatusChangeStruct2.f58061f = j17;
        storyStatusChangeStruct2.f58062g = j18;
        storyStatusChangeStruct2.k();
        f207643q = new StoryStatusChangeStruct();
    }

    public final void a(int i16) {
        int i17 = f207629c;
        if (i17 == -1 && i16 == 4) {
            f207629c = i16;
            return;
        }
        if (i17 == 10 && i16 == 11) {
            f207629c = i16;
            return;
        }
        f207629c = i16;
        a aVar = f207631e;
        aVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("aid", i16);
        jSONObject.put("td", aVar.f207607a.length() + 1);
        if (aVar.f207607a.toString().length() + jSONObject.toString().length() <= 1000) {
            synchronized (aVar.f207608b) {
                aVar.f207607a.put(jSONObject);
            }
        }
    }

    public final void b() {
        f207628b.k();
        f207628b = new StoryPageExposeStruct();
    }

    public final void c() {
        String strR;
        StoryPreviewReportStruct storyPreviewReportStruct = f207630d;
        if (0 == storyPreviewReportStruct.f58007n) {
            g();
            return;
        }
        a aVar = f207631e;
        synchronized (aVar.f207608b) {
            String string = aVar.f207607a.toString();
            o.f(string, "toString(...)");
            strR = i0.r(string, ",", ";", false);
            aVar.f207607a = new JSONArray();
        }
        storyPreviewReportStruct.f58011r = storyPreviewReportStruct.b("ActionTrace", strR, true);
        StoryPreviewReportStruct storyPreviewReportStruct2 = f207630d;
        storyPreviewReportStruct2.f58012s += storyPreviewReportStruct2.f58009p;
        storyPreviewReportStruct2.k();
        StoryPreviewReportStruct storyPreviewReportStruct3 = f207630d;
        storyPreviewReportStruct3.f58005l = 0L;
        storyPreviewReportStruct3.f58009p = 0L;
        storyPreviewReportStruct3.f58008o = 0L;
        storyPreviewReportStruct3.f58006m = 0L;
        storyPreviewReportStruct3.f58010q = 0L;
        storyPreviewReportStruct3.f58002i = 0L;
        storyPreviewReportStruct3.f58012s = 0L;
        storyPreviewReportStruct3.f58015v = 0L;
        storyPreviewReportStruct3.f58013t = storyPreviewReportStruct3.b("SessionId", "", true);
        g();
    }

    public final void d() {
        StoryProfileTabExposeStruct storyProfileTabExposeStruct = f207640n;
        if (storyProfileTabExposeStruct.f58021i != 0) {
            storyProfileTabExposeStruct.k();
            storyProfileTabExposeStruct.f58021i = 0L;
            storyProfileTabExposeStruct.f58017e = 0L;
            storyProfileTabExposeStruct.f58016d = 0L;
            storyProfileTabExposeStruct.f58018f = 0L;
            storyProfileTabExposeStruct.f58019g = f207641o;
            storyProfileTabExposeStruct.f58020h = 0L;
            storyProfileTabExposeStruct.f58022j = f207642p;
        }
    }

    public final void e() {
        StorySinglePreviewReportStruct storySinglePreviewReportStruct = f207639m;
        if (storySinglePreviewReportStruct.f58043f == 0) {
            f207639m = new StorySinglePreviewReportStruct();
        } else {
            storySinglePreviewReportStruct.k();
            f207639m = new StorySinglePreviewReportStruct();
        }
    }

    public final void g() {
        f207631e = new a();
        f207629c = -1;
        f207632f.clear();
        f207633g.clear();
    }
}

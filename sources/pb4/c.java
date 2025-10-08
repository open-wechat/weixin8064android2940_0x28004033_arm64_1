package pb4;

import android.media.MediaFormat;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.VideoCompositionPerformanceStruct;
import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import e80.x0;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import l65.j;
import mb4.e;
import mb4.f;
import mb4.g;
import wk5.i0;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a */
    public static final c f326501a = new c();

    /* renamed from: b */
    public static final HashMap f326502b = new HashMap();

    public final f a(i1 it) {
        f fVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        o.g(it, "it");
        int i16 = it.f165546b;
        j jVar = it.f165556l;
        if (i16 == 2) {
            g gVar = new g();
            gVar.f303775f = jVar.f296193h;
            e(gVar, it.f165545a);
            fVar = gVar;
        } else if (i16 == 1) {
            f eVar = new e();
            ArrayList arrayList3 = eVar.f303771b;
            arrayList3.add(Integer.valueOf(it.f165550f));
            arrayList3.add(Integer.valueOf(it.f165551g));
            fVar = eVar;
        } else {
            fVar = null;
        }
        if (fVar != null) {
            fVar.f303770a = i16;
        }
        if (fVar != null && (arrayList2 = fVar.f303772c) != null) {
            arrayList2.add(Long.valueOf(jVar.f296189d));
        }
        if (fVar != null && (arrayList = fVar.f303772c) != null) {
            arrayList.add(Long.valueOf(jVar.f296190e));
        }
        return fVar;
    }

    public final void b(String key) {
        o.g(key, "key");
        HashMap map = f326502b;
        VideoCompositionPerformanceStruct videoCompositionPerformanceStruct = (VideoCompositionPerformanceStruct) map.get(key);
        if (videoCompositionPerformanceStruct != null) {
            videoCompositionPerformanceStruct.k();
        }
        map.remove(key);
        m2.j("MicroMsg.VideoCompositionPerformance", "do report key:".concat(key), null);
    }

    public final VideoCompositionPerformanceStruct c(String key) {
        o.g(key, "key");
        HashMap map = f326502b;
        if (!map.containsKey(key)) {
            map.put(key, new VideoCompositionPerformanceStruct());
            Object obj = map.get(key);
            o.d(obj);
            VideoCompositionPerformanceStruct videoCompositionPerformanceStruct = (VideoCompositionPerformanceStruct) obj;
            videoCompositionPerformanceStruct.f58649k = videoCompositionPerformanceStruct.b("EditId", key, true);
            m2.j("MicroMsg.VideoCompositionPerformance", "getReportStruct: create ".concat(key), null);
            Object obj2 = map.get(key);
            o.d(obj2);
        }
        Object obj3 = map.get(key);
        o.d(obj3);
        return (VideoCompositionPerformanceStruct) obj3;
    }

    public final void d(String key, String str) {
        x0 x0VarC;
        String string;
        o.g(key, "key");
        VideoCompositionPerformanceStruct videoCompositionPerformanceStructC = c(key);
        if (str == null || !w6.k(str) || (x0VarC = MultiMediaVideoChecker.f147146a.c(str, false)) == null) {
            return;
        }
        com.tencent.mm.plugin.sight.base.b bVar = x0VarC.f219721l;
        videoCompositionPerformanceStructC.f58648j = videoCompositionPerformanceStructC.b("OutputMediaInfo", (bVar == null || (string = bVar.toString()) == null) ? null : i0.r(string, ",", ";", false), true);
        videoCompositionPerformanceStructC.f58646h = (long) x0VarC.f219712c;
        videoCompositionPerformanceStructC.f58652n = x0VarC.f219713d;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(x0VarC.f219710a / 100);
        sb6.append('x');
        sb6.append(x0VarC.f219711b / 100);
        videoCompositionPerformanceStructC.f58647i = videoCompositionPerformanceStructC.b("OutputVideoResolution", sb6.toString(), true);
    }

    public final void e(g gVar, String str) {
        x0 x0VarC = MultiMediaVideoChecker.f147146a.c(str, true);
        if (x0VarC != null) {
            gVar.f303774e = x0VarC.f219714e;
            gVar.f303773d = x0VarC.f219712c;
            gVar.f303776g = x0VarC.f219719j;
            gVar.f303777h = x0VarC.f219717h;
            gVar.f303786q = x0VarC.f219713d;
            ArrayList arrayList = gVar.f303771b;
            arrayList.add(Integer.valueOf(x0VarC.f219710a));
            arrayList.add(Integer.valueOf(x0VarC.f219711b));
            com.tencent.mm.plugin.sight.base.b bVar = x0VarC.f219721l;
            String str2 = bVar != null ? bVar.f152646q : null;
            if (str2 == null) {
                str2 = "";
            }
            gVar.f303781l = str2;
            String str3 = bVar != null ? bVar.f152647r : null;
            if (str3 == null) {
                str3 = "";
            }
            gVar.f303780k = str3;
            String str4 = bVar != null ? bVar.f152649t : null;
            if (str4 == null) {
                str4 = "";
            }
            gVar.f303782m = str4;
            String str5 = bVar != null ? bVar.f152648s : null;
            if (str5 == null) {
                str5 = "";
            }
            gVar.f303783n = str5;
            gVar.f303790u = bVar != null && bVar.f152653x;
            gVar.f303789t = bVar != null && bVar.f152652w;
            String str6 = bVar != null ? bVar.f152651v : null;
            if (str6 == null) {
                str6 = "";
            }
            gVar.f303784o = str6;
            String str7 = bVar != null ? bVar.f152650u : null;
            if (str7 == null) {
                str7 = "";
            }
            gVar.f303785p = str7;
        } else {
            ((n90.e) ((com.tencent.mm.feature.sight.api.o) n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
            com.tencent.mm.plugin.sight.base.b bVarA = com.tencent.mm.plugin.sight.base.f.f152658a.a(str);
            if (bVarA == null) {
                return;
            }
            gVar.f303774e = bVarA.f152631b;
            gVar.f303773d = bVarA.f152634e;
            gVar.f303776g = bVarA.f152637h;
            gVar.f303777h = bVarA.f152636g;
            gVar.f303786q = bVarA.f152630a;
            ArrayList arrayList2 = gVar.f303771b;
            arrayList2.add(Integer.valueOf(bVarA.f152632c));
            arrayList2.add(Integer.valueOf(bVarA.f152633d));
            String str8 = bVarA.f152646q;
            if (str8 == null) {
                str8 = "";
            }
            gVar.f303781l = str8;
            String str9 = bVarA.f152647r;
            if (str9 == null) {
                str9 = "";
            }
            gVar.f303780k = str9;
            String str10 = bVarA.f152649t;
            if (str10 == null) {
                str10 = "";
            }
            gVar.f303782m = str10;
            String str11 = bVarA.f152648s;
            if (str11 == null) {
                str11 = "";
            }
            gVar.f303783n = str11;
            gVar.f303790u = bVarA.f152653x;
            gVar.f303789t = bVarA.f152652w;
            String str12 = bVarA.f152651v;
            if (str12 == null) {
                str12 = "";
            }
            gVar.f303784o = str12;
            String str13 = bVarA.f152650u;
            if (str13 == null) {
                str13 = "";
            }
            gVar.f303785p = str13;
        }
        if (w6.k(str)) {
            km0.a aVar = new km0.a(str);
            String strB = aVar.b();
            if (strB == null) {
                strB = "";
            }
            gVar.getClass();
            gVar.f303778i = strB;
            MediaFormat mediaFormat = aVar.f291471f;
            String string = mediaFormat != null ? mediaFormat.getString("mime") : null;
            gVar.f303779j = string != null ? string : "";
            aVar.d();
        }
    }
}

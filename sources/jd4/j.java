package jd4;

import android.util.Size;
import com.tencent.mm.autogen.mmdata.rpt.VoipRenderReportStruct;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.voip.ui.s0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import nd4.b0;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;
import yc4.v;

/* loaded from: classes13.dex */
public final class j {
    public long A;
    public int B;
    public int C;
    public int D;
    public long E;
    public long F;
    public long G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f279416J;
    public long K;
    public long L;
    public long M;

    /* renamed from: d, reason: collision with root package name */
    public String f279420d;

    /* renamed from: e, reason: collision with root package name */
    public String f279421e;

    /* renamed from: f, reason: collision with root package name */
    public String f279422f;

    /* renamed from: g, reason: collision with root package name */
    public String f279423g;

    /* renamed from: h, reason: collision with root package name */
    public String f279424h;

    /* renamed from: o, reason: collision with root package name */
    public int f279431o;

    /* renamed from: p, reason: collision with root package name */
    public int f279432p;

    /* renamed from: q, reason: collision with root package name */
    public int f279433q;

    /* renamed from: r, reason: collision with root package name */
    public long f279434r;

    /* renamed from: s, reason: collision with root package name */
    public long f279435s;

    /* renamed from: t, reason: collision with root package name */
    public long f279436t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f279437u;

    /* renamed from: v, reason: collision with root package name */
    public long f279438v;

    /* renamed from: w, reason: collision with root package name */
    public long f279439w;

    /* renamed from: x, reason: collision with root package name */
    public int f279440x;

    /* renamed from: y, reason: collision with root package name */
    public int f279441y;

    /* renamed from: z, reason: collision with root package name */
    public int f279442z;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f279417a = b0.f310384a.a();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f279418b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f279419c = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public final HashSet f279425i = new HashSet();

    /* renamed from: j, reason: collision with root package name */
    public final HashSet f279426j = new HashSet();

    /* renamed from: k, reason: collision with root package name */
    public final HashSet f279427k = new HashSet();

    /* renamed from: l, reason: collision with root package name */
    public final HashSet f279428l = new HashSet();

    /* renamed from: m, reason: collision with root package name */
    public final HashSet f279429m = new HashSet();

    /* renamed from: n, reason: collision with root package name */
    public final HashSet f279430n = new HashSet();

    public final void a() throws JSONException {
        char c16;
        long j16;
        String str;
        Iterator it;
        kd4.b bVar;
        kd4.b bVar2;
        kd4.b bVar3;
        kd4.b bVar4;
        kd4.b bVar5;
        long j17 = v.aa().f269438r;
        long j18 = v.aa().f269437q;
        VoipRenderReportStruct voipRenderReportStruct = new VoipRenderReportStruct();
        lf0.g gVar = new lf0.g();
        String str2 = this.f279424h;
        HashMap map = this.f279418b;
        if (str2 != null && (bVar5 = (kd4.b) map.get(str2)) != null) {
            bVar5.a();
        }
        String str3 = this.f279420d;
        if (str3 != null && (bVar4 = (kd4.b) map.get(str3)) != null) {
            bVar4.a();
        }
        String str4 = this.f279422f;
        if (str4 != null && (bVar3 = (kd4.b) map.get(str4)) != null) {
            bVar3.a();
        }
        String str5 = this.f279421e;
        if (str5 != null && (bVar2 = (kd4.b) map.get(str5)) != null) {
            bVar2.a();
        }
        String str6 = this.f279423g;
        if (str6 != null && (bVar = (kd4.b) map.get(str6)) != null) {
            bVar.a();
        }
        Iterator it5 = this.f279426j.iterator();
        while (true) {
            c16 = '*';
            if (!it5.hasNext()) {
                break;
            }
            Size size = (Size) it5.next();
            kd4.b bVar6 = (kd4.b) map.get("LocalDrawSizeChange_" + size.getWidth() + '*' + size.getHeight());
            if (bVar6 != null) {
                kd4.c cVarC = bVar6.c();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(size.getWidth());
                sb6.append('*');
                sb6.append(size.getHeight());
                gVar.h(sb6.toString(), q(size, cVarC.f288549b, cVarC.f288548a));
            }
        }
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String str7 = ";";
        voipRenderReportStruct.f58911k = voipRenderReportStruct.b("LocalDrawSize", i0.r(string, ",", ";", false), true);
        lf0.g gVar2 = new lf0.g();
        Iterator it6 = this.f279428l.iterator();
        while (it6.hasNext()) {
            Size size2 = (Size) it6.next();
            kd4.b bVar7 = (kd4.b) map.get("RemoteDrawSizeChange_" + size2.getWidth() + c16 + size2.getHeight());
            if (bVar7 != null) {
                kd4.c cVarC2 = bVar7.c();
                StringBuilder sb7 = new StringBuilder();
                it = it6;
                sb7.append(size2.getWidth());
                sb7.append(c16);
                sb7.append(size2.getHeight());
                str = str7;
                gVar2.h(sb7.toString(), q(size2, cVarC2.f288549b, cVarC2.f288548a));
            } else {
                str = str7;
                it = it6;
            }
            it6 = it;
            str7 = str;
            c16 = '*';
        }
        String string2 = gVar2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        voipRenderReportStruct.f58913m = voipRenderReportStruct.b("RemoteDrawSize", i0.r(string2, ",", str7, false), true);
        lf0.g gVar3 = new lf0.g();
        Iterator it7 = this.f279425i.iterator();
        while (it7.hasNext()) {
            Size size3 = (Size) it7.next();
            kd4.b bVar8 = (kd4.b) map.get("LocalTextureSizeChange_" + size3.getWidth() + '*' + size3.getHeight());
            if (bVar8 != null) {
                kd4.c cVarC3 = bVar8.c();
                StringBuilder sb8 = new StringBuilder();
                sb8.append(size3.getWidth());
                sb8.append('*');
                sb8.append(size3.getHeight());
                j16 = j17;
                gVar3.h(sb8.toString(), q(size3, cVarC3.f288549b, cVarC3.f288548a));
            } else {
                j16 = j17;
            }
            j17 = j16;
        }
        long j19 = j17;
        String string3 = gVar3.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        voipRenderReportStruct.f58912l = voipRenderReportStruct.b("LocalTextureSize", i0.r(string3, ",", str7, false), true);
        lf0.g gVar4 = new lf0.g();
        Iterator it8 = this.f279427k.iterator();
        while (it8.hasNext()) {
            Size size4 = (Size) it8.next();
            kd4.b bVar9 = (kd4.b) map.get("RemoteTextureSizeChange_" + size4.getWidth() + '*' + size4.getHeight());
            if (bVar9 != null) {
                kd4.c cVarC4 = bVar9.c();
                StringBuilder sb9 = new StringBuilder();
                sb9.append(size4.getWidth());
                sb9.append('*');
                sb9.append(size4.getHeight());
                gVar4.h(sb9.toString(), q(size4, cVarC4.f288549b, cVarC4.f288548a));
            }
        }
        String string4 = gVar4.toString();
        kotlin.jvm.internal.o.f(string4, "toString(...)");
        voipRenderReportStruct.f58914n = voipRenderReportStruct.b("RemoteTextureSize", i0.r(string4, ",", str7, false), true);
        lf0.g gVar5 = new lf0.g();
        Iterator it9 = this.f279429m.iterator();
        while (it9.hasNext()) {
            int iIntValue = ((Number) it9.next()).intValue();
            kd4.b bVar10 = (kd4.b) map.get("DrawLocalRotateChange" + iIntValue);
            if (bVar10 != null) {
                kd4.c cVarC5 = bVar10.c();
                gVar5.h(String.valueOf(iIntValue), r(iIntValue, cVarC5.f288549b, cVarC5.f288548a));
            }
        }
        String string5 = gVar5.toString();
        kotlin.jvm.internal.o.f(string5, "toString(...)");
        voipRenderReportStruct.f58915o = voipRenderReportStruct.b("LocalRotate", i0.r(string5, ",", str7, false), true);
        lf0.g gVar6 = new lf0.g();
        Iterator it10 = this.f279430n.iterator();
        while (it10.hasNext()) {
            int iIntValue2 = ((Number) it10.next()).intValue();
            kd4.b bVar11 = (kd4.b) map.get("DrawRemoteRotateChange" + iIntValue2);
            if (bVar11 != null) {
                kd4.c cVarC6 = bVar11.c();
                gVar6.h(String.valueOf(iIntValue2), r(iIntValue2, cVarC6.f288549b, cVarC6.f288548a));
            }
        }
        String string6 = gVar6.toString();
        kotlin.jvm.internal.o.f(string6, "toString(...)");
        voipRenderReportStruct.f58916p = voipRenderReportStruct.b("RemoteRotate", i0.r(string6, ",", str7, false), true);
        kd4.b bVar12 = (kd4.b) map.get("DecodeChangeSoft");
        if (bVar12 != null) {
            bVar12.a();
        }
        kd4.b bVar13 = (kd4.b) map.get("DecodeChangeSoft");
        if (bVar13 != null) {
            kd4.c cVarC7 = bVar13.c();
            voipRenderReportStruct.f58909i = cVarC7.f288548a;
            voipRenderReportStruct.f58910j = (int) cVarC7.f288549b;
        }
        kd4.b bVar14 = (kd4.b) map.get("DecodeChangeHard");
        if (bVar14 != null) {
            bVar14.a();
        }
        kd4.b bVar15 = (kd4.b) map.get("DecodeChangeHard");
        if (bVar15 != null) {
            kd4.c cVarC8 = bVar15.c();
            voipRenderReportStruct.f58906f = cVarC8.f288548a;
            voipRenderReportStruct.f58908h = (int) cVarC8.f288549b;
        }
        HashMap map2 = this.f279419c;
        kd4.b bVar16 = (kd4.b) map2.get("LocalSourceTimeoutNoFrame");
        if (bVar16 != null) {
            kd4.c cVarC9 = bVar16.c();
            voipRenderReportStruct.f58917q = cVarC9.f288548a;
            voipRenderReportStruct.f58918r = (int) cVarC9.f288549b;
        }
        kd4.b bVar17 = (kd4.b) map2.get("RemoteSourceTimeoutNoFrame");
        if (bVar17 != null) {
            kd4.c cVarC10 = bVar17.c();
            voipRenderReportStruct.f58921u = cVarC10.f288548a;
            voipRenderReportStruct.f58922v = (int) cVarC10.f288549b;
        }
        kd4.b bVar18 = (kd4.b) map2.get("LocalOnScreenTimeoutNoFrame");
        if (bVar18 != null) {
            kd4.c cVarC11 = bVar18.c();
            voipRenderReportStruct.f58919s = cVarC11.f288548a;
            voipRenderReportStruct.f58920t = (int) cVarC11.f288549b;
        }
        kd4.b bVar19 = (kd4.b) map2.get("RemoteOnScreenTimeoutNoFrame");
        if (bVar19 != null) {
            kd4.c cVarC12 = bVar19.c();
            voipRenderReportStruct.f58923w = cVarC12.f288548a;
            voipRenderReportStruct.f58924x = (int) cVarC12.f288549b;
        }
        kd4.b bVar20 = (kd4.b) map2.get("LocalTextureError");
        if (bVar20 != null) {
            bVar20.a();
        }
        kd4.b bVar21 = (kd4.b) map2.get("LocalTextureError");
        if (bVar21 != null) {
            kd4.c cVarC13 = bVar21.c();
            voipRenderReportStruct.f58925y = cVarC13.f288548a;
            voipRenderReportStruct.f58926z = (int) cVarC13.f288549b;
        }
        kd4.b bVar22 = (kd4.b) map2.get("LocalDrawError");
        if (bVar22 != null) {
            bVar22.a();
        }
        kd4.b bVar23 = (kd4.b) map2.get("LocalDrawError");
        if (bVar23 != null) {
            kd4.c cVarC14 = bVar23.c();
            voipRenderReportStruct.A = cVarC14.f288548a;
            voipRenderReportStruct.B = (int) cVarC14.f288549b;
        }
        kd4.b bVar24 = (kd4.b) map2.get("RemoteTextureError");
        if (bVar24 != null) {
            bVar24.a();
        }
        kd4.b bVar25 = (kd4.b) map2.get("RemoteTextureError");
        if (bVar25 != null) {
            kd4.c cVarC15 = bVar25.c();
            voipRenderReportStruct.C = cVarC15.f288548a;
            voipRenderReportStruct.D = (int) cVarC15.f288549b;
        }
        kd4.b bVar26 = (kd4.b) map2.get("RemoteDrawError");
        if (bVar26 != null) {
            bVar26.a();
        }
        kd4.b bVar27 = (kd4.b) map2.get("RemoteDrawError");
        if (bVar27 != null) {
            kd4.c cVarC16 = bVar27.c();
            voipRenderReportStruct.E = cVarC16.f288548a;
            voipRenderReportStruct.F = (int) cVarC16.f288549b;
        }
        long jCurrentTimeMillis = j18 == 0 ? 0L : System.currentTimeMillis() - j18;
        long jCurrentTimeMillis2 = j19 == 0 ? 0L : System.currentTimeMillis() - j19;
        lf0.g gVar7 = new lf0.g();
        gVar7.o("total", this.f279442z);
        gVar7.o("less", this.f279440x);
        gVar7.o("serious", this.f279441y);
        long j26 = jCurrentTimeMillis2;
        gVar7.p("lessTotal", this.f279438v);
        gVar7.p("lessSerious", this.f279439w);
        gVar7.p("totalTime", jCurrentTimeMillis);
        String string7 = gVar7.toString();
        kotlin.jvm.internal.o.f(string7, "toString(...)");
        voipRenderReportStruct.G = voipRenderReportStruct.b("LocalFrameInfo", i0.r(string7, ",", str7, false), true);
        lf0.g gVar8 = new lf0.g();
        gVar8.o("count", this.f279433q);
        gVar8.o("less", this.f279431o);
        gVar8.o("serious", this.f279432p);
        long j27 = jCurrentTimeMillis;
        gVar8.p("lessTotal", this.f279434r);
        gVar8.p("lessSerious", this.f279435s);
        gVar8.p("totalTime", j26);
        String string8 = gVar8.toString();
        kotlin.jvm.internal.o.f(string8, "toString(...)");
        voipRenderReportStruct.H = voipRenderReportStruct.b("RemoteFrameInfo", i0.r(string8, ",", str7, false), true);
        lf0.g gVar9 = new lf0.g();
        gVar9.o("total", this.D);
        gVar9.o("less", this.B);
        gVar9.o("serious", this.C);
        gVar9.p("lessTotal", this.E);
        gVar9.p("lessSerious", this.F);
        gVar9.p("totalTime", j26);
        String string9 = gVar9.toString();
        kotlin.jvm.internal.o.f(string9, "toString(...)");
        voipRenderReportStruct.I = voipRenderReportStruct.b("DecodeFrameInfo", i0.r(string9, ",", str7, false), true);
        lf0.g gVar10 = new lf0.g();
        gVar10.o("total", this.f279416J);
        gVar10.o("less", this.H);
        gVar10.o("serious", this.I);
        gVar10.p("lessTotal", this.K);
        gVar10.p("lessSerious", this.L);
        gVar10.p("totalTime", j26);
        String string10 = gVar10.toString();
        kotlin.jvm.internal.o.f(string10, "toString(...)");
        voipRenderReportStruct.f58903J = voipRenderReportStruct.b("EncodeFrameInfo", i0.r(string10, ",", str7, false), true);
        voipRenderReportStruct.f58907g = this.f279417a ? 0L : 1L;
        voipRenderReportStruct.f58904d = j27;
        voipRenderReportStruct.f58905e = Math.max(100 - (map2.size() * 20), 0);
        voipRenderReportStruct.k();
        s0 s0Var = s0.f166940a;
        m2.j("MicroMsg.VoipAutomatedTestSetupShell", "reportRender", null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("localSourceNoFrameTimes", voipRenderReportStruct.f58917q);
        jSONObject.put("localSourceNoFrameTotalTime", voipRenderReportStruct.f58918r);
        jSONObject.put("localOnScreenNoFrameTimes", voipRenderReportStruct.f58919s);
        jSONObject.put("localOnScreenNoFrameTotalTime", voipRenderReportStruct.f58920t);
        jSONObject.put("remoteOnScreenNoFrameTimes", voipRenderReportStruct.f58923w);
        jSONObject.put("remoteOnScreenNoFrameTotalTime", voipRenderReportStruct.f58924x);
        jSONObject.put("remoteSourceNoFrameTimes", voipRenderReportStruct.f58921u);
        jSONObject.put("remoteSourceNoFrameTotalTime", voipRenderReportStruct.f58922v);
        s0.f166942c = jSONObject;
        s0Var.a();
    }

    public final String b() {
        lf0.g gVar = new lf0.g();
        kd4.b bVar = (kd4.b) this.f279419c.get("EncoderSourceTimeoutNotFrame");
        if (bVar != null) {
            kd4.c cVarC = bVar.c();
            gVar.o("times", cVarC.f288548a);
            gVar.p("total", cVarC.f288549b);
        }
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    public final String c() {
        HashMap map;
        lf0.g gVar = new lf0.g();
        Iterator it = this.f279425i.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.f279418b;
            if (!zHasNext) {
                break;
            }
            Size size = (Size) it.next();
            kd4.b bVar = (kd4.b) map.get("LocalTextureSizeChange_" + size.getWidth() + '*' + size.getHeight());
            if (bVar != null) {
                kd4.c cVarC = bVar.c();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(size.getWidth());
                sb6.append('*');
                sb6.append(size.getHeight());
                gVar.h(sb6.toString(), q(size, cVarC.f288549b, cVarC.f288548a));
            }
        }
        lf0.g gVar2 = new lf0.g();
        for (Size size2 : this.f279426j) {
            kd4.b bVar2 = (kd4.b) map.get("LocalDrawSizeChange_" + size2.getWidth() + '*' + size2.getHeight());
            if (bVar2 != null) {
                kd4.c cVarC2 = bVar2.c();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(size2.getWidth());
                sb7.append('*');
                sb7.append(size2.getHeight());
                gVar2.h(sb7.toString(), q(size2, cVarC2.f288549b, cVarC2.f288548a));
            }
        }
        lf0.g gVar3 = new lf0.g();
        Iterator it5 = this.f279429m.iterator();
        while (it5.hasNext()) {
            int iIntValue = ((Number) it5.next()).intValue();
            kd4.b bVar3 = (kd4.b) map.get("DrawLocalRotateChange" + iIntValue);
            if (bVar3 != null) {
                kd4.c cVarC3 = bVar3.c();
                gVar3.h(String.valueOf(iIntValue), r(iIntValue, cVarC3.f288549b, cVarC3.f288548a));
            }
        }
        lf0.g gVar4 = new lf0.g();
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        gVar4.h("textureSize", i0.r(string, ",", ";", false));
        String string2 = gVar2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        gVar4.h("drawSize", i0.r(string2, ",", ";", false));
        String string3 = gVar3.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        gVar4.h(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, i0.r(string3, ",", ";", false));
        String string4 = gVar4.toString();
        kotlin.jvm.internal.o.f(string4, "toString(...)");
        return i0.r(string4, ",", ";", false);
    }

    public final String d() {
        lf0.g gVar = new lf0.g();
        HashMap map = this.f279419c;
        kd4.b bVar = (kd4.b) map.get("LocalSourceTimeoutNoFrame");
        if (bVar != null) {
            kd4.c cVarC = bVar.c();
            gVar.o("times", cVarC.f288548a);
            gVar.p("total", cVarC.f288549b);
        }
        lf0.g gVar2 = new lf0.g();
        kd4.b bVar2 = (kd4.b) map.get("LocalOnScreenTimeoutNoFrame");
        if (bVar2 != null) {
            kd4.c cVarC2 = bVar2.c();
            gVar2.o("times", cVarC2.f288548a);
            gVar2.p("total", cVarC2.f288549b);
        }
        lf0.g gVar3 = new lf0.g();
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        gVar3.h(oa.b.SOURCE, i0.r(string, ",", ";", false));
        String string2 = gVar2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        gVar3.h("screen", i0.r(string2, ",", ";", false));
        String string3 = gVar3.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        return i0.r(string3, ",", ";", false);
    }

    public final String e() {
        lf0.g gVar = new lf0.g();
        HashMap map = this.f279419c;
        kd4.b bVar = (kd4.b) map.get("LocalTextureError");
        if (bVar != null) {
            kd4.c cVarC = bVar.c();
            gVar.o("times", cVarC.f288548a);
            gVar.p("total", cVarC.f288549b);
        }
        lf0.g gVar2 = new lf0.g();
        kd4.b bVar2 = (kd4.b) map.get("LocalDrawError");
        if (bVar2 != null) {
            kd4.c cVarC2 = bVar2.c();
            gVar2.o("times", cVarC2.f288548a);
            gVar2.p("total", cVarC2.f288549b);
        }
        lf0.g gVar3 = new lf0.g();
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        gVar3.h("texture", i0.r(string, ",", ";", false));
        String string2 = gVar2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        gVar3.h("draw", i0.r(string2, ",", ";", false));
        String string3 = gVar3.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        return i0.r(string3, ",", ";", false);
    }

    public final String f() {
        HashMap map;
        lf0.g gVar = new lf0.g();
        Iterator it = this.f279427k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.f279418b;
            if (!zHasNext) {
                break;
            }
            Size size = (Size) it.next();
            kd4.b bVar = (kd4.b) map.get("RemoteTextureSizeChange_" + size.getWidth() + '*' + size.getHeight());
            if (bVar != null) {
                kd4.c cVarC = bVar.c();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(size.getWidth());
                sb6.append('*');
                sb6.append(size.getHeight());
                gVar.h(sb6.toString(), q(size, cVarC.f288549b, cVarC.f288548a));
            }
        }
        lf0.g gVar2 = new lf0.g();
        for (Size size2 : this.f279428l) {
            kd4.b bVar2 = (kd4.b) map.get("RemoteDrawSizeChange_" + size2.getWidth() + '*' + size2.getHeight());
            if (bVar2 != null) {
                kd4.c cVarC2 = bVar2.c();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(size2.getWidth());
                sb7.append('*');
                sb7.append(size2.getHeight());
                gVar2.h(sb7.toString(), q(size2, cVarC2.f288549b, cVarC2.f288548a));
            }
        }
        lf0.g gVar3 = new lf0.g();
        Iterator it5 = this.f279430n.iterator();
        while (it5.hasNext()) {
            int iIntValue = ((Number) it5.next()).intValue();
            kd4.b bVar3 = (kd4.b) map.get("DrawRemoteRotateChange" + iIntValue);
            if (bVar3 != null) {
                kd4.c cVarC3 = bVar3.c();
                gVar3.h(String.valueOf(iIntValue), r(iIntValue, cVarC3.f288549b, cVarC3.f288548a));
            }
        }
        lf0.g gVar4 = new lf0.g();
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        gVar4.h("textureSize", i0.r(string, ",", ";", false));
        String string2 = gVar2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        gVar4.h("drawSize", i0.r(string2, ",", ";", false));
        String string3 = gVar3.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        gVar4.h(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, i0.r(string3, ",", ";", false));
        String string4 = gVar4.toString();
        kotlin.jvm.internal.o.f(string4, "toString(...)");
        return i0.r(string4, ",", ";", false);
    }

    public final String g() {
        lf0.g gVar = new lf0.g();
        HashMap map = this.f279419c;
        kd4.b bVar = (kd4.b) map.get("RemoteSourceTimeoutNoFrame");
        if (bVar != null) {
            kd4.c cVarC = bVar.c();
            gVar.o("times", cVarC.f288548a);
            gVar.p("total", cVarC.f288549b);
        }
        lf0.g gVar2 = new lf0.g();
        kd4.b bVar2 = (kd4.b) map.get("RemoteOnScreenTimeoutNoFrame");
        if (bVar2 != null) {
            kd4.c cVarC2 = bVar2.c();
            gVar2.o("times", cVarC2.f288548a);
            gVar2.p("total", cVarC2.f288549b);
        }
        lf0.g gVar3 = new lf0.g();
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        gVar3.h(oa.b.SOURCE, i0.r(string, ",", ";", false));
        String string2 = gVar2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        gVar3.h("screen", i0.r(string2, ",", ";", false));
        String string3 = gVar3.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        return i0.r(string3, ",", ";", false);
    }

    public final String h() {
        lf0.g gVar = new lf0.g();
        HashMap map = this.f279419c;
        kd4.b bVar = (kd4.b) map.get("RemoteTextureError");
        if (bVar != null) {
            kd4.c cVarC = bVar.c();
            gVar.o("times", cVarC.f288548a);
            gVar.p("total", cVarC.f288549b);
        }
        lf0.g gVar2 = new lf0.g();
        kd4.b bVar2 = (kd4.b) map.get("RemoteDrawError");
        if (bVar2 != null) {
            kd4.c cVarC2 = bVar2.c();
            gVar2.o("times", cVarC2.f288548a);
            gVar2.p("total", cVarC2.f288549b);
        }
        lf0.g gVar3 = new lf0.g();
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        gVar3.h("texture", i0.r(string, ",", ";", false));
        String string2 = gVar2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        gVar3.h("draw", i0.r(string2, ",", ";", false));
        String string3 = gVar3.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        return i0.r(string3, ",", ";", false);
    }

    public final String i() {
        lf0.g gVar = new lf0.g();
        HashMap map = this.f279418b;
        kd4.b bVar = (kd4.b) map.get("DecodeChangeHard");
        gVar.h("decodeHard", bVar != null ? Long.valueOf(bVar.c().f288549b) : null);
        kd4.b bVar2 = (kd4.b) map.get("DecodeChangeSoft");
        gVar.h("decodeSoft", bVar2 != null ? Long.valueOf(bVar2.c().f288549b) : null);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    public final void j(boolean z16) {
        boolean z17 = false;
        if (z16) {
            if (this.A == 0) {
                boolean z18 = x8.f182599a;
                this.A = System.currentTimeMillis();
            }
            long j16 = this.A;
            boolean z19 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis() - j16;
            if (201 <= jCurrentTimeMillis && jCurrentTimeMillis < 500) {
                z17 = true;
            }
            if (z17) {
                this.f279440x++;
                this.f279438v += jCurrentTimeMillis;
            } else if (jCurrentTimeMillis > 500) {
                this.f279441y++;
                this.f279439w += jCurrentTimeMillis;
            }
            this.f279442z++;
            this.A = System.currentTimeMillis();
            return;
        }
        if (this.f279437u) {
            return;
        }
        if (this.f279436t == 0) {
            boolean z26 = x8.f182599a;
            this.f279436t = System.currentTimeMillis();
        }
        long j17 = this.f279436t;
        boolean z27 = x8.f182599a;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j17;
        if (201 <= jCurrentTimeMillis2 && jCurrentTimeMillis2 < 500) {
            z17 = true;
        }
        if (z17) {
            this.f279431o++;
            this.f279434r += jCurrentTimeMillis2;
        } else if (jCurrentTimeMillis2 > 500) {
            this.f279432p++;
            this.f279435s += jCurrentTimeMillis2;
        }
        this.f279433q++;
        this.f279436t = System.currentTimeMillis();
    }

    public final void k(Size size, boolean z16) {
        String str;
        kotlin.jvm.internal.o.g(size, "size");
        m2.j("MicroMsg.VoIPRenderReport", "isLocal : " + z16 + "onRenderSizeChanged " + size.getWidth() + '*' + size.getHeight(), null);
        if (size.getWidth() * size.getHeight() <= 1) {
            m2.j("MicroMsg.VoIPRenderReport", "isLocal : " + z16 + "onDrawSizeError", null);
            long j16 = v.aa().f269437q;
            String str2 = z16 ? "LocalDrawError" : "RemoteDrawError";
            HashMap map = this.f279419c;
            kd4.b bVar = (kd4.b) map.get(str2);
            if (bVar == null) {
                bVar = new kd4.b();
            }
            boolean z17 = x8.f182599a;
            bVar.d(System.currentTimeMillis() - j16);
            bVar.f288537a = str2;
            map.put(str2, bVar);
        }
        if (z16) {
            this.f279426j.add(size);
        } else {
            this.f279428l.add(size);
        }
        long j17 = v.aa().f269437q;
        if (z16) {
            str = "LocalDrawSizeChange_" + size.getWidth() + '*' + size.getHeight();
        } else {
            str = "RemoteDrawSizeChange_" + size.getWidth() + '*' + size.getHeight();
        }
        String str3 = z16 ? this.f279422f : this.f279423g;
        HashMap map2 = this.f279418b;
        kd4.b bVar2 = (kd4.b) map2.get(str);
        if (bVar2 == null) {
            bVar2 = new kd4.b();
        }
        kd4.b bVar3 = (kd4.b) map2.get(str3);
        if (bVar3 != null) {
            bVar3.b();
            map2.put(str, bVar3);
        }
        boolean z18 = x8.f182599a;
        bVar2.d(System.currentTimeMillis() - j17);
        bVar2.f(str);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(size.getWidth());
        sb6.append('*');
        sb6.append(size.getHeight());
        bVar2.g(sb6.toString());
        map2.put(str, bVar2);
        if (z16) {
            this.f279422f = str;
        } else {
            this.f279423g = str;
        }
    }

    public final void l(Size size, boolean z16) {
        String str;
        kotlin.jvm.internal.o.g(size, "size");
        m2.j("MicroMsg.VoIPRenderReport", "isLocal : " + z16 + "onTextureSizeChanged " + size.getWidth() + '*' + size.getHeight(), null);
        if (size.getWidth() * size.getHeight() <= 1) {
            m2.j("MicroMsg.VoIPRenderReport", "isLocal : " + z16 + "onTextureSizeError", null);
            long j16 = v.aa().f269437q;
            String str2 = z16 ? "LocalTextureError" : "RemoteTextureError";
            HashMap map = this.f279419c;
            kd4.b bVar = (kd4.b) map.get(str2);
            if (bVar == null) {
                bVar = new kd4.b();
            }
            boolean z17 = x8.f182599a;
            bVar.d(System.currentTimeMillis() - j16);
            bVar.f288537a = str2;
            map.put(str2, bVar);
        }
        if (z16) {
            this.f279425i.add(size);
        } else {
            this.f279427k.add(size);
        }
        long j17 = v.aa().f269437q;
        if (z16) {
            str = "LocalTextureSizeChange_" + size.getWidth() + '*' + size.getHeight();
        } else {
            str = "RemoteTextureSizeChange_" + size.getWidth() + '*' + size.getHeight();
        }
        String str3 = z16 ? this.f279420d : this.f279421e;
        HashMap map2 = this.f279418b;
        kd4.b bVar2 = (kd4.b) map2.get(str);
        if (bVar2 == null) {
            bVar2 = new kd4.b();
        }
        kd4.b bVar3 = (kd4.b) map2.get(str3);
        if (bVar3 != null) {
            bVar3.b();
        }
        boolean z18 = x8.f182599a;
        bVar2.d(System.currentTimeMillis() - j17);
        bVar2.f(str);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(size.getWidth());
        sb6.append('*');
        sb6.append(size.getHeight());
        bVar2.g(sb6.toString());
        map2.put(str, bVar2);
        if (z16) {
            this.f279420d = str;
        } else {
            this.f279421e = str;
        }
    }

    public final void m(boolean z16, long j16) {
        m2.j("MicroMsg.VoIPRenderReport", "isLocal : " + z16 + "timeOutOnScreenNoFrameResume", null);
        String str = z16 ? "LocalOnScreenTimeoutNoFrame" : "RemoteOnScreenTimeoutNoFrame";
        HashMap map = this.f279419c;
        kd4.b bVar = (kd4.b) map.get(str);
        if (bVar == null) {
            return;
        }
        bVar.e(j16);
        bVar.f288540d += j16;
        bVar.f288538b++;
        map.put(str, bVar);
    }

    public final void n(boolean z16) {
        m2.j("MicroMsg.VoIPRenderReport", "isLocal : " + z16 + "timeoutOffScreenNoFrame", null);
        long j16 = v.aa().f269437q;
        String str = z16 ? "LocalSourceTimeoutNoFrame" : "RemoteSourceTimeoutNoFrame";
        HashMap map = this.f279419c;
        kd4.b bVar = (kd4.b) map.get(str);
        if (bVar == null) {
            bVar = new kd4.b();
        }
        boolean z17 = x8.f182599a;
        bVar.d(System.currentTimeMillis() - j16);
        bVar.f288537a = str;
        map.put(str, bVar);
    }

    public final void o(boolean z16, long j16) {
        m2.j("MicroMsg.VoIPRenderReport", "isLocal : " + z16 + "timeoutOffScreenNoFrameResume", null);
        String str = z16 ? "LocalSourceTimeoutNoFrame" : "RemoteSourceTimeoutNoFrame";
        HashMap map = this.f279419c;
        kd4.b bVar = (kd4.b) map.get(str);
        if (bVar == null) {
            return;
        }
        bVar.e(j16);
        bVar.f288540d += j16;
        bVar.f288538b++;
        map.put(str, bVar);
    }

    public final void p(boolean z16) {
        m2.j("MicroMsg.VoIPRenderReport", "isLocal : " + z16 + "timeoutOnScreenNoFrame", null);
        long j16 = v.aa().f269437q;
        String str = z16 ? "LocalOnScreenTimeoutNoFrame" : "RemoteOnScreenTimeoutNoFrame";
        HashMap map = this.f279419c;
        kd4.b bVar = (kd4.b) map.get(str);
        if (bVar == null) {
            bVar = new kd4.b();
        }
        boolean z17 = x8.f182599a;
        bVar.d(System.currentTimeMillis() - j16);
        bVar.f288537a = str;
        map.put(str, bVar);
    }

    public final String q(Size size, long j16, int i16) {
        lf0.g gVar = new lf0.g();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(size.getWidth());
        sb6.append('*');
        sb6.append(size.getHeight());
        gVar.h("size", sb6.toString());
        gVar.p("totalTime", j16);
        gVar.o("times", i16);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    public final String r(int i16, long j16, int i17) {
        lf0.g gVar = new lf0.g();
        gVar.o(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, i16);
        gVar.p("totalTime", j16);
        gVar.o("times", i17);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }
}

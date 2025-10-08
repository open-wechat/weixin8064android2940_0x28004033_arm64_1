package vd4;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.autogen.mmdata.rpt.VoipCameraModularReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.VoipEncoderReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.VoipOpReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.VoipSettingReportStruct;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f381053d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(p1 p1Var) {
        super(0);
        this.f381053d = p1Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        long jCurrentTimeMillis;
        p1 p1Var;
        String str;
        long j16;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        long j17;
        long jCurrentTimeMillis2;
        p1 p1Var2;
        Object obj;
        jd4.n nVar;
        Integer numValueOf;
        String str8;
        String str9;
        Long lValueOf;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        String str10;
        Object obj7;
        Object obj8;
        Object obj9;
        String str11;
        String str12;
        Long lValueOf2;
        String str13;
        kd4.b bVar;
        long j18;
        long j19;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Long lValueOf3;
        Object obj17;
        Long lValueOf4;
        p1 p1Var3 = this.f381053d;
        pd4.a aVar = p1Var3.f381089c;
        if (aVar != null) {
            try {
                ((rd4.a) aVar).e();
            } catch (Exception e16) {
                e16.toString();
            }
            p1Var3.f381089c = null;
        }
        if (p1Var3.D) {
            p1Var3.D = false;
            jd4.j jVar = id4.c.f269444d;
            if (jVar != null) {
                long j26 = p1Var3.I;
                boolean z16 = x8.f182599a;
                jVar.o(true, System.currentTimeMillis() - j26);
            }
        }
        p1Var3.I = 0L;
        jd4.n nVar2 = new jd4.n();
        id4.c.f269447g = nVar2;
        nVar2.f279460a = wk5.i0.r(String.valueOf(yc4.v.aa().f269433m), ",", ";", false);
        long j27 = yc4.v.aa().f269438r;
        if (j27 != 0) {
            boolean z17 = x8.f182599a;
            jCurrentTimeMillis = System.currentTimeMillis() - j27;
        } else {
            jCurrentTimeMillis = 0;
        }
        jd4.c cVar = id4.c.f269441a;
        if (cVar != null) {
            HashMap map = cVar.f279369b;
            kd4.b bVar2 = (kd4.b) map.get(cVar.f279374g);
            if (bVar2 != null) {
                bVar2.a();
            }
            kd4.b bVar3 = (kd4.b) map.get(cVar.f279373f);
            if (bVar3 != null) {
                bVar3.a();
            }
            kd4.b bVar4 = (kd4.b) map.get(cVar.f279372e);
            if (bVar4 != null) {
                bVar4.a();
            }
            boolean z18 = cVar.f279371d;
            VoipCameraModularReportStruct voipCameraModularReportStruct = new VoipCameraModularReportStruct();
            voipCameraModularReportStruct.f58794i = z18 ? 1L : 0L;
            jd4.a aVar2 = cVar.f279368a;
            voipCameraModularReportStruct.f58798m = voipCameraModularReportStruct.b("CameraSdk", String.valueOf(aVar2 != null ? Integer.valueOf(aVar2.f279366d) : null), true);
            HashMap map2 = cVar.f279370c;
            if (map2.get("InitCameraError") != null) {
                str = "CameraSdk";
                j18 = 1;
            } else {
                str = "CameraSdk";
                j18 = 0;
            }
            voipCameraModularReportStruct.f58791f = j18;
            kd4.b bVar5 = (kd4.b) map2.get("PreviewSizeError");
            if (bVar5 != null) {
                voipCameraModularReportStruct.f58797l = voipCameraModularReportStruct.b("PreviewSizeError", bVar5.f288543g, true);
            }
            if (map2.get("SwitchPreviewError") != null) {
                p1Var = p1Var3;
                j19 = 1;
            } else {
                p1Var = p1Var3;
                j19 = 0;
            }
            voipCameraModularReportStruct.f58796k = j19;
            voipCameraModularReportStruct.f58789d = Math.max(100 - (map2.size() * 20), 0);
            voipCameraModularReportStruct.f58806u = cVar.f279376i;
            voipCameraModularReportStruct.f58792g = map2.get("StartPreviewError") != null ? 1L : 0L;
            j16 = jCurrentTimeMillis;
            voipCameraModularReportStruct.f58793h = map2.get("StopPreviewError") != null ? 1L : 0L;
            voipCameraModularReportStruct.f58795j = map2.get("SwitchCameraError") != null ? 1L : 0L;
            voipCameraModularReportStruct.f58808w = cVar.f279377j;
            voipCameraModularReportStruct.f58807v = cVar.f279378k;
            kd4.b bVar6 = (kd4.b) map.get("SwitchCamera_1");
            int i16 = bVar6 != null ? bVar6.c().f288548a : 0;
            kd4.b bVar7 = (kd4.b) map.get("SwitchCamera_0");
            voipCameraModularReportStruct.f58799n = i16 + (bVar7 != null ? bVar7.c().f288548a : 0);
            kd4.b bVar8 = (kd4.b) map.get("SwitchPreview");
            voipCameraModularReportStruct.f58800o = bVar8 != null ? bVar8.c().f288548a : 0;
            kd4.b bVar9 = (kd4.b) map.get("CameraPreviewSizeChanged_640*480");
            if (bVar9 != null) {
                obj10 = "CameraPreviewSizeChanged_640*480";
                kd4.c cVarC = bVar9.c();
                obj11 = "StartPreviewError";
                voipCameraModularReportStruct.f58803r = cVarC.f288549b;
            } else {
                obj10 = "CameraPreviewSizeChanged_640*480";
                obj11 = "StartPreviewError";
            }
            kd4.b bVar10 = (kd4.b) map.get("CameraPreviewSizeChanged_1280*720");
            if (bVar10 != null) {
                obj12 = "CameraPreviewSizeChanged_1280*720";
                voipCameraModularReportStruct.f58804s = bVar10.c().f288549b;
            } else {
                obj12 = "CameraPreviewSizeChanged_1280*720";
            }
            kd4.b bVar11 = (kd4.b) map.get("CameraPreviewSizeChanged_1920*1080");
            if (bVar11 != null) {
                obj13 = "CameraPreviewSizeChanged_1920*1080";
                voipCameraModularReportStruct.f58805t = bVar11.c().f288549b;
            } else {
                obj13 = "CameraPreviewSizeChanged_1920*1080";
            }
            voipCameraModularReportStruct.f58801p = 0L;
            voipCameraModularReportStruct.f58802q = 0L;
            voipCameraModularReportStruct.f58790e = System.currentTimeMillis() - yc4.v.aa().f269437q;
            voipCameraModularReportStruct.f58809x = cVar.f279379l;
            voipCameraModularReportStruct.k();
            jd4.n nVar3 = id4.c.f269447g;
            if (nVar3 == null) {
                obj14 = "SwitchCameraError";
                obj15 = obj10;
            } else {
                lf0.g gVar = new lf0.g();
                obj14 = "SwitchCameraError";
                gVar.o("rating", Math.max(100 - (map2.size() * 20), 0));
                String string = gVar.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                obj15 = obj10;
                nVar3.f279461b = wk5.i0.r(string, ",", ";", false);
            }
            jd4.n nVar4 = id4.c.f269447g;
            if (nVar4 == null) {
                str2 = "rating";
            } else {
                kd4.b bVar12 = (kd4.b) map.get("SwitchCamera_1");
                int i17 = bVar12 != null ? bVar12.c().f288548a : 0;
                kd4.b bVar13 = (kd4.b) map.get("SwitchCamera_0");
                int i18 = bVar13 != null ? bVar13.c().f288548a : 0;
                int i19 = i17 + i18;
                kd4.b bVar14 = (kd4.b) map.get("SwitchPreview");
                int i26 = bVar14 != null ? bVar14.c().f288548a : 0;
                lf0.g gVar2 = new lf0.g();
                str2 = "rating";
                gVar2.o("switchIDTimes", i19);
                gVar2.o("switchFrontTimes", i17);
                gVar2.o("switchBackTimes", i18);
                gVar2.o("switchPreviewTimes", i26);
                String string2 = gVar2.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                nVar4.f279462c = wk5.i0.r(string2, ",", ";", false);
            }
            if (id4.c.f269447g != null) {
                kd4.b bVar15 = (kd4.b) map.get(obj15);
                if (bVar15 != null) {
                    lValueOf3 = Long.valueOf(bVar15.c().f288549b);
                    obj16 = obj12;
                } else {
                    obj16 = obj12;
                    lValueOf3 = null;
                }
                kd4.b bVar16 = (kd4.b) map.get(obj16);
                if (bVar16 != null) {
                    lValueOf4 = Long.valueOf(bVar16.c().f288549b);
                    obj17 = obj13;
                } else {
                    obj17 = obj13;
                    lValueOf4 = null;
                }
                kd4.b bVar17 = (kd4.b) map.get(obj17);
                Long lValueOf5 = bVar17 != null ? Long.valueOf(bVar17.c().f288549b) : null;
                lf0.g gVar3 = new lf0.g();
                gVar3.p("totalFrontIdTime", 0L);
                gVar3.p("totalBackIdTime", 0L);
                gVar3.h("total480PTime", lValueOf3);
                gVar3.h("total720PTime", lValueOf4);
                gVar3.h("total1080PTime", lValueOf5);
                String string3 = gVar3.toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                wk5.i0.r(string3, ",", ";", false);
            }
            if (id4.c.f269447g != null) {
                lf0.g gVar4 = new lf0.g();
                gVar4.p("switchCost", cVar.f279377j);
                gVar4.p("switchPreview720Cost", 0L);
                gVar4.p("startPreviewCost", cVar.f279379l);
                gVar4.p("switchPreview1080Cost", 0L);
                String string4 = gVar4.toString();
                kotlin.jvm.internal.o.f(string4, "toString(...)");
                wk5.i0.r(string4, ",", ";", false);
            }
            jd4.n nVar5 = id4.c.f269447g;
            if (nVar5 != null) {
                lf0.g gVar5 = new lf0.g();
                gVar5.o(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, map2.get("InitCameraError") != null ? 1 : 0);
                gVar5.o("startPreview", map2.get(obj11) != null ? 1 : 0);
                gVar5.o("stopPreview", map2.get("StopPreviewError") != null ? 1 : 0);
                gVar5.o("switchCamera", map2.get(obj14) != null ? 1 : 0);
                gVar5.o("switchPreview", map2.get("SwitchPreviewError") != null ? 1 : 0);
                kd4.b bVar18 = (kd4.b) map2.get("PreviewSizeError");
                gVar5.h("previewSize", bVar18 != null ? bVar18.f288543g : null);
                gVar5.r("leak", cVar.f279371d);
                String string5 = gVar5.toString();
                kotlin.jvm.internal.o.f(string5, "toString(...)");
                nVar5.f279463d = wk5.i0.r(string5, ",", ";", false);
            }
            id4.c.f269441a = null;
        } else {
            p1Var = p1Var3;
            str = "CameraSdk";
            j16 = jCurrentTimeMillis;
            str2 = "rating";
        }
        jd4.d dVar = id4.c.f269445e;
        if (dVar != null) {
            HashMap map3 = dVar.f279380a;
            kd4.b bVar19 = (kd4.b) map3.get(dVar.f279382c);
            if (bVar19 != null) {
                bVar19.a();
            }
            kd4.b bVar20 = (kd4.b) map3.get(dVar.f279382c);
            HashMap map4 = dVar.f279381b;
            if (bVar20 != null && (str13 = bVar20.f288543g) != null && (bVar = (kd4.b) map4.get("EncodeBadFrame_".concat(str13))) != null) {
                bVar.a();
            }
            kd4.b bVar21 = (kd4.b) map3.get(dVar.f279383d);
            if (bVar21 != null) {
                bVar21.a();
            }
            kd4.b bVar22 = (kd4.b) map4.get("EncoderSourceTimeoutNotFrame");
            if (bVar22 != null) {
                bVar22.a();
            }
            VoipEncoderReportStruct voipEncoderReportStruct = new VoipEncoderReportStruct();
            kd4.b bVar23 = (kd4.b) map3.get("EncoderDrawSizeChanged_320");
            if (bVar23 != null) {
                kd4.c cVarC2 = bVar23.c();
                voipEncoderReportStruct.f58812f = cVarC2.f288548a;
                voipEncoderReportStruct.f58811e = (int) cVarC2.f288549b;
            }
            kd4.b bVar24 = (kd4.b) map3.get("EncoderDrawSizeChanged_480");
            if (bVar24 != null) {
                kd4.c cVarC3 = bVar24.c();
                voipEncoderReportStruct.f58814h = cVarC3.f288548a;
                voipEncoderReportStruct.f58813g = (int) cVarC3.f288549b;
            }
            kd4.b bVar25 = (kd4.b) map3.get("EncoderDrawSizeChanged_640");
            if (bVar25 != null) {
                kd4.c cVarC4 = bVar25.c();
                voipEncoderReportStruct.f58816j = cVarC4.f288548a;
                voipEncoderReportStruct.f58815i = (int) cVarC4.f288549b;
            }
            kd4.b bVar26 = (kd4.b) map3.get("EncoderDrawSizeChanged_1280");
            if (bVar26 != null) {
                kd4.c cVarC5 = bVar26.c();
                voipEncoderReportStruct.f58818l = cVarC5.f288548a;
                voipEncoderReportStruct.f58817k = (int) cVarC5.f288549b;
            }
            kd4.b bVar27 = (kd4.b) map3.get("EncoderDrawSizeChanged_1920");
            if (bVar27 != null) {
                kd4.c cVarC6 = bVar27.c();
                voipEncoderReportStruct.f58820n = cVarC6.f288548a;
                obj2 = "EncoderDrawSizeChanged_480";
                voipEncoderReportStruct.f58819m = (int) cVarC6.f288549b;
            } else {
                obj2 = "EncoderDrawSizeChanged_480";
            }
            kd4.b bVar28 = (kd4.b) map3.get("EncoderModeChangeSoft");
            if (bVar28 != null) {
                kd4.c cVarC7 = bVar28.c();
                obj3 = "EncoderModeChangeSoft";
                voipEncoderReportStruct.f58821o = (int) cVarC7.f288549b;
                voipEncoderReportStruct.f58823q = cVarC7.f288548a;
            } else {
                obj3 = "EncoderModeChangeSoft";
            }
            kd4.b bVar29 = (kd4.b) map3.get("EncoderModeChangeHard");
            if (bVar29 != null) {
                kd4.c cVarC8 = bVar29.c();
                obj4 = "EncoderModeChangeHard";
                voipEncoderReportStruct.f58822p = (int) cVarC8.f288549b;
                voipEncoderReportStruct.f58824r = cVarC8.f288548a;
            } else {
                obj4 = "EncoderModeChangeHard";
            }
            kd4.b bVar30 = (kd4.b) map4.get("EncoderSourceTimeoutNotFrame");
            if (bVar30 != null) {
                kd4.c cVarC9 = bVar30.c();
                voipEncoderReportStruct.f58827u = (int) cVarC9.f288549b;
                voipEncoderReportStruct.f58828v = cVarC9.f288548a;
            }
            kd4.b bVar31 = (kd4.b) map4.get("EncodeBadFrame_EncoderModeChangeSoft");
            if (bVar31 != null) {
                voipEncoderReportStruct.f58825s = bVar31.c().f288548a;
            }
            kd4.b bVar32 = (kd4.b) map4.get("EncodeBadFrame_EncoderModeChangeHard");
            if (bVar32 != null) {
                voipEncoderReportStruct.f58826t = bVar32.c().f288548a;
            }
            Object obj18 = obj2;
            voipEncoderReportStruct.f58831y = voipEncoderReportStruct.b("encodeFrameRate", wk5.i0.r(dVar.d(), ",", ";", false), true);
            voipEncoderReportStruct.f58830x = voipEncoderReportStruct.b("encodeBitrate", wk5.i0.r(dVar.c(), ",", ";", false), true);
            voipEncoderReportStruct.f58810d = Math.max(100 - (map4.size() * 20), 0);
            long j28 = yc4.v.aa().f269438r;
            if (j28 == 0) {
                voipEncoderReportStruct.f58829w = 0;
                obj5 = "EncodeBadFrame_EncoderModeChangeHard";
            } else {
                obj5 = "EncodeBadFrame_EncoderModeChangeHard";
                voipEncoderReportStruct.f58829w = (int) (System.currentTimeMillis() - j28);
            }
            voipEncoderReportStruct.k();
            jd4.n nVar6 = id4.c.f269447g;
            if (nVar6 == null) {
                obj6 = obj5;
                str10 = str2;
            } else {
                lf0.g gVar6 = new lf0.g();
                obj6 = obj5;
                str10 = str2;
                gVar6.o(str10, Math.max(100 - (map4.size() * 20), 0));
                gVar6.h("encodeBitrate", dVar.c());
                gVar6.h("encodeFrameRate", dVar.d());
                String string6 = gVar6.toString();
                kotlin.jvm.internal.o.f(string6, "toString(...)");
                nVar6.f279464e = wk5.i0.r(string6, ",", ";", false);
            }
            jd4.n nVar7 = id4.c.f269447g;
            str2 = str10;
            if (nVar7 == null) {
                obj7 = "EncoderDrawSizeChanged_320";
                obj8 = obj18;
                obj9 = obj3;
            } else {
                lf0.g gVar7 = new lf0.g();
                kd4.b bVar33 = (kd4.b) map3.get("EncoderDrawSizeChanged_320");
                obj7 = "EncoderDrawSizeChanged_320";
                gVar7.h("320", bVar33 != null ? Integer.valueOf(bVar33.c().f288548a) : null);
                kd4.b bVar34 = (kd4.b) map3.get(obj18);
                obj8 = obj18;
                gVar7.h("480", bVar34 != null ? Integer.valueOf(bVar34.c().f288548a) : null);
                kd4.b bVar35 = (kd4.b) map3.get("EncoderDrawSizeChanged_640");
                gVar7.h("640", bVar35 != null ? Integer.valueOf(bVar35.c().f288548a) : null);
                kd4.b bVar36 = (kd4.b) map3.get("EncoderDrawSizeChanged_1280");
                gVar7.h("720", bVar36 != null ? Integer.valueOf(bVar36.c().f288548a) : null);
                kd4.b bVar37 = (kd4.b) map3.get("EncoderDrawSizeChanged_1920");
                gVar7.h("1080", bVar37 != null ? Integer.valueOf(bVar37.c().f288548a) : null);
                Object obj19 = obj3;
                kd4.b bVar38 = (kd4.b) map3.get(obj19);
                obj9 = obj19;
                gVar7.h("hard", bVar38 != null ? Integer.valueOf(bVar38.c().f288548a) : null);
                kd4.b bVar39 = (kd4.b) map3.get(obj4);
                gVar7.h("soft", bVar39 != null ? Integer.valueOf(bVar39.c().f288548a) : null);
                String string7 = gVar7.toString();
                kotlin.jvm.internal.o.f(string7, "toString(...)");
                nVar7.f279465f = wk5.i0.r(string7, ",", ";", false);
            }
            jd4.n nVar8 = id4.c.f269447g;
            if (nVar8 == null) {
                str3 = ",";
                str4 = ";";
            } else {
                lf0.g gVar8 = new lf0.g();
                kd4.b bVar40 = (kd4.b) map3.get(obj7);
                if (bVar40 != null) {
                    str11 = ",";
                    str12 = ";";
                    lValueOf2 = Long.valueOf(bVar40.c().f288549b);
                } else {
                    str11 = ",";
                    str12 = ";";
                    lValueOf2 = null;
                }
                gVar8.h("320", lValueOf2);
                kd4.b bVar41 = (kd4.b) map3.get(obj8);
                gVar8.h("480", bVar41 != null ? Long.valueOf(bVar41.c().f288549b) : null);
                kd4.b bVar42 = (kd4.b) map3.get("EncoderDrawSizeChanged_640");
                gVar8.h("640", bVar42 != null ? Long.valueOf(bVar42.c().f288549b) : null);
                kd4.b bVar43 = (kd4.b) map3.get("EncoderDrawSizeChanged_1280");
                gVar8.h("720", bVar43 != null ? Long.valueOf(bVar43.c().f288549b) : null);
                kd4.b bVar44 = (kd4.b) map3.get("EncoderDrawSizeChanged_1920");
                gVar8.h("1080", bVar44 != null ? Long.valueOf(bVar44.c().f288549b) : null);
                kd4.b bVar45 = (kd4.b) map3.get(obj9);
                gVar8.h("hard", bVar45 != null ? Long.valueOf(bVar45.c().f288549b) : null);
                kd4.b bVar46 = (kd4.b) map3.get(obj4);
                gVar8.h("soft", bVar46 != null ? Long.valueOf(bVar46.c().f288549b) : null);
                String string8 = gVar8.toString();
                kotlin.jvm.internal.o.f(string8, "toString(...)");
                str3 = str11;
                str4 = str12;
                nVar8.f279466g = wk5.i0.r(string8, str3, str4, false);
            }
            jd4.n nVar9 = id4.c.f269447g;
            if (nVar9 != null) {
                lf0.g gVar9 = new lf0.g();
                kd4.b bVar47 = (kd4.b) map4.get("EncoderSourceTimeoutNotFrame");
                if (bVar47 != null) {
                    kd4.c cVarC10 = bVar47.c();
                    gVar9.o("total", (int) cVarC10.f288549b);
                    gVar9.o("times", cVarC10.f288548a);
                }
                lf0.g gVar10 = new lf0.g();
                kd4.b bVar48 = (kd4.b) map4.get("EncodeBadFrame_EncoderModeChangeSoft");
                if (bVar48 != null) {
                    kd4.c cVarC11 = bVar48.c();
                    gVar10.o("total", (int) cVarC11.f288549b);
                    gVar10.o("times", cVarC11.f288548a);
                }
                lf0.g gVar11 = new lf0.g();
                kd4.b bVar49 = (kd4.b) map4.get(obj6);
                if (bVar49 != null) {
                    kd4.c cVarC12 = bVar49.c();
                    gVar11.o("total", (int) cVarC12.f288549b);
                    gVar11.o("times", cVarC12.f288548a);
                }
                lf0.g gVar12 = new lf0.g();
                String string9 = gVar9.toString();
                kotlin.jvm.internal.o.f(string9, "toString(...)");
                gVar12.h("notframe", wk5.i0.r(string9, str3, str4, false));
                String string10 = gVar10.toString();
                kotlin.jvm.internal.o.f(string10, "toString(...)");
                gVar12.h("softBadFrame", wk5.i0.r(string10, str3, str4, false));
                String string11 = gVar11.toString();
                kotlin.jvm.internal.o.f(string11, "toString(...)");
                gVar12.h("hardBadFrame", wk5.i0.r(string11, str3, str4, false));
                String string12 = gVar12.toString();
                kotlin.jvm.internal.o.f(string12, "toString(...)");
                nVar9.f279467h = wk5.i0.r(string12, str3, str4, false);
            }
            id4.c.f269445e = null;
        } else {
            str3 = ",";
            str4 = ";";
        }
        jd4.e eVar = id4.c.f269442b;
        if (eVar != null) {
            long j29 = yc4.v.aa().f269437q;
            VoipOpReportStruct voipOpReportStruct = new VoipOpReportStruct();
            HashMap map5 = eVar.f279390a;
            kd4.b bVar50 = (kd4.b) map5.get(eVar.f279391b);
            if (bVar50 != null) {
                bVar50.a();
            }
            kd4.b bVar51 = (kd4.b) map5.get("EnterFullscreen");
            if (bVar51 != null) {
                kd4.c cVarC13 = bVar51.c();
                voipOpReportStruct.f58868e = cVarC13.f288548a;
                voipOpReportStruct.f58869f = (int) cVarC13.f288549b;
            }
            kd4.b bVar52 = (kd4.b) map5.get("EnterMiniScreen");
            if (bVar52 != null) {
                kd4.c cVarC14 = bVar52.c();
                voipOpReportStruct.f58870g = cVarC14.f288548a;
                voipOpReportStruct.f58871h = (int) cVarC14.f288549b;
            }
            boolean z19 = x8.f182599a;
            voipOpReportStruct.f58867d = (int) (System.currentTimeMillis() - j29);
            kd4.b bVar53 = (kd4.b) map5.get("RotateDevice_0");
            if (bVar53 != null) {
                kd4.c cVarC15 = bVar53.c();
                voipOpReportStruct.f58872i = cVarC15.f288548a;
                voipOpReportStruct.f58876m = (int) cVarC15.f288549b;
            }
            kd4.b bVar54 = (kd4.b) map5.get("RotateDevice_90");
            if (bVar54 != null) {
                kd4.c cVarC16 = bVar54.c();
                voipOpReportStruct.f58873j = cVarC16.f288548a;
                voipOpReportStruct.f58877n = (int) cVarC16.f288549b;
            }
            kd4.b bVar55 = (kd4.b) map5.get("RotateDevice_180");
            if (bVar55 != null) {
                kd4.c cVarC17 = bVar55.c();
                voipOpReportStruct.f58874k = cVarC17.f288548a;
                voipOpReportStruct.f58878o = (int) cVarC17.f288549b;
            }
            kd4.b bVar56 = (kd4.b) map5.get("RotateDevice_270");
            if (bVar56 != null) {
                kd4.c cVarC18 = bVar56.c();
                voipOpReportStruct.f58875l = cVarC18.f288548a;
                voipOpReportStruct.f58879p = (int) cVarC18.f288549b;
            }
            voipOpReportStruct.k();
            jd4.n nVar10 = id4.c.f269447g;
            if (nVar10 == null) {
                obj = "EnterFullscreen";
            } else {
                lf0.g gVar13 = new lf0.g();
                kd4.b bVar57 = (kd4.b) map5.get("EnterFullscreen");
                obj = "EnterFullscreen";
                if (bVar57 != null) {
                    numValueOf = Integer.valueOf(bVar57.c().f288548a);
                    nVar = nVar10;
                } else {
                    nVar = nVar10;
                    numValueOf = null;
                }
                gVar13.h("enterFull", numValueOf);
                kd4.b bVar58 = (kd4.b) map5.get("EnterMiniScreen");
                gVar13.h("enterMini", bVar58 != null ? Integer.valueOf(bVar58.c().f288548a) : null);
                kd4.b bVar59 = (kd4.b) map5.get("RotateDevice_0");
                gVar13.h("rotate0", bVar59 != null ? Integer.valueOf(bVar59.c().f288548a) : null);
                kd4.b bVar60 = (kd4.b) map5.get("RotateDevice_90");
                gVar13.h("rotate90", bVar60 != null ? Integer.valueOf(bVar60.c().f288548a) : null);
                kd4.b bVar61 = (kd4.b) map5.get("RotateDevice_180");
                gVar13.h("rotate180", bVar61 != null ? Integer.valueOf(bVar61.c().f288548a) : null);
                kd4.b bVar62 = (kd4.b) map5.get("RotateDevice_270");
                gVar13.h("rotate270", bVar62 != null ? Integer.valueOf(bVar62.c().f288548a) : null);
                String string13 = gVar13.toString();
                kotlin.jvm.internal.o.f(string13, "toString(...)");
                nVar.f279474o = wk5.i0.r(string13, str3, str4, false);
            }
            jd4.n nVar11 = id4.c.f269447g;
            if (nVar11 == null) {
                str5 = str4;
                str6 = str3;
            } else {
                lf0.g gVar14 = new lf0.g();
                kd4.b bVar63 = (kd4.b) map5.get(obj);
                if (bVar63 != null) {
                    str8 = str3;
                    str9 = str4;
                    lValueOf = Long.valueOf(bVar63.c().f288549b);
                } else {
                    str8 = str3;
                    str9 = str4;
                    lValueOf = null;
                }
                gVar14.h("full", lValueOf);
                kd4.b bVar64 = (kd4.b) map5.get("EnterMiniScreen");
                gVar14.h("mini", bVar64 != null ? Long.valueOf(bVar64.c().f288549b) : null);
                kd4.b bVar65 = (kd4.b) map5.get("RotateDevice_0");
                gVar14.h("rotate0", bVar65 != null ? Long.valueOf(bVar65.c().f288549b) : null);
                kd4.b bVar66 = (kd4.b) map5.get("RotateDevice_90");
                gVar14.h("rotate90", bVar66 != null ? Long.valueOf(bVar66.c().f288549b) : null);
                kd4.b bVar67 = (kd4.b) map5.get("RotateDevice_180");
                gVar14.h("rotate180", bVar67 != null ? Long.valueOf(bVar67.c().f288549b) : null);
                kd4.b bVar68 = (kd4.b) map5.get("RotateDevice_270");
                gVar14.h("rotate270", bVar68 != null ? Long.valueOf(bVar68.c().f288549b) : null);
                String string14 = gVar14.toString();
                kotlin.jvm.internal.o.f(string14, "toString(...)");
                str6 = str8;
                str5 = str9;
                nVar11.f279475p = wk5.i0.r(string14, str6, str5, false);
            }
            map5.clear();
            id4.c.f269442b = null;
        } else {
            str5 = str4;
            str6 = str3;
        }
        jd4.l lVar = id4.c.f269443c;
        if (lVar != null) {
            VoipSettingReportStruct voipSettingReportStruct = new VoipSettingReportStruct();
            voipSettingReportStruct.f58929f = voipSettingReportStruct.b(str, "1", true);
            voipSettingReportStruct.f58928e = 1L;
            boolean z26 = lVar.f279443a;
            voipSettingReportStruct.f58927d = z26 ? 1L : 0L;
            voipSettingReportStruct.f58930g = lVar.f279444b ? 1L : 0L;
            voipSettingReportStruct.k();
            jd4.n nVar12 = id4.c.f269447g;
            if (nVar12 != null) {
                lf0.g gVar15 = new lf0.g();
                gVar15.r("faceBeauty", z26);
                gVar15.r("cameraSdk", z26);
                String string15 = gVar15.toString();
                kotlin.jvm.internal.o.f(string15, "toString(...)");
                nVar12.f279468i = wk5.i0.r(string15, str6, str5, false);
            }
            id4.c.f269443c = null;
        }
        jd4.j jVar2 = id4.c.f269444d;
        if (jVar2 != null) {
            jVar2.a();
            jd4.n nVar13 = id4.c.f269447g;
            if (nVar13 == null) {
                str7 = str2;
            } else {
                lf0.g gVar16 = new lf0.g();
                str7 = str2;
                gVar16.o(str7, Math.max(100 - (jVar2.f279419c.size() * 20), 0));
                String string16 = gVar16.toString();
                kotlin.jvm.internal.o.f(string16, "toString(...)");
                nVar13.f279476q = wk5.i0.r(string16, str6, str5, false);
            }
            jd4.n nVar14 = id4.c.f269447g;
            if (nVar14 != null) {
                lf0.g gVar17 = new lf0.g();
                HashMap map6 = jVar2.f279418b;
                kd4.b bVar69 = (kd4.b) map6.get("DecodeChangeHard");
                gVar17.h("decodeHard", bVar69 != null ? Integer.valueOf(bVar69.c().f288548a) : null);
                kd4.b bVar70 = (kd4.b) map6.get("DecodeChangeSoft");
                gVar17.h("decodeSoft", bVar70 != null ? Integer.valueOf(bVar70.c().f288548a) : null);
                String string17 = gVar17.toString();
                kotlin.jvm.internal.o.f(string17, "toString(...)");
                nVar14.f279477r = wk5.i0.r(string17, str6, str5, false);
            }
            jd4.n nVar15 = id4.c.f269447g;
            if (nVar15 != null) {
                nVar15.f279478s = jVar2.i();
            }
            jd4.n nVar16 = id4.c.f269447g;
            if (nVar16 != null) {
                nVar16.f279479t = jVar2.c();
            }
            jd4.n nVar17 = id4.c.f269447g;
            if (nVar17 != null) {
                nVar17.f279480u = jVar2.f();
            }
            jd4.n nVar18 = id4.c.f269447g;
            if (nVar18 != null) {
                nVar18.f279481v = jVar2.d();
            }
            jd4.n nVar19 = id4.c.f269447g;
            if (nVar19 != null) {
                nVar19.f279482w = jVar2.g();
            }
            jd4.n nVar20 = id4.c.f269447g;
            if (nVar20 != null) {
                nVar20.f279483x = jVar2.b();
            }
            jd4.n nVar21 = id4.c.f269447g;
            if (nVar21 != null) {
                nVar21.f279484y = jVar2.e();
            }
            jd4.n nVar22 = id4.c.f269447g;
            if (nVar22 != null) {
                nVar22.f279485z = jVar2.h();
            }
            id4.c.f269444d = null;
        } else {
            str7 = str2;
        }
        jd4.i iVar = id4.c.f269446f;
        if (iVar != null) {
            iVar.a();
            jd4.n nVar23 = id4.c.f269447g;
            if (nVar23 != null) {
                lf0.g gVar18 = new lf0.g();
                gVar18.o(str7, Math.max(100 - (iVar.f279399d.size() * 20), 0));
                String string18 = gVar18.toString();
                kotlin.jvm.internal.o.f(string18, "toString(...)");
                nVar23.f279469j = wk5.i0.r(string18, str6, str5, false);
            }
            jd4.n nVar24 = id4.c.f269447g;
            if (nVar24 != null) {
                lf0.g gVar19 = new lf0.g();
                int[] iArr = iVar.f279403h;
                gVar19.o("localMax", Math.max(ph5.z.I(iArr), ph5.z.Z(iArr)));
                gVar19.o("localMin", Integer.min(ph5.z.I(iArr), ph5.z.Z(iArr)));
                gVar19.o("localAvg", iVar.f279404i);
                int[] iArr2 = iVar.f279406k;
                gVar19.o("remoteMax", Math.max(ph5.z.I(iArr2), ph5.z.Z(iArr2)));
                gVar19.o("remoteMin", Integer.min(ph5.z.I(iArr2), ph5.z.Z(iArr2)));
                gVar19.o("remoteAvg", iVar.f279407l);
                int[] iArr3 = iVar.f279396a;
                gVar19.o("encodeMax", Math.max(ph5.z.I(iArr3), ph5.z.Z(iArr3)));
                gVar19.o("encodeMin", Integer.min(ph5.z.I(iArr3), ph5.z.Z(iArr3)));
                gVar19.o("encodeAvg", iVar.f279397b);
                String string19 = gVar19.toString();
                kotlin.jvm.internal.o.f(string19, "toString(...)");
                nVar24.f279470k = wk5.i0.r(string19, str6, str5, false);
            }
            jd4.n nVar25 = id4.c.f269447g;
            if (nVar25 != null) {
                nVar25.f279471l = iVar.d();
            }
            jd4.n nVar26 = id4.c.f269447g;
            if (nVar26 != null) {
                nVar26.f279472m = iVar.c();
            }
            jd4.n nVar27 = id4.c.f269447g;
            if (nVar27 != null) {
                nVar27.f279473n = iVar.b();
            }
            j17 = 0;
            iVar.f279409n = 0L;
            iVar.f279410o = 0L;
            iVar.f279411p = 0L;
            id4.c.f269446f = null;
        } else {
            j17 = 0;
        }
        long j36 = yc4.v.aa().f269437q;
        if (j36 != j17) {
            boolean z27 = x8.f182599a;
            jCurrentTimeMillis2 = System.currentTimeMillis() - j36;
        } else {
            jCurrentTimeMillis2 = 0;
        }
        jd4.n nVar28 = id4.c.f269447g;
        if (nVar28 != null) {
            nVar28.a(jCurrentTimeMillis2, j16);
        }
        id4.a.f269420a.clear();
        if (nd4.b0.f310396m) {
            p1Var2 = p1Var;
            ConcurrentHashMap concurrentHashMap = p1Var2.B;
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                m2.j("MicroMsg.VoIPRenderMgr", "render thread is " + ((String) entry.getKey()), null);
                ((hd4.c) entry.getValue()).d();
            }
            p1Var2.C = 0L;
            concurrentHashMap.clear();
        } else {
            p1Var2 = p1Var;
            ConcurrentHashMap concurrentHashMap2 = yc4.v.aa().f269432l;
            Iterator it = concurrentHashMap2.entrySet().iterator();
            while (it.hasNext()) {
                ((hd4.c) ((Map.Entry) it.next()).getValue()).d();
            }
            concurrentHashMap2.clear();
        }
        p1Var2.f381101o.d();
        new VoIPRenderEvent(2).e();
        return oh5.f0.f319900a;
    }
}

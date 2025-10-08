package ki3;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class k4 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f290111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ei3.s f290112e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ei3.r f290113f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xh3.f0 f290114g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f290115h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f290116i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(r4 r4Var, ei3.s sVar, ei3.r rVar, xh3.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, long j16) {
        super(4);
        this.f290111d = r4Var;
        this.f290112e = sVar;
        this.f290113f = rVar;
        this.f290114g = f0Var;
        this.f290115h = f0Var2;
        this.f290116i = j16;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str;
        ei3.s sVar;
        boolean z16;
        boolean z17;
        String mixVideoPath = (String) obj;
        String mixThumbPath = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ((Number) obj4).intValue();
        kotlin.jvm.internal.o.g(mixVideoPath, "mixVideoPath");
        kotlin.jvm.internal.o.g(mixThumbPath, "mixThumbPath");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "mixVideoPath: " + mixVideoPath + " ,mixThumbPath: " + mixThumbPath + " ,ret: " + zBooleanValue, null);
        r4 r4Var = this.f290111d;
        di5.q qVar = r4Var.f290250n;
        if (qVar != null) {
            qVar.invoke(mixVideoPath, mixThumbPath, Boolean.valueOf(zBooleanValue));
        }
        xh3.v vVar = xh3.v.f423897a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.mix_background.VideoMixHandler", "VideoMixHandler resumeBgMix!", null);
        xh3.v.f423899c = false;
        xh3.v.f423902f = null;
        vVar.b();
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_remux_fail_use_x264, true);
        Context context = r4Var.f290243d;
        ei3.s sVar2 = this.f290112e;
        ei3.r rVar = this.f290113f;
        if (zBooleanValue || !zNa) {
            if (TextUtils.isEmpty(mixVideoPath)) {
                yi3.j.f437087a.o(1003);
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                Activity activity = (Activity) context;
                activity.setResult(1003);
                activity.finish();
            } else {
                kk3.d0 d0VarA = kk3.e0.f290924a.a(mixVideoPath);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "videoInfo : " + d0VarA, null);
                RecordConfigProvider recordConfigProvider = r4Var.f290246g;
                if (recordConfigProvider != null && recordConfigProvider.F == 2) {
                    if (d0VarA != null) {
                        d0VarA.f290920i = this.f290114g.f423850s;
                    }
                    long jL = w6.l(mixVideoPath);
                    float f16 = 1024;
                    float f17 = ((jL * 1.0f) / f16) / f16;
                    StringBuilder sb6 = new StringBuilder("fileSize : ");
                    sb6.append(f17);
                    sb6.append(" M fileLength: ");
                    sb6.append(jL);
                    sb6.append(" Byte   duration:");
                    sb6.append(d0VarA != null ? Integer.valueOf(d0VarA.f290914c) : null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", sb6.toString(), null);
                    if (d0VarA != null) {
                        boolean z18 = vn.v1.f384941i.f384809k == 1;
                        boolean z19 = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("MMSightCheckSendVideoBitrate"), 0) == 1;
                        float fK = x8.K(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("MMSightCheckSendVideoBitrateLimit"), 1.3f);
                        if (rVar != null && rVar.f221676m == 2) {
                            fK = 2.0f;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z18);
                        Boolean boolValueOf2 = Boolean.valueOf(z19);
                        Float fValueOf = Float.valueOf(fK);
                        int i16 = d0VarA.f290916e;
                        str = mixThumbPath;
                        Integer numValueOf = Integer.valueOf(i16);
                        sVar = sVar2;
                        RecordConfigProvider recordConfigProvider2 = r4Var.f290246g;
                        kotlin.jvm.internal.o.d(recordConfigProvider2);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "deviceConfigCheckBitrate: %s, serverConfigCheckBitrate: %s, bitrateLimitRatio: %s, actualBR %s, targetBR: %s", boolValueOf, boolValueOf2, fValueOf, numValueOf, Integer.valueOf(recordConfigProvider2.f146462n.f66756g));
                        boolean z26 = z18 || z19;
                        int i17 = d0VarA.f290920i;
                        if (i17 == 0) {
                            if (z26) {
                                float f18 = i16;
                                kotlin.jvm.internal.o.d(r4Var.f290246g);
                                if (f18 >= r6.f146462n.f66756g * fK) {
                                    r4Var.g(rVar);
                                }
                            }
                        } else if (i17 > 0 && z26) {
                            float f19 = i16;
                            kotlin.jvm.internal.o.d(r4Var.f290246g);
                            if (f19 >= r6.f146462n.f66756g * 2.0f) {
                                r4Var.g(rVar);
                            }
                        }
                    } else {
                        str = mixThumbPath;
                        sVar = sVar2;
                    }
                    yi3.j.f437087a.t(0);
                } else {
                    str = mixThumbPath;
                    sVar = sVar2;
                }
                kotlin.jvm.internal.f0 f0Var = this.f290115h;
                if (f0Var.f292775d != 0) {
                    WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcEncodeVideoEnable(), f0Var.f292775d);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "hardcoder summerPerformance stopPerformance %s", Integer.valueOf(f0Var.f292775d));
                    f0Var.f292775d = 0;
                }
                r4Var.k(mixVideoPath);
                r4.b(r4Var);
                if (d0VarA != null) {
                    int i18 = rVar.f221676m;
                    int i19 = d0VarA.f290916e;
                    if (i18 > 0) {
                        double d16 = i19;
                        kotlin.jvm.internal.o.d(r4Var.f290246g);
                        if (d16 >= r4.f146462n.f66756g * 1.1d) {
                            RecordConfigProvider recordConfigProvider3 = r4Var.f290246g;
                            kotlin.jvm.internal.o.d(recordConfigProvider3);
                            int i26 = recordConfigProvider3.f146462n.f66756g;
                        }
                    }
                    Integer numValueOf2 = Integer.valueOf(rVar.f221676m);
                    Integer numValueOf3 = Integer.valueOf(i19);
                    RecordConfigProvider recordConfigProvider4 = r4Var.f290246g;
                    kotlin.jvm.internal.o.d(recordConfigProvider4);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "steve: qpswitch:%d , actualBR : %d, targetBR: %d, tuneRatio:[%d]", numValueOf2, numValueOf3, Integer.valueOf(recordConfigProvider4.f146462n.f66756g), null);
                }
                kk3.c0 c0Var = kk3.c0.f290904a;
                RecordConfigProvider recordConfigProvider5 = r4Var.f290246g;
                fn0.b bVar = r4Var.f290245f;
                boolean z27 = bVar != null ? bVar.f231925c : false;
                boolean z28 = rVar.f221673j;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "configProvider : " + recordConfigProvider5 + "  isCaptureMedia:" + z27 + "   change:" + z28, null);
                if (recordConfigProvider5 != null) {
                    boolean z29 = recordConfigProvider5.f146473y;
                    String inputVideoPath = recordConfigProvider5.A;
                    kotlin.jvm.internal.o.f(inputVideoPath, "inputVideoPath");
                    String outputVideoPath = recordConfigProvider5.B;
                    kotlin.jvm.internal.o.f(outputVideoPath, "outputVideoPath");
                    c0Var.u(z29, inputVideoPath, outputVideoPath, recordConfigProvider5.f146474z, z27, z28);
                }
                int i27 = rVar.f221676m;
                if (i27 > 0) {
                    SightVideoJNI.addReportMetadata(mixVideoPath, null, 0, i27);
                }
                yi3.h hVar = yi3.h.f437076a;
                hVar.n("KEY_REMUX_VIDEO_COST_MS_INT", Long.valueOf(System.currentTimeMillis() - this.f290116i));
                yi3.j jVar = yi3.j.f437087a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoWidgetReporter", "setMuxEndTimeStamp >> " + jElapsedRealtime, null);
                yi3.j.f437088b.Q = jElapsedRealtime;
                fn0.b bVar2 = r4Var.f290245f;
                if (bVar2 != null) {
                    gi3.e eVar = gi3.e.f247261c;
                    eVar.f247263b.putBoolean("key_is_capture_video", bVar2.f231925c);
                    ArrayList arrayList = bVar2.f231933k;
                    if (arrayList == null || arrayList.isEmpty()) {
                        z16 = true;
                        z17 = true;
                    } else {
                        z16 = true;
                        z17 = false;
                    }
                    Bundle bundle = eVar.f247263b;
                    bundle.putBoolean("key_is_photo_video", !z17);
                    ArrayList arrayList2 = bVar2.f231933k;
                    if ((arrayList2 == null || arrayList2.isEmpty()) ? z16 : false) {
                        ArrayList<String> arrayList3 = new ArrayList<>();
                        arrayList3.add(bVar2.f231923a);
                        bundle.putStringArrayList("key_src_list", arrayList3);
                    } else {
                        bundle.putStringArrayList("key_src_list", bVar2.f231933k);
                    }
                }
                jVar.n(mixVideoPath);
                jVar.o(0);
                Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue);
                ei3.s sVar3 = sVar;
                r4Var.f(new CaptureDataManager$CaptureVideoNormalModel(boolValueOf3, mixVideoPath, str, Long.valueOf(sVar3.f221684g - sVar3.f221683f), Boolean.FALSE, hVar.l()));
            }
        } else if (r4Var.f290253q >= 1 || !com.tencent.mm.sdk.platformtools.r4.G().getBoolean("mediacodec_create_error", false)) {
            yi3.j.f437087a.o(1002);
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity2 = (Activity) context;
            activity2.setResult(1002);
            activity2.finish();
        } else {
            r4Var.f290253q++;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 146L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemuxPlugin", "markReserveEncoder", null);
            r4Var.i(r4Var.e(sVar2, r4Var.f290249m), sVar2, rVar);
        }
        return oh5.f0.f319900a;
    }
}

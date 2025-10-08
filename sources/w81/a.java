package w81;

import c71.v1;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.sdk.platformtools.m2;
import java.math.BigInteger;
import kf.f;
import m71.d;
import m71.e;
import o71.i0;
import o71.z;
import t81.q0;

/* loaded from: classes8.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    public static final BigInteger f389791b = BigInteger.valueOf(1024);

    /* renamed from: a, reason: collision with root package name */
    public final c f389792a = new c(null);

    public d a(int i16, int i17) {
        d dVar;
        d.f302972d.getClass();
        if (-4000 >= i16) {
            if (i16 != -4999) {
                switch (i16) {
                    case TXLiteAVCode.ERR_BGM_INVALID_URL /* -4006 */:
                    case -4000:
                        dVar = d.f302973e;
                        break;
                    case TXLiteAVCode.ERR_BGM_INVALID_PATH /* -4005 */:
                        dVar = d.f302978m;
                        break;
                    case TXLiteAVCode.ERR_BGM_INVALID_OPERATION /* -4004 */:
                        dVar = d.f302974f;
                        break;
                    case TXLiteAVCode.ERR_BGM_OVER_LIMIT /* -4003 */:
                        dVar = d.f302976h;
                        break;
                    case TXLiteAVCode.ERR_BGM_DECODE_FAILED /* -4002 */:
                        dVar = d.f302979n;
                        break;
                    case TXLiteAVCode.ERR_BGM_OPEN_FAILED /* -4001 */:
                        dVar = d.f302975g;
                        break;
                    default:
                        dVar = null;
                        break;
                }
            } else {
                dVar = d.f302980o;
            }
            if (dVar == null) {
                m2.e("MicroMsg.AppBrand.GeneralErrorType", "fromExoErrorInfo, errorType is null, errorWhat: " + i16 + ", errorExtra: " + i17, null);
            }
        } else {
            dVar = null;
        }
        m2.j("MicroMsg.AppBrand.GeneralErrorType", "fromErrorInfo, errorWhat: " + i16 + ", errorExtra: " + i17 + ", errorType: " + dVar, null);
        return dVar;
    }

    public boolean b(e eVar) {
        return false;
    }

    public final void c(f fVar, ze.f fVar2, e eVar, String str) {
        e8.f fVar3;
        int i16;
        int i17;
        int i18;
        c cVar = this.f389792a;
        if (cVar.f389800g < cVar.f389799f) {
            m2.j("MicroMsg.SameLayer.AppBrandVideoProfileReport", "reportVideoProfile, wired case, ignore reporting and reset data", null);
            cVar.a();
            return;
        }
        String appId = fVar2 != null ? fVar2.getAppId() : "";
        e8.f fVar4 = z.f317063b;
        i0 i0Var = (i0) eVar.k(i0.class);
        if (i0Var != null) {
            int i19 = i0Var.Q;
            int i26 = i0Var.R;
            int i27 = i0Var.S;
            e8.f fVar5 = i0Var.W;
            if (fVar5 == null) {
                fVar5 = fVar4;
            }
            e8.f fVar6 = i0Var.V;
            if (fVar6 != null) {
                fVar4 = fVar6;
            }
            fVar3 = fVar4;
            i16 = i19;
            i17 = i26;
            i18 = i27;
            fVar4 = fVar5;
        } else {
            fVar3 = fVar4;
            i16 = 0;
            i17 = 0;
            i18 = 0;
        }
        int i28 = fVar4.f219612d;
        int i29 = fVar4.f219614f;
        int i36 = fVar4.f219615g;
        int i37 = fVar3.f219612d;
        int i38 = fVar3.f219614f;
        int i39 = fVar3.f219615g;
        Boolean boolValueOf = Boolean.valueOf(v1.n().f19979e);
        Integer numValueOf = Integer.valueOf(cVar.f389795b);
        Long lValueOf = Long.valueOf(cVar.f389796c);
        String str2 = cVar.f389794a;
        Long lValueOf2 = Long.valueOf(cVar.f389797d);
        Long lValueOf3 = Long.valueOf(cVar.f389798e);
        Long lValueOf4 = Long.valueOf(cVar.f389801h);
        Integer numValueOf2 = Integer.valueOf(cVar.f389802i);
        Long lValueOf5 = Long.valueOf(cVar.f389803j);
        Integer numValueOf3 = Integer.valueOf(cVar.f389808o);
        Integer numValueOf4 = Integer.valueOf(cVar.f389809p);
        String str3 = cVar.f389810q;
        Integer numValueOf5 = Integer.valueOf(i16);
        Integer numValueOf6 = Integer.valueOf(i17);
        Integer numValueOf7 = Integer.valueOf(i18);
        Integer numValueOf8 = Integer.valueOf(cVar.f389811r.f317036a);
        cVar.f389811r.getClass();
        Boolean bool = Boolean.FALSE;
        cVar.f389811r.getClass();
        m2.j("MicroMsg.SameLayer.AppBrandVideoProfileReport", "reportVideoProfile:%s, appId:%s, proxy:%s, playerType:%s, playerCreateTime:%s, videoPath:%s, cachedSize:%s, duration:%s, prepareTime:%s, bufferCount:%s, bufferTime:%s, error(%s, %s, %s), minBufferMs:%s, maxBufferMs:%s, bufferForPlaybackMs:%s, fixNotifyErrorChannel: %d, lockCache: %b, useCronet: %b, interruptCache: %b, notifyErrorFix2FailCount: %d, audioRenderedCount: %d, audioDroppedCount: %d, audioMaxConsecutiveDroppedCount: %d, videoRenderedCount: %d, videoDroppedCount: %d, videoMaxConsecutiveDroppedCount: %d", str, appId, boolValueOf, numValueOf, lValueOf, str2, lValueOf2, lValueOf3, lValueOf4, numValueOf2, lValueOf5, numValueOf3, numValueOf4, str3, numValueOf5, numValueOf6, numValueOf7, numValueOf8, bool, bool, Boolean.valueOf(cVar.f389811r.f317037b), Integer.valueOf(cVar.f389812s), Integer.valueOf(i28), Integer.valueOf(i29), Integer.valueOf(i36), Integer.valueOf(i37), Integer.valueOf(i38), Integer.valueOf(i39));
        cVar.f389811r.getClass();
        cVar.f389811r.getClass();
        Object[] objArr = {appId, Integer.valueOf(cVar.f389795b), cVar.f389794a, Long.valueOf(cVar.f389801h), Long.valueOf(cVar.f389798e), Long.valueOf(cVar.f389797d), Integer.valueOf(cVar.f389808o), Integer.valueOf(cVar.f389809p), cVar.f389810q, 1, Integer.valueOf(v1.n().f19979e ? 1 : 0), Integer.valueOf(cVar.f389802i), Long.valueOf(cVar.f389803j), Long.valueOf(cVar.f389796c), Long.valueOf(cVar.f389799f), Long.valueOf(cVar.f389800g), Long.valueOf(cVar.f389806m), Long.valueOf(cVar.f389807n), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(cVar.f389811r.f317036a), 0, 0, Integer.valueOf(cVar.f389811r.f317037b ? 1 : 0), Integer.valueOf(cVar.f389812s), Integer.valueOf(i28), Integer.valueOf(i29), Integer.valueOf(i36), Integer.valueOf(i37), Integer.valueOf(i38), Integer.valueOf(i39)};
        ((q0) fVar).getClass();
        ((q91.d) ((com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true))).c(18651, objArr);
        cVar.a();
    }
}

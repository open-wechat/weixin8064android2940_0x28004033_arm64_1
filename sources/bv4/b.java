package bv4;

import a15.c1;
import aw0.o2;
import bu0.z2;
import c90.q0;
import com.hilive.mediasdk.SdkInfo;
import com.tencent.kinda.framework.HKOfflinePayServicesProvider;
import com.tencent.kinda.framework.OfflinePayTsmServicesProvider;
import com.tencent.kinda.framework.WxCrossServicesProvider;
import com.tencent.kinda.framework.app.KindaRealNameManagerImpl;
import com.tencent.kinda.framework.app.SubCoreKindaProvider;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mapsdk.internal.km;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.accessibility.feature.AccExptServiceProvider;
import com.tencent.mm.accessibility.feature.AccessibilityServiceProvider;
import com.tencent.mm.app.g7;
import com.tencent.mm.console.g5;
import com.tencent.mm.feature.emoji.GIFJNIFactoryFeatureServiceProvider;
import com.tencent.mm.feature.emoji.GIFJNIFeatureServiceProvider;
import com.tencent.mm.feature.emoji.WXGFJNIFeatureServiceProvider;
import com.tencent.mm.feature.emoji.c4;
import com.tencent.mm.feature.emoji.g4;
import com.tencent.mm.feature.emoji.ma;
import com.tencent.mm.feature.emoji.ta;
import com.tencent.mm.feature.emoji.u3;
import com.tencent.mm.feature.emoji.va;
import com.tencent.mm.feature.emoji.xa;
import com.tencent.mm.feature.finder.live.j5;
import com.tencent.mm.feature.finder.live.k6;
import com.tencent.mm.feature.finder.live.q1;
import com.tencent.mm.feature.finder.live.x4;
import com.tencent.mm.feature.lite.l1;
import com.tencent.mm.feature.performance.c3;
import com.tencent.mm.feature.performance.h3;
import com.tencent.mm.feature.performance.v4;
import com.tencent.mm.feature.performance.x2;
import com.tencent.mm.hardcoder.WXHardCoderJNIImplProvider;
import com.tencent.mm.ipcinvoker.wx_extension.r0;
import com.tencent.mm.modelimage.e2;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.app.BSPatchJNIWrapperProvider;
import com.tencent.mm.plugin.appbrand.app.a8;
import com.tencent.mm.plugin.appbrand.app.d9;
import com.tencent.mm.plugin.appbrand.app.da;
import com.tencent.mm.plugin.appbrand.app.fa;
import com.tencent.mm.plugin.appbrand.app.ha;
import com.tencent.mm.plugin.appbrand.app.i1;
import com.tencent.mm.plugin.appbrand.app.l7;
import com.tencent.mm.plugin.appbrand.app.p7;
import com.tencent.mm.plugin.appbrand.app.p9;
import com.tencent.mm.plugin.appbrand.app.s9;
import com.tencent.mm.plugin.appbrand.app.sa;
import com.tencent.mm.plugin.appbrand.app.u7;
import com.tencent.mm.plugin.appbrand.appcache.b9;
import com.tencent.mm.plugin.appbrand.appcache.f5;
import com.tencent.mm.plugin.appbrand.appcache.ia;
import com.tencent.mm.plugin.appbrand.appcache.ra;
import com.tencent.mm.plugin.appbrand.backgroundrunning.e1;
import com.tencent.mm.plugin.appbrand.i9;
import com.tencent.mm.plugin.appbrand.jsapi.a6;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.plugin.appbrand.jsapi.aa;
import com.tencent.mm.plugin.appbrand.jsapi.ac;
import com.tencent.mm.plugin.appbrand.jsapi.audio.k1;
import com.tencent.mm.plugin.appbrand.jsapi.c9;
import com.tencent.mm.plugin.appbrand.jsapi.d5;
import com.tencent.mm.plugin.appbrand.jsapi.ec;
import com.tencent.mm.plugin.appbrand.jsapi.g6;
import com.tencent.mm.plugin.appbrand.jsapi.ge;
import com.tencent.mm.plugin.appbrand.jsapi.i6;
import com.tencent.mm.plugin.appbrand.jsapi.ic;
import com.tencent.mm.plugin.appbrand.jsapi.k5;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import com.tencent.mm.plugin.appbrand.jsapi.m8;
import com.tencent.mm.plugin.appbrand.jsapi.mc;
import com.tencent.mm.plugin.appbrand.jsapi.media.a4;
import com.tencent.mm.plugin.appbrand.jsapi.media.e7;
import com.tencent.mm.plugin.appbrand.jsapi.media.l6;
import com.tencent.mm.plugin.appbrand.jsapi.media.s5;
import com.tencent.mm.plugin.appbrand.jsapi.nc;
import com.tencent.mm.plugin.appbrand.jsapi.o6;
import com.tencent.mm.plugin.appbrand.jsapi.o8;
import com.tencent.mm.plugin.appbrand.jsapi.p3;
import com.tencent.mm.plugin.appbrand.jsapi.p6;
import com.tencent.mm.plugin.appbrand.jsapi.pa;
import com.tencent.mm.plugin.appbrand.jsapi.pay.k2;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import com.tencent.mm.plugin.appbrand.jsapi.r6;
import com.tencent.mm.plugin.appbrand.jsapi.s3;
import com.tencent.mm.plugin.appbrand.jsapi.t4;
import com.tencent.mm.plugin.appbrand.jsapi.t8;
import com.tencent.mm.plugin.appbrand.jsapi.td;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import com.tencent.mm.plugin.appbrand.jsapi.u8;
import com.tencent.mm.plugin.appbrand.jsapi.ua;
import com.tencent.mm.plugin.appbrand.jsapi.v6;
import com.tencent.mm.plugin.appbrand.jsapi.vc;
import com.tencent.mm.plugin.appbrand.jsapi.w9;
import com.tencent.mm.plugin.appbrand.jsapi.y9;
import com.tencent.mm.plugin.appbrand.jsapi.yd;
import com.tencent.mm.plugin.appbrand.jsapi.z7;
import com.tencent.mm.plugin.appbrand.launching.rc;
import com.tencent.mm.plugin.backup.roambackup.u0;
import com.tencent.mm.plugin.exdevice.model.n3;
import com.tencent.mm.plugin.fav.ui.bc;
import com.tencent.mm.plugin.fav.ui.y2;
import com.tencent.mm.plugin.finder.service.a3;
import com.tencent.mm.plugin.finder.service.m3;
import com.tencent.mm.plugin.finder.service.p4;
import com.tencent.mm.plugin.finder.service.w4;
import com.tencent.mm.plugin.finder.storage.bd0;
import com.tencent.mm.plugin.fts.ui.k3;
import com.tencent.mm.plugin.game.a1;
import com.tencent.mm.plugin.game.z1;
import com.tencent.mm.plugin.magicbrush.e5;
import com.tencent.mm.plugin.magicbrush.f6;
import com.tencent.mm.plugin.magicbrush.h5;
import com.tencent.mm.plugin.magicbrush.h6;
import com.tencent.mm.plugin.magicbrush.j6;
import com.tencent.mm.plugin.magicbrush.l5;
import com.tencent.mm.plugin.magicbrush.m6;
import com.tencent.mm.plugin.magicbrush.o5;
import com.tencent.mm.plugin.magicbrush.r5;
import com.tencent.mm.plugin.magicbrush.s4;
import com.tencent.mm.plugin.magicbrush.u6;
import com.tencent.mm.plugin.magicbrush.z5;
import com.tencent.mm.plugin.messenger.foundation.t1;
import com.tencent.mm.plugin.messenger.foundation.w1;
import com.tencent.mm.plugin.scanner.n1;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.zero.LoadNormsgJNIServiceProvider;
import com.tencent.mm.plugin.zero.LoadProtocolJNIServiceProvider;
import com.tencent.mm.plugin.zero.d1;
import com.tencent.mm.plugin.zero.o1;
import com.tencent.mm.pluginsdk.model.app.n5;
import com.tencent.mm.pluginsdk.model.app.w2;
import com.tencent.mm.pluginsdk.model.u1;
import com.tencent.mm.pluginsdk.ui.chat.d8;
import com.tencent.mm.sdk.platformtools.q5;
import com.tencent.mm.smiley.y1;
import com.tencent.mm.storage.m4;
import com.tencent.mm.udr.s0;
import com.tencent.mm.ui.chatting.cc;
import com.tencent.mm.ui.r8;
import com.tencent.mm.vfs.j7;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.soter.core.biometric.FaceManager;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import com.tencent.thumbplayer.core.player.TPNativePlayerInitConfig;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportParams;
import com.tencent.tmassistantsdk.common.TMAssistantDownloadSDKErrorCode;
import com.tencent.wcdb.FileUtils;
import com.tencent.wxmm.v2helper;
import cq2.l2;
import d80.m2;
import d80.s2;
import da3.m1;
import dv0.a2;
import dz0.b7;
import dz0.b8;
import dz0.cb;
import dz0.n7;
import dz0.q7;
import dz0.wa;
import dz0.y7;
import dz0.y8;
import dz0.z6;
import f12.u2;
import f74.c6;
import f74.d4;
import f74.k4;
import f74.x3;
import fj1.p0;
import fk2.g3;
import fl0.a7;
import fl0.b5;
import gu.b4;
import gu.j2;
import gx.f2;
import h21.o3;
import h90.f1;
import ia0.g1;
import ib1.v0;
import j61.d2;
import j61.i2;
import java.util.Iterator;
import js0.h8;
import js0.l8;
import js0.r7;
import ou.w0;
import ox0.v1;
import pa0.f4;
import pa0.g2;
import pa0.j3;
import pa0.l3;
import pa0.n4;
import pa0.r1;
import pb0.r3;
import pq3.q2;
import q90.a5;
import q90.c5;
import q90.o4;
import q90.q4;
import q90.u4;
import q90.w3;
import q90.y4;
import qw2.j1;
import rg.o0;
import rv2.z3;
import sb0.b2;
import sb0.b3;
import sb0.d3;
import sb0.f3;
import ur.p1;
import ux.t0;
import ux.z0;
import v52.i5;
import v52.z4;
import v80.c2;
import v80.r2;
import v80.t2;
import v80.v2;
import vi4.x0;
import ww.b1;
import ww.h1;
import ww.y0;
import xb0.e3;
import xb0.e4;
import xb0.i3;
import xb0.i4;
import xb0.n2;
import xb0.p2;
import xb0.q3;
import xb0.y3;
import xr.x1;
import xt.h2;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d */
    public int f18366d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f18366d < 1458;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f18366d;
        this.f18366d = i16 + 1;
        switch (i16) {
            case 0:
                return n7.INSTANCE;
            case 1:
                return q1.INSTANCE;
            case 2:
                return com.tencent.mm.feature.finder.live.d.INSTANCE;
            case 3:
                return hy.f.INSTANCE;
            case 4:
                return w4.INSTANCE;
            case 5:
                return kv1.f.INSTANCE;
            case 6:
                return xa.INSTANCE;
            case 7:
                return ri3.g.INSTANCE;
            case 8:
                return ht.g.INSTANCE;
            case 9:
                return m70.d.INSTANCE;
            case 10:
                return kq1.s.INSTANCE;
            case 11:
                return ea0.f.INSTANCE;
            case 12:
                return if3.j.INSTANCE;
            case 13:
                return g2.INSTANCE;
            case 14:
                return k3.INSTANCE;
            case 15:
                return uz.f.INSTANCE;
            case 16:
                return v4.INSTANCE;
            case 17:
                return p50.i.INSTANCE;
            case 18:
                return k00.g.INSTANCE;
            case 19:
                return br.r.INSTANCE;
            case 20:
                return x70.f.INSTANCE;
            case 21:
                return b2.INSTANCE;
            case 22:
                return l14.y.INSTANCE;
            case 23:
                return yt1.g.INSTANCE;
            case 24:
                return o0.INSTANCE;
            case 25:
                return n4.INSTANCE;
            case 26:
                return a70.f.INSTANCE;
            case 27:
                return com.tencent.mm.plugin.appbrand.appusage.x.INSTANCE;
            case 28:
                return xr.b.INSTANCE;
            case 29:
                return i1.INSTANCE;
            case 30:
                return wv.b.INSTANCE;
            case 31:
                return q90.h.INSTANCE;
            case 32:
                return e2.INSTANCE;
            case 33:
                return AccessibilityServiceProvider.INSTANCE;
            case 34:
                return kc0.l.INSTANCE;
            case 35:
                return no3.i.INSTANCE;
            case 36:
                return ma.INSTANCE;
            case 37:
                return tw2.b0.INSTANCE;
            case 38:
                return ap.o0.INSTANCE;
            case 39:
                return ug3.w.INSTANCE;
            case 40:
                return cs.d.INSTANCE;
            case 41:
                return qd3.r.INSTANCE;
            case 42:
                return tv.d0.INSTANCE;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                return t0.INSTANCE;
            case 44:
                return u1.INSTANCE;
            case 45:
                return xp4.r.INSTANCE;
            case 46:
                return com.tencent.mm.plugin.appbrand.jsruntime.t0.INSTANCE;
            case 47:
                return ht.l0.INSTANCE;
            case 48:
                return bb0.p.INSTANCE;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                return kb0.q.INSTANCE;
            case 50:
                return g3.INSTANCE;
            case 51:
                return na0.b0.INSTANCE;
            case 52:
                return kb0.o.INSTANCE;
            case 53:
                return pz4.h.INSTANCE;
            case 54:
                return z22.y.INSTANCE;
            case 55:
                return lo4.l.INSTANCE;
            case 56:
                return p0.INSTANCE;
            case s1.CTRL_INDEX /* 57 */:
                return js0.p0.INSTANCE;
            case 58:
                return rq3.q.INSTANCE;
            case a9.CTRL_INDEX /* 59 */:
                return m70.d0.INSTANCE;
            case 60:
                return q90.b.INSTANCE;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                return vt.o0.INSTANCE;
            case 62:
                return hk.f.INSTANCE;
            case 63:
                return bl4.v.INSTANCE;
            case 64:
                return s2.INSTANCE;
            case 65:
                return ww.o.INSTANCE;
            case 66:
                return qg3.k.INSTANCE;
            case 67:
                return u0.INSTANCE;
            case 68:
                return ia.INSTANCE;
            case 69:
                return ka5.h.INSTANCE;
            case 70:
                return a2.INSTANCE;
            case 71:
                return com.tencent.mm.feature.performance.s1.INSTANCE;
            case 72:
                return cc.t.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                return xr.p.INSTANCE;
            case 74:
                return p80.h0.INSTANCE;
            case 75:
                return s0.INSTANCE;
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                return yc4.x.INSTANCE;
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                return n3.INSTANCE;
            case m51.u.CTRL_INDEX /* 78 */:
                return e1.INSTANCE;
            case 79:
                return o1.INSTANCE;
            case 80:
                return l1.INSTANCE;
            case 81:
                return gj1.c.INSTANCE;
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                return z30.j.INSTANCE;
            case 83:
                return com.tencent.mm.feature.performance.scheduler.f.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
                return f1.INSTANCE;
            case k2.CTRL_INDEX /* 85 */:
                return ua0.f.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
                return xt.x.INSTANCE;
            case 87:
                return gz.h.INSTANCE;
            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                return f82.l0.INSTANCE;
            case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
                return d20.z.INSTANCE;
            case 90:
                return wa0.i0.INSTANCE;
            case PlayerException.EXCEPTION_IN_PREPARE /* 91 */:
                return b9.INSTANCE;
            case 92:
                return kp4.f.INSTANCE;
            case PlayerException.EXCEPTION_IN_PAUSE /* 93 */:
                return n5.INSTANCE;
            case 94:
                return WXGFJNIFeatureServiceProvider.INSTANCE;
            case PlayerException.EXCEPTION_IN_SEEK /* 95 */:
                return com.tencent.mm.plugin.appbrand.luggage.customize.x.INSTANCE;
            case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                return b73.g.INSTANCE;
            case PlayerException.EXCEPTION_IN_RELEASE /* 97 */:
                return x0.INSTANCE;
            case 98:
                return kv1.j.INSTANCE;
            case 99:
                return y80.f.INSTANCE;
            case 100:
                return ou.e1.INSTANCE;
            case 101:
                return av.k2.INSTANCE;
            case 102:
                return du.b0.INSTANCE;
            case 103:
                return m44.h.INSTANCE;
            case 104:
                return com.tencent.mm.plugin.biz.a0.INSTANCE;
            case 105:
                return o90.f.INSTANCE;
            case 106:
                return y3.INSTANCE;
            case 107:
                return cr.m.INSTANCE;
            case 108:
                return v1.INSTANCE;
            case 109:
                return gx.b2.INSTANCE;
            case 110:
                return b31.s.INSTANCE;
            case 111:
                return v94.z.INSTANCE;
            case 112:
                return l3.INSTANCE;
            case 113:
                return a1.INSTANCE;
            case 114:
                return xr.j.INSTANCE;
            case 115:
                return d20.x.INSTANCE;
            case 116:
                return cr.c0.INSTANCE;
            case 117:
                return ow2.j.INSTANCE;
            case 118:
                return wm1.p.INSTANCE;
            case 119:
                return f12.u1.INSTANCE;
            case 120:
                return com.tencent.mm.feature.emoji.s1.INSTANCE;
            case 121:
                return wb3.c0.INSTANCE;
            case 122:
                return pz4.p.INSTANCE;
            case 123:
                return y1.INSTANCE;
            case 124:
                return com.tencent.mm.booter.v.INSTANCE;
            case 125:
                return fy.q.INSTANCE;
            case 126:
                return GIFJNIFactoryFeatureServiceProvider.INSTANCE;
            case 127:
                return ca4.u.INSTANCE;
            case 128:
                return xt.p.INSTANCE;
            case 129:
                return r5.INSTANCE;
            case 130:
                return y40.m.INSTANCE;
            case 131:
                return ht.n0.INSTANCE;
            case 132:
                return v0.INSTANCE;
            case 133:
                return jk.h.INSTANCE;
            case 134:
                return mh3.a0.INSTANCE;
            case 135:
                return b5.INSTANCE;
            case 136:
                return um0.u.INSTANCE;
            case 137:
                return com.tencent.mm.plugin.datareport.flutter.g.INSTANCE;
            case 138:
                return g5.INSTANCE;
            case 139:
                return k05.e.INSTANCE;
            case 140:
                return dq1.l.INSTANCE;
            case 141:
                return k4.INSTANCE;
            case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
                return en.b.INSTANCE;
            case TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER /* 143 */:
                return h21.e0.INSTANCE;
            case 144:
                return ha4.h0.INSTANCE;
            case 145:
                return f73.i1.INSTANCE;
            case 146:
                return au1.o.INSTANCE;
            case 147:
                return dc0.r.INSTANCE;
            case 148:
                return at2.j.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.u1.CTRL_INDEX /* 149 */:
                return q3.INSTANCE;
            case 150:
                return ho1.i0.INSTANCE;
            case 151:
                return d80.g2.INSTANCE;
            case 152:
                return com.tencent.mm.plugin.scanner.v0.INSTANCE;
            case ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS /* 153 */:
                return x50.j0.INSTANCE;
            case 154:
                return vt.s0.INSTANCE;
            case 155:
                return l50.p.INSTANCE;
            case 156:
                return h2.INSTANCE;
            case 157:
                return r0.INSTANCE;
            case 158:
                return o4.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX /* 159 */:
                return sx.k.INSTANCE;
            case 160:
                return qz.j.INSTANCE;
            case 161:
                return q40.p0.INSTANCE;
            case 162:
                return v80.k2.INSTANCE;
            case 163:
                return hh3.g.INSTANCE;
            case 164:
                return c90.g.INSTANCE;
            case 165:
                return yb1.m.INSTANCE;
            case 166:
                return hc0.k.INSTANCE;
            case TPPixelFormat.TP_PIX_FMT_MEDIACODEC /* 167 */:
                return sm3.n.INSTANCE;
            case x61.r0.CTRL_INDEX /* 168 */:
                return i4.INSTANCE;
            case x61.r.CTRL_INDEX /* 169 */:
                return x10.b0.INSTANCE;
            case 170:
                return hv4.m.INSTANCE;
            case 171:
                return qw.r.INSTANCE;
            case 172:
                return em.b.INSTANCE;
            case e41.t.CTRL_INDEX /* 173 */:
                return pq3.e.INSTANCE;
            case 174:
                return nt0.y.INSTANCE;
            case 175:
                return w0.INSTANCE;
            case 176:
                return h90.c.INSTANCE;
            case 177:
                return lo1.g.INSTANCE;
            case 178:
                return uk0.p.INSTANCE;
            case 179:
                return com.tencent.mm.plugin.appbrand.widget.recent.p0.INSTANCE;
            case 180:
                return c1.INSTANCE;
            case 181:
                return h90.a1.INSTANCE;
            case 182:
                return com.tencent.mm.modelavatar.d.INSTANCE;
            case 183:
                return com.tencent.mm.feature.emoji.g2.INSTANCE;
            case 184:
                return com.tencent.mm.plugin.expt.pageflow.m.INSTANCE;
            case 185:
                return ip1.d0.INSTANCE;
            case 186:
                return n2.INSTANCE;
            case 187:
                return h90.o0.INSTANCE;
            case 188:
                return rf0.j.INSTANCE;
            case 189:
                return com.tencent.mm.plugin.appbrand.report.m.INSTANCE;
            case 190:
                return xt.d.INSTANCE;
            case 191:
                return sh4.f.INSTANCE;
            case 192:
                return av.q.INSTANCE;
            case 193:
                return b1.INSTANCE;
            case 194:
                return m13.k.INSTANCE;
            case 195:
                return kl0.l0.INSTANCE;
            case 196:
                return n1.INSTANCE;
            case 197:
                return va.INSTANCE;
            case j61.b1.CTRL_INDEX /* 198 */:
                return f12.n2.INSTANCE;
            case 199:
                return com.tencent.mm.plugin.game.i0.INSTANCE;
            case 200:
                return nt0.j0.INSTANCE;
            case 201:
                return o2.INSTANCE;
            case 202:
                return x10.f0.INSTANCE;
            case 203:
                return so3.s.INSTANCE;
            case 204:
                return LoadNormsgJNIServiceProvider.INSTANCE;
            case 205:
                return il.c.INSTANCE;
            case 206:
                return v00.t.INSTANCE;
            case 207:
                return com.tencent.mm.plugin.messenger.foundation.c.INSTANCE;
            case 208:
                return m70.g0.INSTANCE;
            case 209:
                return h8.INSTANCE;
            case 210:
                return mm1.c.INSTANCE;
            case 211:
                return r3.INSTANCE;
            case 212:
                return ku4.g.INSTANCE;
            case 213:
                return xa0.i0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX /* 214 */:
                return com.tencent.mm.feature.emoji.a2.INSTANCE;
            case 215:
                return y7.INSTANCE;
            case 216:
                return gx.q1.INSTANCE;
            case 217:
                return com.tencent.mm.plugin.appbrand.appstorage.w0.INSTANCE;
            case 218:
                return com.tencent.mm.plugin.appbrand.v8_snapshot.e2.INSTANCE;
            case 219:
                return f6.INSTANCE;
            case 220:
                return wb3.y.INSTANCE;
            case TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP /* 221 */:
                return nc0.v.INSTANCE;
            case 222:
                return z0.INSTANCE;
            case 223:
                return w3.INSTANCE;
            case 224:
                return j1.INSTANCE;
            case 225:
                return r1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.contact.j.CTRL_INDEX /* 226 */:
                return v52.l1.INSTANCE;
            case 227:
                return b7.INSTANCE;
            case la.CTRL_INDEX /* 228 */:
                return com.tencent.mm.pluginsdk.model.a2.INSTANCE;
            case 229:
                return q90.m.INSTANCE;
            case x61.a1.CTRL_INDEX /* 230 */:
                return com.tencent.mm.plugin.appbrand.backgroundrunning.n.INSTANCE;
            case x61.z0.CTRL_INDEX /* 231 */:
                return xt.n.INSTANCE;
            case x61.b0.CTRL_INDEX /* 232 */:
                return j3.INSTANCE;
            case 233:
                return da3.n2.INSTANCE;
            case 234:
                return g1.INSTANCE;
            case 235:
                return v80.v1.INSTANCE;
            case i6.CTRL_INDEX /* 236 */:
                return wk4.p.INSTANCE;
            case 237:
                return com.tencent.mm.plugin.ipcall.model.t.INSTANCE;
            case 238:
                return s85.u1.INSTANCE;
            case 239:
                return com.tencent.mm.plugin.appbrand.appusage.a2.INSTANCE;
            case 240:
                return xu1.x.INSTANCE;
            case 241:
                return hm.j0.INSTANCE;
            case 242:
                return m6.INSTANCE;
            case 243:
                return com.tencent.mm.plugin.dbbackup.g0.INSTANCE;
            case 244:
                return com.tencent.mm.plugin.messenger.foundation.w.INSTANCE;
            case 245:
                return f2.INSTANCE;
            case 246:
                return com.tencent.mm.feature.performance.b2.INSTANCE;
            case 247:
                return u40.p0.INSTANCE;
            case 248:
                return ll.q.INSTANCE;
            case mc.CTRL_INDEX /* 249 */:
                return rk3.k.INSTANCE;
            case 250:
                return bu2.f.INSTANCE;
            case 251:
                return px2.h2.INSTANCE;
            case 252:
                return cf1.r0.INSTANCE;
            case ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR /* 253 */:
                return com.tencent.mm.feature.emoji.t0.INSTANCE;
            case 254:
                return com.tencent.mm.plugin.fav.q.INSTANCE;
            case 255:
                return lr.b.INSTANCE;
            case 256:
                return wk4.u0.INSTANCE;
            case CdnLogic.kAppTypeFestivalImage /* 257 */:
                return ce3.t.INSTANCE;
            case CdnLogic.kAppTypeFestivalVideo /* 258 */:
                return p14.f.INSTANCE;
            case 259:
                return sf1.k.INSTANCE;
            case 260:
                return com.tencent.mm.feature.appbrand.support.b.INSTANCE;
            case 261:
                return kj1.e0.INSTANCE;
            case 262:
                return com.tencent.mm.plugin.appbrand.task.g.INSTANCE;
            case TPReportParams.LIVE_STEP_PLAY /* 263 */:
                return mf0.i.INSTANCE;
            case CdnLogic.kGroupNoticeCDNAppType /* 264 */:
                return ww.i.INSTANCE;
            case 265:
                return t1.INSTANCE;
            case 266:
                return com.tencent.mm.feature.finder.live.j1.INSTANCE;
            case 267:
                return v80.n2.INSTANCE;
            case 268:
                return cf1.g0.INSTANCE;
            case 269:
                return x50.n0.INSTANCE;
            case 270:
                return xr.d.INSTANCE;
            case v51.b.CTRL_INDEX /* 271 */:
                return v80.b.INSTANCE;
            case 272:
                return f80.n.INSTANCE;
            case x51.f.CTRL_INDEX /* 273 */:
                return com.tencent.mm.plugin.appbrand.appusage.p0.INSTANCE;
            case 274:
                return bi4.f.INSTANCE;
            case CdnLogic.kAppTypeTingImage /* 275 */:
                return n40.m.INSTANCE;
            case 276:
                return vt0.c.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.bio.soter.k.CTRL_INDEX /* 277 */:
                return com.tencent.mm.feature.finder.live.n5.INSTANCE;
            case 278:
                return w90.f.INSTANCE;
            case 279:
                return com.tencent.mm.plugin.offline.e0.INSTANCE;
            case CdnLogic.kAppTypeNewLife /* 280 */:
                return my2.y.INSTANCE;
            case 281:
                return as.t.INSTANCE;
            case 282:
                return la4.q.INSTANCE;
            case yd.CTRL_INDEX /* 283 */:
                return e3.INSTANCE;
            case d2.CTRL_INDEX /* 284 */:
                return h80.q.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.e2.CTRL_INDEX /* 285 */:
                return el4.s.INSTANCE;
            case t4.CTRL_INDEX /* 286 */:
                return com.tencent.mm.modelsimple.d.INSTANCE;
            case 287:
                return ap3.g.INSTANCE;
            case 288:
                return nt0.p0.INSTANCE;
            case 289:
                return cs.p0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX /* 290 */:
                return u75.o4.INSTANCE;
            case 291:
                return jd3.g.INSTANCE;
            case 292:
                return yf0.h.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.audio.c0.CTRL_INDEX /* 293 */:
                return al0.i.INSTANCE;
            case 294:
                return pl0.b.INSTANCE;
            case k1.CTRL_INDEX /* 295 */:
                return h43.m0.INSTANCE;
            case 296:
                return g40.f.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.audio.k0.CTRL_INDEX /* 297 */:
                return com.tencent.mm.plugin.appbrand.v8_snapshot.q.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.webview.t.CTRL_INDEX /* 298 */:
                return h1.INSTANCE;
            case 299:
                return yz.x.INSTANCE;
            case 300:
                return d80.k.INSTANCE;
            case 301:
                return vt.j0.INSTANCE;
            case 302:
                return iz.g.INSTANCE;
            case 303:
                return com.tencent.mm.plugin.zero.e.INSTANCE;
            case 304:
                return ep4.m.INSTANCE;
            case 305:
                return cr.b.INSTANCE;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET /* 306 */:
                return com.tencent.mm.plugin.multitalk.model.f2.INSTANCE;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE /* 307 */:
                return gp.f.INSTANCE;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR /* 308 */:
                return ou.k1.INSTANCE;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL /* 309 */:
                return o30.t.INSTANCE;
            case 310:
                return kw.r.INSTANCE;
            case 311:
                return d10.l.INSTANCE;
            case 312:
                return com.tencent.mm.plugin.fts.logic.j3.INSTANCE;
            case 313:
                return x35.h0.INSTANCE;
            case 314:
                return d80.u1.INSTANCE;
            case e81.n.CTRL_INDEX /* 315 */:
                return tk0.b0.INSTANCE;
            case e81.e.CTRL_INDEX /* 316 */:
                return nc0.e0.INSTANCE;
            case e81.j.CTRL_INDEX /* 317 */:
                return v80.a2.INSTANCE;
            case e81.f.CTRL_INDEX /* 318 */:
                return g11.h.INSTANCE;
            case 319:
                return o53.t.INSTANCE;
            case km.f31538e /* 320 */:
                return pa0.v1.INSTANCE;
            case 321:
                return com.tencent.mm.plugin.appbrand.app.a9.INSTANCE;
            case 322:
                return com.tencent.mm.feature.appbrand.support.f0.INSTANCE;
            case ge.CTRL_INDEX /* 323 */:
                return ll4.c.INSTANCE;
            case p3.CTRL_INDEX /* 324 */:
                return w1.INSTANCE;
            case 325:
                return x50.p0.INSTANCE;
            case 326:
                return x03.l0.INSTANCE;
            case 327:
                return na0.d0.INSTANCE;
            case 328:
                return sb0.o2.INSTANCE;
            case 329:
                return x2.INSTANCE;
            case 330:
                return d80.b.INSTANCE;
            case 331:
                return bl4.x.INSTANCE;
            case 332:
                return i11.b.INSTANCE;
            case 333:
                return com.tencent.mm.plugin.appbrand.utils.l.INSTANCE;
            case 334:
                return j7.INSTANCE;
            case 335:
                return y0.INSTANCE;
            case 336:
                return f91.l.INSTANCE;
            case 337:
                return pn.b.INSTANCE;
            case 338:
                return s4.INSTANCE;
            case 339:
                return m3.INSTANCE;
            case 340:
                return ta0.x.INSTANCE;
            case 341:
                return hu0.e3.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.coverview.n.CTRL_INDEX /* 342 */:
                return ti1.r1.INSTANCE;
            case q51.t1.CTRL_INDEX /* 343 */:
                return q40.h0.INSTANCE;
            case 344:
                return pb0.n3.INSTANCE;
            case 345:
                return kl0.r0.INSTANCE;
            case u51.q.CTRL_INDEX /* 346 */:
                return e5.INSTANCE;
            case u51.a0.CTRL_INDEX /* 347 */:
                return gu.b.INSTANCE;
            case u51.p.CTRL_INDEX /* 348 */:
                return rw2.j0.INSTANCE;
            case 349:
                return ra.INSTANCE;
            case TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE /* 350 */:
                return c71.a2.INSTANCE;
            case 351:
                return wv.k.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.nfc.r.CTRL_INDEX /* 352 */:
                return com.tencent.mm.plugin.backup.roambackup.q1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.nfc.t.CTRL_INDEX /* 353 */:
                return zj.o.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.nfc.m.CTRL_INDEX /* 354 */:
                return ra3.i.INSTANCE;
            case 355:
                return z4.INSTANCE;
            case 356:
                return ce3.n.INSTANCE;
            case 357:
                return z75.f0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.nfc.j.CTRL_INDEX /* 358 */:
                return f12.s2.INSTANCE;
            case 359:
                return h74.z.INSTANCE;
            case v2helper.VOIP_ENC_HEIGHT_LV1 /* 360 */:
                return c90.t0.INSTANCE;
            case 361:
                return fc0.k.INSTANCE;
            case 362:
                return nm.l.INSTANCE;
            case 363:
                return c90.e.INSTANCE;
            case 364:
                return com.tencent.mm.plugin.websearch.n1.INSTANCE;
            case 365:
                return d1.INSTANCE;
            case 366:
                return g20.j.INSTANCE;
            case 367:
                return da.INSTANCE;
            case 368:
                return fj1.j0.INSTANCE;
            case 369:
                return xb0.k3.INSTANCE;
            case 370:
                return xw.m.INSTANCE;
            case 371:
                return f74.c.INSTANCE;
            case r41.e.CTRL_INDEX /* 372 */:
                return bl4.a0.INSTANCE;
            case r41.g.CTRL_INDEX /* 373 */:
                return y33.m.INSTANCE;
            case ADXml.AD_TURN_CARD_ANIMATION_TIME /* 374 */:
                return nb0.n.INSTANCE;
            case 375:
                return x1.INSTANCE;
            case 376:
                return dl4.p.INSTANCE;
            case 377:
                return a8.INSTANCE;
            case 378:
                return fn.k.INSTANCE;
            case 379:
                return i50.x.INSTANCE;
            case 380:
                return nr.b.INSTANCE;
            case 381:
                return u60.j.INSTANCE;
            case 382:
                return kw.n.INSTANCE;
            case 383:
                return com.tencent.mm.feature.finder.live.e5.INSTANCE;
            case 384:
                return xr.f.INSTANCE;
            case 385:
                return AccExptServiceProvider.INSTANCE;
            case 386:
                return c2.INSTANCE;
            case 387:
                return dj.n0.INSTANCE;
            case j61.s0.CTRL_INDEX /* 388 */:
                return c90.b1.INSTANCE;
            case j61.n1.CTRL_INDEX /* 389 */:
                return p4.INSTANCE;
            case 390:
                return b45.f6.INSTANCE;
            case 391:
                return na0.u.INSTANCE;
            case 392:
                return m1.INSTANCE;
            case 393:
                return c4.INSTANCE;
            case 394:
                return p80.v0.INSTANCE;
            case gd.d.CTRL_INDEX /* 395 */:
                return m2.INSTANCE;
            case 396:
                return hr2.f.INSTANCE;
            case 397:
                return nt.b.INSTANCE;
            case 398:
                return cr.e1.INSTANCE;
            case 399:
                return up3.z.INSTANCE;
            case 400:
                return la0.f.INSTANCE;
            case 401:
                return xt.r.INSTANCE;
            case 402:
                return gs.h.INSTANCE;
            case 403:
                return xb0.c4.INSTANCE;
            case 404:
                return av.d2.INSTANCE;
            case 405:
                return f20.g.INSTANCE;
            case 406:
                return mw2.g.INSTANCE;
            case 407:
                return so.i.INSTANCE;
            case 408:
                return c5.INSTANCE;
            case 409:
                return u30.t.INSTANCE;
            case 410:
                return q44.n.INSTANCE;
            case 411:
                return j51.g.INSTANCE;
            case 412:
                return nf1.h.INSTANCE;
            case 413:
                return com.tencent.mm.plugin.appbrand.backgroundfetch.u.INSTANCE;
            case 414:
                return it3.m.INSTANCE;
            case v2helper.EMethodOutputVolumeScaleEnable /* 415 */:
                return gw1.m.INSTANCE;
            case v2helper.EMethodEhanceHeadsetEC /* 416 */:
                return yw.b.INSTANCE;
            case 417:
                return com.tencent.mm.plugin.appbrand.app.b1.INSTANCE;
            case 418:
                return xr.t.INSTANCE;
            case 419:
                return xp4.u.INSTANCE;
            case v2helper.EMethodSetPlayerPreCorrectCofOn /* 420 */:
                return sv.i.INSTANCE;
            case v2helper.EMethodSetPlayerPreCorrectCofOff /* 421 */:
                return gu.u0.INSTANCE;
            case v2helper.EMethodOutputVolumeGainEnable /* 422 */:
                return b30.b.INSTANCE;
            case v2helper.EMethodSetNgStrength /* 423 */:
                return l2.INSTANCE;
            case v2helper.EMethodSetSpkEnhance /* 424 */:
                return com.tencent.mm.plugin.finder.service.u1.INSTANCE;
            case 425:
                return dv0.m1.INSTANCE;
            case v2helper.EMethodSetAgcRxOn /* 426 */:
                return dz0.e2.INSTANCE;
            case v2helper.EMethodPcMicLevel /* 427 */:
                return ud0.k.INSTANCE;
            case v2helper.EMethodSetIosMicAbCheckOn /* 428 */:
                return cs.h.INSTANCE;
            case v2helper.EMethodSetIosMicAbCheckOff /* 429 */:
                return nt0.u1.INSTANCE;
            case 430:
                return eq3.j0.INSTANCE;
            case 431:
                return k44.g.INSTANCE;
            case v2helper.EMethodSetSendToNetworkOn /* 432 */:
                return xb0.g3.INSTANCE;
            case v2helper.EMethodSetSendToNetworkOff /* 433 */:
                return nk0.q.INSTANCE;
            case 434:
                return ol4.g.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.y1.CTRL_INDEX /* 435 */:
                return eb0.b.INSTANCE;
            case r41.v.CTRL_INDEX /* 436 */:
                return ux.r.INSTANCE;
            case 437:
                return cs.b.INSTANCE;
            case 438:
                return com.tencent.mm.feature.appbrand.support.c2.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.g0.CTRL_INDEX /* 439 */:
                return xw.b.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.v.CTRL_INDEX /* 440 */:
                return j5.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1.CTRL_INDEX /* 441 */:
                return n40.o.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.CTRL_INDEX /* 442 */:
                return hw2.z.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1.CTRL_INDEX /* 443 */:
                return x03.n0.INSTANCE;
            case 444:
                return nz0.m.INSTANCE;
            case 445:
                return tk0.e0.INSTANCE;
            case 446:
                return k70.f.INSTANCE;
            case 447:
                return com.tencent.mm.plugin.magicbrush.j5.INSTANCE;
            case FileUtils.S_IRWXU /* 448 */:
                return y4.INSTANCE;
            case 449:
                return a15.b0.INSTANCE;
            case 450:
                return ox0.a2.INSTANCE;
            case 451:
                return v80.x1.INSTANCE;
            case 452:
                return q24.n.INSTANCE;
            case 453:
                return ur.r0.INSTANCE;
            case j61.r0.CTRL_INDEX /* 454 */:
                return er.f.INSTANCE;
            case TPNativePlayerInitConfig.QUEUE_STRING_HLS_DECRYPTION_PEM /* 455 */:
                return fj1.v0.INSTANCE;
            case 456:
                return com.tencent.mm.feature.emoji.ra.INSTANCE;
            case 457:
                return z90.o.INSTANCE;
            case 458:
                return n20.f.INSTANCE;
            case 459:
                return du.h0.INSTANCE;
            case 460:
                return fb3.f.INSTANCE;
            case 461:
                return bf3.f.INSTANCE;
            case 462:
                return a3.INSTANCE;
            case 463:
                return com.tencent.mm.feature.emoji.q1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.o1.CTRL_INDEX /* 464 */:
                return j2.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.k1.CTRL_INDEX /* 465 */:
                return wv.g.INSTANCE;
            case a6.CTRL_INDEX /* 466 */:
                return o52.u.INSTANCE;
            case 467:
                return com.tencent.mm.plugin.profile.n1.INSTANCE;
            case s51.p.CTRL_INDEX /* 468 */:
                return a7.INSTANCE;
            case y71.i.CTRL_INDEX /* 469 */:
                return f12.b1.INSTANCE;
            case 470:
                return com.tencent.mm.feature.emoji.a1.INSTANCE;
            case 471:
                return b3.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.sensor.u.CTRL_INDEX /* 472 */:
                return qw2.y0.INSTANCE;
            case 473:
                return k60.f.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.q.CTRL_INDEX /* 474 */:
                return wi2.p.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.x.CTRL_INDEX /* 475 */:
                return wm4.m2.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.advertise.e.CTRL_INDEX /* 476 */:
                return rj1.l.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.bio.face.e.CTRL_INDEX /* 477 */:
                return m70.h.INSTANCE;
            case 478:
                return gf4.h.INSTANCE;
            case v2helper.EMethodSetCarplayOff /* 479 */:
                return hz.b.INSTANCE;
            case 480:
                return p2.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.audio.h2.CTRL_INDEX /* 481 */:
                return com.tencent.mm.plugin.webview.ui.tools.liteappapi.k.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.g.CTRL_INDEX /* 482 */:
                return com.tencent.mm.plugin.fts.l0.INSTANCE;
            case 483:
                return vb3.h.INSTANCE;
            case 484:
                return fn.f.INSTANCE;
            case 485:
                return yi.r.INSTANCE;
            case 486:
                return p80.p0.INSTANCE;
            case 487:
                return sg1.v.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.sensor.z.CTRL_INDEX /* 488 */:
                return qf3.f.INSTANCE;
            case 489:
                return ca1.n2.INSTANCE;
            case 490:
                return com.tencent.mm.plugin.appbrand.luggage.customize.s.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.sensor.q.CTRL_INDEX /* 491 */:
                return dl0.k.INSTANCE;
            case q51.o.CTRL_INDEX /* 492 */:
                return com.tencent.mm.feature.wxpay.n.INSTANCE;
            case 493:
                return bl2.q.INSTANCE;
            case 494:
                return d20.d.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX /* 495 */:
                return b4.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX /* 496 */:
                return com.tencent.mm.feature.finder.live.a6.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.storage.l.CTRL_INDEX /* 497 */:
                return q0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.storage.m.CTRL_INDEX /* 498 */:
                return t91.d0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.storage.z.CTRL_INDEX /* 499 */:
                return com.tencent.mm.feature.emoji.m2.INSTANCE;
            case 500:
                return r00.j.INSTANCE;
            case 501:
                return ux.p0.INSTANCE;
            case 502:
                return i3.INSTANCE;
            case 503:
                return gv.k1.INSTANCE;
            case 504:
                return i60.n.INSTANCE;
            case 505:
                return com.tencent.mm.plugin.scanner.s0.INSTANCE;
            case 506:
                return a60.i.INSTANCE;
            case 507:
                return q40.n0.INSTANCE;
            case 508:
                return q90.j.INSTANCE;
            case 509:
                return av.h.INSTANCE;
            case x41.g.CTRL_INDEX /* 510 */:
                return z00.j.INSTANCE;
            case 511:
                return f3.INSTANCE;
            case 512:
                return com.tencent.mm.plugin.zero.a1.INSTANCE;
            case 513:
                return x34.i0.INSTANCE;
            case 514:
                return com.tencent.mm.plugin.appbrand.appcache.predownload.export.a1.INSTANCE;
            case 515:
                return qw4.l.INSTANCE;
            case i61.s.CTRL_INDEX /* 516 */:
                return e4.INSTANCE;
            case i61.c.CTRL_INDEX /* 517 */:
                return es1.l.INSTANCE;
            case i61.d1.CTRL_INDEX /* 518 */:
                return com.tencent.mm.plugin.game.luggage.i1.INSTANCE;
            case i61.e1.CTRL_INDEX /* 519 */:
                return js0.h0.INSTANCE;
            case 520:
                return b43.z0.INSTANCE;
            case 521:
                return com.tencent.mm.plugin.subapp.jdbiz.s.INSTANCE;
            case 522:
                return com.tencent.mm.plugin.appbrand.appstorage.l3.INSTANCE;
            case 523:
                return tw2.v.INSTANCE;
            case 524:
                return xr.r.INSTANCE;
            case 525:
                return com.tencent.mm.plugin.appbrand.app.u0.INSTANCE;
            case q51.x1.CTRL_INDEX /* 526 */:
                return com.tencent.mm.plugin.multitask.q1.INSTANCE;
            case u5.CTRL_INDEX /* 527 */:
                return com.tencent.mm.insane_statistic.b.INSTANCE;
            case 528:
                return o10.c0.INSTANCE;
            case u51.z.CTRL_INDEX /* 529 */:
                return com.tencent.mm.plugin.appbrand.jsapi.auth.entity.y.INSTANCE;
            case 530:
                return com.tencent.mm.plugin.appbrand.l0.INSTANCE;
            case 531:
                return com.tencent.mm.feature.emoji.c2.INSTANCE;
            case a4.CTRL_INDEX /* 532 */:
                return e34.i.INSTANCE;
            case j61.h2.CTRL_INDEX /* 533 */:
                return ps0.k.INSTANCE;
            case x61.x0.CTRL_INDEX /* 534 */:
                return com.tencent.luggage.sdk.customize.impl.m.INSTANCE;
            case x61.j0.CTRL_INDEX /* 535 */:
                return e50.l.INSTANCE;
            case 536:
                return nw.b.INSTANCE;
            case 537:
                return dk3.h.INSTANCE;
            case 538:
                return uu0.g.INSTANCE;
            case 539:
                return u3.INSTANCE;
            case TAVPlayer.VIDEO_PLAYER_WIDTH /* 540 */:
                return h80.o.INSTANCE;
            case 541:
                return v00.r.INSTANCE;
            case 542:
                return tg1.c.INSTANCE;
            case 543:
                return wh3.u.INSTANCE;
            case 544:
                return a5.INSTANCE;
            case 545:
                return q90.d.INSTANCE;
            case 546:
                return v80.e2.INSTANCE;
            case 547:
                return do1.e.INSTANCE;
            case 548:
                return ux.g1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.media.o4.CTRL_INDEX /* 549 */:
                return cc.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.contact.n0.CTRL_INDEX /* 550 */:
                return xe2.g.INSTANCE;
            case 551:
                return q40.j0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.c0.CTRL_INDEX /* 552 */:
                return s01.h.INSTANCE;
            case 553:
                return r2.INSTANCE;
            case 554:
                return ur.f1.INSTANCE;
            case q51.s1.CTRL_INDEX /* 555 */:
                return x34.g0.INSTANCE;
            case 556:
                return z3.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.lab.d.CTRL_INDEX /* 557 */:
                return gx4.n.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.lab.h.CTRL_INDEX /* 558 */:
                return yz.r.INSTANCE;
            case 559:
                return hz.l.INSTANCE;
            case 560:
                return u41.i.INSTANCE;
            case 561:
                return hr.b.INSTANCE;
            case 562:
                return jc3.k.INSTANCE;
            case 563:
                return q90.f.INSTANCE;
            case 564:
                return pz4.r.INSTANCE;
            case 565:
                return j6.INSTANCE;
            case 566:
                return cy0.o.INSTANCE;
            case 567:
                return nx.y0.INSTANCE;
            case 568:
                return n90.f.INSTANCE;
            case 569:
                return cr.k.INSTANCE;
            case 570:
                return p80.l0.INSTANCE;
            case 571:
                return cr.c1.INSTANCE;
            case 572:
                return ti1.o1.INSTANCE;
            case 573:
                return c90.y0.INSTANCE;
            case 574:
                return k.e.INSTANCE;
            case 575:
                return rh2.h.INSTANCE;
            case 576:
                return mz.p.INSTANCE;
            case j61.y1.CTRL_INDEX /* 577 */:
                return com.tencent.mm.plugin.zero.n0.INSTANCE;
            case 578:
                return eh3.j.INSTANCE;
            case i2.CTRL_INDEX /* 579 */:
                return com.tencent.mm.plugin.appbrand.jsapi.audio.h.INSTANCE;
            case 580:
                return b45.c0.INSTANCE;
            case 581:
                return com.tencent.mm.plugin.appbrand.task.preload.i.INSTANCE;
            case j61.i1.CTRL_INDEX /* 582 */:
                return w50.k.INSTANCE;
            case 583:
                return o3.INSTANCE;
            case j61.j2.CTRL_INDEX /* 584 */:
                return x84.g.INSTANCE;
            case gd.b.CTRL_INDEX /* 585 */:
                return m4.INSTANCE;
            case 586:
                return ca4.e0.INSTANCE;
            case 587:
                return fr.c.INSTANCE;
            case 588:
                return ia0.w0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.b0.CTRL_INDEX /* 589 */:
                return gb0.d.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.o1.CTRL_INDEX /* 590 */:
                return gz.d0.INSTANCE;
            case 591:
                return com.tencent.mm.plugin.appbrand.report.k2.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.fakenative.h.CTRL_INDEX /* 592 */:
                return ux.v0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.fakenative.f.CTRL_INDEX /* 593 */:
                return t93.h.INSTANCE;
            case 594:
                return xb0.r2.INSTANCE;
            case 595:
                return com.tencent.mm.plugin.game.luggage.g0.INSTANCE;
            case 596:
                return rg0.d.INSTANCE;
            case 597:
                return f80.j.INSTANCE;
            case 598:
                return xb0.a4.INSTANCE;
            case 599:
                return i50.v.INSTANCE;
            case 600:
                return q90.m4.INSTANCE;
            case 601:
                return f12.b2.INSTANCE;
            case 602:
                return g94.o.INSTANCE;
            case 603:
                return com.tencent.mm.plugin.appbrand.skyline.nativeview.u0.INSTANCE;
            case 604:
                return wa.INSTANCE;
            case 605:
                return o10.v.INSTANCE;
            case 606:
                return c71.f.INSTANCE;
            case 607:
                return tl1.u.INSTANCE;
            case SdkInfo.ErrCode.kErrCodeNotFound /* 608 */:
                return sb0.x1.INSTANCE;
            case SdkInfo.ErrCode.kErrCodeFormatUnSupport /* 609 */:
                return BSPatchJNIWrapperProvider.INSTANCE;
            case 610:
                return we3.p.INSTANCE;
            case 611:
                return xb0.x2.INSTANCE;
            case 612:
                return com.tencent.mm.feature.emoji.f.INSTANCE;
            case 613:
                return com.tencent.mm.plugin.appbrand.screenshot.m.INSTANCE;
            case 614:
                return y2.INSTANCE;
            case 615:
                return du.b.INSTANCE;
            case 616:
                return el4.p.INSTANCE;
            case 617:
                return rx0.j.INSTANCE;
            case y9.CTRL_INDEX /* 618 */:
                return com.tencent.mm.feature.appbrand.support.a2.INSTANCE;
            case aa.CTRL_INDEX /* 619 */:
                return r75.v0.INSTANCE;
            case 620:
                return ha.INSTANCE;
            case com.tencent.mm.plugin.appbrand.weishi.i.CTRL_INDEX /* 621 */:
                return k43.p.INSTANCE;
            case 622:
                return p80.j0.INSTANCE;
            case 623:
                return ny1.c.INSTANCE;
            case 624:
                return qd3.b.INSTANCE;
            case 625:
                return as.b.INSTANCE;
            case td.CTRL_INDEX /* 626 */:
                return p80.r0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.y4.CTRL_INDEX /* 627 */:
                return c3.INSTANCE;
            case 628:
                return fv0.c0.INSTANCE;
            case 629:
                return xr.h.INSTANCE;
            case 630:
                return rv2.q0.INSTANCE;
            case 631:
                return c6.INSTANCE;
            case 632:
                return com.tencent.mm.plugin.appbrand.v8_snapshot.u.INSTANCE;
            case 633:
                return z1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.offlinevoice.b.CTRL_INDEX /* 634 */:
                return wa0.v.INSTANCE;
            case g61.c.CTRL_INDEX /* 635 */:
                return pa0.g3.INSTANCE;
            case 636:
                return g7.INSTANCE;
            case 637:
                return hm.m0.INSTANCE;
            case 638:
                return gs.n.INSTANCE;
            case 639:
                return mu0.q.INSTANCE;
            case 640:
                return lx2.x.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch.g.CTRL_INDEX /* 641 */:
                return com.tencent.mm.plugin.appbrand.appcache.predownload.x0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.b9.CTRL_INDEX /* 642 */:
                return d60.f.INSTANCE;
            case c9.CTRL_INDEX /* 643 */:
                return iw2.s.INSTANCE;
            case 644:
                return com.tencent.mm.feature.appbrand.support.d0.INSTANCE;
            case 645:
                return ht.d.INSTANCE;
            case t51.l.CTRL_INDEX /* 646 */:
                return ib1.z0.INSTANCE;
            case a71.i.CTRL_INDEX /* 647 */:
                return b40.f.INSTANCE;
            case a71.b.CTRL_INDEX /* 648 */:
                return px2.p0.INSTANCE;
            case a71.j.CTRL_INDEX /* 649 */:
                return v52.c2.INSTANCE;
            case a71.c.CTRL_INDEX /* 650 */:
                return com.tencent.mm.pluginsdk.model.app.c3.INSTANCE;
            case z7.CTRL_INDEX /* 651 */:
                return zc1.g.INSTANCE;
            case r61.n.CTRL_INDEX /* 652 */:
                return com.tencent.mm.plugin.messenger.foundation.q1.INSTANCE;
            case r61.i.CTRL_INDEX /* 653 */:
                return k6.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch.c.CTRL_INDEX /* 654 */:
                return i50.t.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.t.CTRL_INDEX /* 655 */:
                return c90.w0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.i0.CTRL_INDEX /* 656 */:
                return lx0.n.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.z.CTRL_INDEX /* 657 */:
                return gx.h.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.q0.CTRL_INDEX /* 658 */:
                return fz0.g.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.j1.CTRL_INDEX /* 659 */:
                return com.tencent.mm.feature.appbrand.support.k.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.q1.CTRL_INDEX /* 660 */:
                return mz.r.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.n1.CTRL_INDEX /* 661 */:
                return gv.g0.INSTANCE;
            case 662:
                return ft2.g1.INSTANCE;
            case 663:
                return com.tencent.mm.plugin.multitalk.model.g3.INSTANCE;
            case 664:
                return gb0.u0.INSTANCE;
            case 665:
                return g31.i.INSTANCE;
            case i31.i.CTRL_INDEX /* 666 */:
                return g4.INSTANCE;
            case i31.a.CTRL_INDEX /* 667 */:
                return t75.m.INSTANCE;
            case i31.n.CTRL_INDEX /* 668 */:
                return gb0.y0.INSTANCE;
            case i31.h.CTRL_INDEX /* 669 */:
                return t51.t.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.e0.CTRL_INDEX /* 670 */:
                return a15.b.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.v0.CTRL_INDEX /* 671 */:
                return ur.c.INSTANCE;
            case 672:
                return o30.x.INSTANCE;
            case 673:
                return rj1.b.INSTANCE;
            case 674:
                return com.tencent.mm.plugin.appbrand.app.l1.INSTANCE;
            case 675:
                return com.tencent.mm.plugin.appbrand.appcache.predownload.export.d0.INSTANCE;
            case 676:
                return pb0.u1.INSTANCE;
            case 677:
                return l50.n.INSTANCE;
            case ua.CTRL_INDEX /* 678 */:
                return nb0.r.INSTANCE;
            case 679:
                return cf4.x.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.h0.CTRL_INDEX /* 680 */:
                return da4.i.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.x.CTRL_INDEX /* 681 */:
                return com.tencent.mm.feature.emoji.a0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.i1.CTRL_INDEX /* 682 */:
                return vt.l0.INSTANCE;
            case 683:
                return j13.o.INSTANCE;
            case j61.f.CTRL_INDEX /* 684 */:
                return o5.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch.k.CTRL_INDEX /* 685 */:
                return q2.INSTANCE;
            case u61.o.CTRL_INDEX /* 686 */:
                return com.tencent.mm.plugin.magicbrush.z4.INSTANCE;
            case u61.t.CTRL_INDEX /* 687 */:
                return uk0.j.INSTANCE;
            case j31.e.CTRL_INDEX /* 688 */:
                return cb.INSTANCE;
            case 689:
                return xt.d0.INSTANCE;
            case q51.w1.CTRL_INDEX /* 690 */:
                return a90.t.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.j1.CTRL_INDEX /* 691 */:
                return com.tencent.mm.plugin.appbrand.app.y9.INSTANCE;
            case 692:
                return u03.f.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.v.CTRL_INDEX /* 693 */:
                return ca1.r1.INSTANCE;
            case 694:
                return hy2.c0.INSTANCE;
            case 695:
                return com.tencent.mm.modelstat.z0.INSTANCE;
            case 696:
                return ox0.k2.INSTANCE;
            case 697:
                return m53.w.INSTANCE;
            case 698:
                return gm1.v0.INSTANCE;
            case SdkInfo.ErrCode.kErrCodeEnd /* 699 */:
                return u2.INSTANCE;
            case 700:
                return v80.i2.INSTANCE;
            case 701:
                return ax.e.INSTANCE;
            case 702:
                return gr1.g.INSTANCE;
            case 703:
                return cs.v0.INSTANCE;
            case 704:
                return p7.INSTANCE;
            case 705:
                return zi3.m.INSTANCE;
            case 706:
                return com.tencent.mm.pluginsdk.forward.o.INSTANCE;
            case 707:
                return ra1.t.INSTANCE;
            case 708:
                return a15.d0.INSTANCE;
            case 709:
                return lh3.k.INSTANCE;
            case 710:
                return com.tencent.mm.plugin.appbrand.app.a0.INSTANCE;
            case 711:
                return com.tencent.mm.plugin.finder.service.s4.INSTANCE;
            case 712:
                return s02.l.INSTANCE;
            case 713:
                return ac1.e0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.v0.CTRL_INDEX /* 714 */:
                return v01.s.INSTANCE;
            case 715:
                return ur.e.INSTANCE;
            case 716:
                return com.tencent.mm.plugin.appbrand.trade.c.INSTANCE;
            case 717:
                return mo2.l.INSTANCE;
            case 718:
                return sd3.h.INSTANCE;
            case 719:
                return ov0.h.INSTANCE;
            case TAVExporter.VIDEO_EXPORT_WIDTH /* 720 */:
                return q90.k4.INSTANCE;
            case 721:
                return so3.a0.INSTANCE;
            case 722:
                return bw.h.INSTANCE;
            case 723:
                return zy.e.INSTANCE;
            case 724:
                return i60.r.INSTANCE;
            case 725:
                return av.c.INSTANCE;
            case 726:
                return x10.j0.INSTANCE;
            case 727:
                return ur.y0.INSTANCE;
            case 728:
                return c90.u0.INSTANCE;
            case 729:
                return bu0.d1.INSTANCE;
            case TMAssistantDownloadSDKErrorCode.DownloadSDKErrorCode_SPACE_NOT_ENOUGH /* 730 */:
                return pb0.m2.INSTANCE;
            case 731:
                return hw.b.INSTANCE;
            case TMAssistantDownloadSDKErrorCode.DownloadSDKErrorCode_CLIENT_PROTOCOL_EXCEPTION /* 732 */:
                return ia0.c1.INSTANCE;
            case 733:
                return nt1.a0.INSTANCE;
            case v81.a.CTRL_INDEX /* 734 */:
                return l20.f.INSTANCE;
            case v81.b.CTRL_INDEX /* 735 */:
                return dl4.w.INSTANCE;
            case o81.b.CTRL_INDEX /* 736 */:
                return gx.d2.INSTANCE;
            case o81.c.CTRL_INDEX /* 737 */:
                return a10.b.INSTANCE;
            case 738:
                return sa3.o.INSTANCE;
            case 739:
                return xp4.g4.INSTANCE;
            case 740:
                return com.tencent.mm.feature.emoji.u1.INSTANCE;
            case 741:
                return sy3.k0.INSTANCE;
            case 742:
                return nx.b1.INSTANCE;
            case 743:
                return pa0.q3.INSTANCE;
            case 744:
                return ht.r0.INSTANCE;
            case 745:
                return q90.s4.INSTANCE;
            case 746:
                return ir4.i.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.i4.CTRL_INDEX /* 747 */:
                return d8.INSTANCE;
            case com.tencent.mm.plugin.appbrand.ad.jsapi.u.CTRL_INDEX /* 748 */:
                return com.tencent.mm.model.newabtest.u.INSTANCE;
            case com.tencent.mm.plugin.appbrand.ad.jsapi.d.CTRL_INDEX /* 749 */:
                return qw.p.INSTANCE;
            case 750:
                return vl.d.INSTANCE;
            case 751:
                return m01.n.INSTANCE;
            case 752:
                return ur2.g.INSTANCE;
            case 753:
                return hp3.l.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.s0.CTRL_INDEX /* 754 */:
                return qz.l.INSTANCE;
            case ac.CTRL_INDEX /* 755 */:
                return com.tencent.mm.feature.appbrand.support.e2.INSTANCE;
            case com.tencent.mm.plugin.appbrand.ad.jsapi.t.CTRL_INDEX /* 756 */:
                return bo3.k.INSTANCE;
            case com.tencent.mm.plugin.appbrand.ad.jsapi.w.CTRL_INDEX /* 757 */:
                return vt.q0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.ad.jsapi.v.CTRL_INDEX /* 758 */:
                return q90.c4.INSTANCE;
            case 759:
                return v52.w4.INSTANCE;
            case 760:
                return bp1.h.INSTANCE;
            case 761:
                return nx.f1.INSTANCE;
            case 762:
                return g12.i.INSTANCE;
            case 763:
                return com.tencent.mm.plugin.appbrand.appusage.o.INSTANCE;
            case 764:
                return yz.t.INSTANCE;
            case 765:
                return com.tencent.mm.feature.finder.live.g5.INSTANCE;
            case 766:
                return HKOfflinePayServicesProvider.INSTANCE;
            case 767:
                return ia0.a1.INSTANCE;
            case 768:
                return com.tencent.mm.plugin.appbrand.jsapi.audio.p3.INSTANCE;
            case 769:
                return cz.g0.INSTANCE;
            case 770:
                return zx2.h.INSTANCE;
            case 771:
                return com.tencent.mm.plugin.ai.data.business.trigger.k.INSTANCE;
            case j61.u0.CTRL_INDEX /* 772 */:
                return qq2.i0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.d0.CTRL_INDEX /* 773 */:
                return qo4.s.INSTANCE;
            case 774:
                return zn3.k.INSTANCE;
            case 775:
                return com.tencent.mm.model.newabtest.c0.INSTANCE;
            case 776:
                return tl3.w.INSTANCE;
            case e41.h.CTRL_INDEX /* 777 */:
                return com.tencent.mm.plugin.appbrand.utils.v0.INSTANCE;
            case 778:
                return com.tencent.mm.plugin.finder.service.b1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.i1.CTRL_INDEX /* 779 */:
                return ti1.j.INSTANCE;
            case i61.u0.CTRL_INDEX /* 780 */:
                return q40.f1.INSTANCE;
            case i61.g1.CTRL_INDEX /* 781 */:
                return gx.o.INSTANCE;
            case 782:
                return com.tencent.mm.plugin.appbrand.backgroundfetch.n0.INSTANCE;
            case 783:
                return w20.f.INSTANCE;
            case 784:
                return zd0.i.INSTANCE;
            case q51.h.CTRL_INDEX /* 785 */:
                return rx2.g.INSTANCE;
            case q51.r1.CTRL_INDEX /* 786 */:
                return m02.k.INSTANCE;
            case l6.CTRL_INDEX /* 787 */:
                return com.tencent.mm.plugin.finder.extension.reddot.u1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.nfc.k.CTRL_INDEX /* 788 */:
                return wa0.x.INSTANCE;
            case c61.b0.CTRL_INDEX /* 789 */:
                return o94.t.INSTANCE;
            case c61.f.CTRL_INDEX /* 790 */:
                return ia0.u0.INSTANCE;
            case c61.r.CTRL_INDEX /* 791 */:
                return z5.INSTANCE;
            case c61.w.CTRL_INDEX /* 792 */:
                return i70.f.INSTANCE;
            case c61.g0.CTRL_INDEX /* 793 */:
                return rv2.f0.INSTANCE;
            case c61.d0.CTRL_INDEX /* 794 */:
                return e50.j.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.g.CTRL_INDEX /* 795 */:
                return xr.l.INSTANCE;
            case 796:
                return hd3.r.INSTANCE;
            case 797:
                return m70.f.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.n1.CTRL_INDEX /* 798 */:
                return v80.d.INSTANCE;
            case 799:
                return mo3.j.INSTANCE;
            case 800:
                return d01.l.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX /* 801 */:
                return qc4.b.INSTANCE;
            case 802:
                return up3.v.INSTANCE;
            case 803:
                return r8.INSTANCE;
            case 804:
                return gb0.j1.INSTANCE;
            case 805:
                return kl0.b.INSTANCE;
            case 806:
                return nc0.x.INSTANCE;
            case 807:
                return x50.l0.INSTANCE;
            case 808:
                return u34.n.INSTANCE;
            case 809:
                return if3.l.INSTANCE;
            case 810:
                return com.tencent.mm.booter.notification.d.INSTANCE;
            case 811:
                return h3.INSTANCE;
            case c61.l.CTRL_INDEX /* 812 */:
                return lo.i.INSTANCE;
            case c61.j.CTRL_INDEX /* 813 */:
                return d80.y1.INSTANCE;
            case c61.u.CTRL_INDEX /* 814 */:
                return zf0.m.INSTANCE;
            case e41.p.CTRL_INDEX /* 815 */:
                return WXHardCoderJNIImplProvider.INSTANCE;
            case 816:
                return cc.w.INSTANCE;
            case 817:
                return du.f0.INSTANCE;
            case 818:
                return z6.INSTANCE;
            case 819:
                return com.tencent.mm.app.plugin.p.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.d1.CTRL_INDEX /* 820 */:
                return a00.f.INSTANCE;
            case c61.h.CTRL_INDEX /* 821 */:
                return jl0.d.INSTANCE;
            case 822:
                return com.tencent.mm.modelimage.y1.INSTANCE;
            case 823:
                return l14.u.INSTANCE;
            case 824:
                return t2.INSTANCE;
            case 825:
                return r75.b.INSTANCE;
            case 826:
                return ra0.p.INSTANCE;
            case 827:
                return com.tencent.mm.feature.emoji.r0.INSTANCE;
            case 828:
                return h34.i.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.ra.CTRL_INDEX /* 829 */:
                return d80.w1.INSTANCE;
            case 830:
                return ht.b.INSTANCE;
            case 831:
                return u10.f.INSTANCE;
            case 832:
                return wf1.q.INSTANCE;
            case 833:
                return bu1.f.INSTANCE;
            case 834:
                return pw1.p.INSTANCE;
            case 835:
                return com.tencent.mm.udr.w0.INSTANCE;
            case 836:
                return com.tencent.mm.plugin.finder.service.x1.INSTANCE;
            case 837:
                return com.tencent.mm.ui.conversation.c2.INSTANCE;
            case 838:
                return lk0.d0.INSTANCE;
            case 839:
                return com.tencent.mm.plugin.websearch.t1.INSTANCE;
            case 840:
                return nt1.d.INSTANCE;
            case c61.n.CTRL_INDEX /* 841 */:
                return uy1.m.INSTANCE;
            case c61.p.CTRL_INDEX /* 842 */:
                return kq1.c.INSTANCE;
            case c61.s.CTRL_INDEX /* 843 */:
                return kz2.t.INSTANCE;
            case 844:
                return nl1.f.INSTANCE;
            case 845:
                return xo3.c.INSTANCE;
            case 846:
                return bl4.c.INSTANCE;
            case 847:
                return q90.a4.INSTANCE;
            case 848:
                return vi4.u.INSTANCE;
            case 849:
                return x01.k.INSTANCE;
            case 850:
                return sb0.h2.INSTANCE;
            case 851:
                return qr1.o.INSTANCE;
            case 852:
                return b00.h.INSTANCE;
            case p61.h.CTRL_INDEX /* 853 */:
                return ca4.l0.INSTANCE;
            case p61.q.CTRL_INDEX /* 854 */:
                return d9.INSTANCE;
            case 855:
                return pa0.b4.INSTANCE;
            case 856:
                return g50.f.INSTANCE;
            case q51.g0.CTRL_INDEX /* 857 */:
                return x34.u0.INSTANCE;
            case 858:
                return cx.b.INSTANCE;
            case 859:
                return com.tencent.mm.plugin.appbrand.ui.banner.d.INSTANCE;
            case q51.y1.CTRL_INDEX /* 860 */:
                return l73.r.INSTANCE;
            case g51.h.CTRL_INDEX /* 861 */:
                return mu.c.INSTANCE;
            case g51.j.CTRL_INDEX /* 862 */:
                return ht.p0.INSTANCE;
            case g51.l.CTRL_INDEX /* 863 */:
                return v52.v0.INSTANCE;
            case p61.i.CTRL_INDEX /* 864 */:
                return com.tencent.mm.modelavatar.d1.INSTANCE;
            case o8.CTRL_INDEX /* 865 */:
                return nx.v0.INSTANCE;
            case 866:
                return com.tencent.mm.plugin.expansions.m0.INSTANCE;
            case c51.a.CTRL_INDEX /* 867 */:
                return o10.x.INSTANCE;
            case v6.CTRL_INDEX /* 868 */:
                return bw.k.INSTANCE;
            case 869:
                return dc0.w.INSTANCE;
            case 870:
                return hm.u.INSTANCE;
            case 871:
                return ia0.s0.INSTANCE;
            case 872:
                return c10.f.INSTANCE;
            case 873:
                return cj4.f.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.auth.q0.CTRL_INDEX /* 874 */:
                return kj1.d.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.r3.CTRL_INDEX /* 875 */:
                return dx2.g.INSTANCE;
            case s3.CTRL_INDEX /* 876 */:
                return f4.INSTANCE;
            case i61.e0.CTRL_INDEX /* 877 */:
                return sb0.t2.INSTANCE;
            case 878:
                return bc.INSTANCE;
            case 879:
                return v80.g2.INSTANCE;
            case j61.w0.CTRL_INDEX /* 880 */:
                return com.tencent.mm.plugin.appbrand.debugger.t0.INSTANCE;
            case 881:
                return com.tencent.mm.plugin.game.u1.INSTANCE;
            case 882:
                return com.tencent.mm.plugin.game.o1.INSTANCE;
            case 883:
                return pa0.l2.INSTANCE;
            case 884:
                return br.t.INSTANCE;
            case 885:
                return com.tencent.mm.feature.appbrand.support.w.INSTANCE;
            case 886:
                return tv.z.INSTANCE;
            case 887:
                return com.tencent.mm.feature.performance.r.INSTANCE;
            case 888:
                return q4.INSTANCE;
            case q51.i.CTRL_INDEX /* 889 */:
                return OfflinePayTsmServicesProvider.INSTANCE;
            case q51.o1.CTRL_INDEX /* 890 */:
                return com.tencent.mm.feature.emoji.e2.INSTANCE;
            case q51.f2.CTRL_INDEX /* 891 */:
                return com.tencent.mm.feature.emoji.p0.INSTANCE;
            case q51.a2.CTRL_INDEX /* 892 */:
                return g20.l.INSTANCE;
            case q51.u.CTRL_INDEX /* 893 */:
                return yv0.y.INSTANCE;
            case 894:
                return b45.h0.INSTANCE;
            case y61.e.CTRL_INDEX /* 895 */:
                return z2.INSTANCE;
            case y61.h.CTRL_INDEX /* 896 */:
                return ty.b.INSTANCE;
            case y61.g.CTRL_INDEX /* 897 */:
                return yj4.y.INSTANCE;
            case y61.i.CTRL_INDEX /* 898 */:
                return ib0.n.INSTANCE;
            case y61.j.CTRL_INDEX /* 899 */:
                return fe1.s.INSTANCE;
            case 900:
                return sb0.r2.INSTANCE;
            case 901:
                return ww.n1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.lbs.r0.CTRL_INDEX /* 902 */:
                return w31.m.INSTANCE;
            case k51.f.CTRL_INDEX /* 903 */:
                return bf1.j.INSTANCE;
            case 904:
                return gx.u1.INSTANCE;
            case u8.CTRL_INDEX /* 905 */:
                return f5.INSTANCE;
            case k5.CTRL_INDEX /* 906 */:
                return fj1.d.INSTANCE;
            case 907:
                return gs.f.INSTANCE;
            case 908:
                return com.tencent.mm.pluginsdk.model.app.b1.INSTANCE;
            case 909:
                return ia0.i1.INSTANCE;
            case k51.e.CTRL_INDEX /* 910 */:
                return a20.f.INSTANCE;
            case KindaRealNameManagerImpl.REQUEST_CODE_AGREEMENTS /* 911 */:
                return fj1.m0.INSTANCE;
            case o41.a.CTRL_INDEX /* 912 */:
                return l90.f.INSTANCE;
            case 913:
                return ts.f.INSTANCE;
            case 914:
                return d80.i2.INSTANCE;
            case 915:
                return com.tencent.mm.pluginsdk.model.k0.INSTANCE;
            case g6.CTRL_INDEX /* 916 */:
                return vt.c.INSTANCE;
            case 917:
                return com.tencent.mm.plugin.announcement.x.INSTANCE;
            case 918:
                return cx2.g.INSTANCE;
            case 919:
                return nm4.s.INSTANCE;
            case 920:
                return com.tencent.mm.pluginsdk.model.s1.INSTANCE;
            case 921:
                return c30.l.INSTANCE;
            case 922:
                return av.b2.INSTANCE;
            case 923:
                return a15.f.INSTANCE;
            case 924:
                return wa0.g0.INSTANCE;
            case m8.CTRL_INDEX /* 925 */:
                return r70.f.INSTANCE;
            case 926:
                return com.tencent.mm.plugin.appbrand.appcache.h.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.z5.CTRL_INDEX /* 927 */:
                return f12.e1.INSTANCE;
            case v2helper.EMethodAudioRecordAction /* 928 */:
                return t20.j.INSTANCE;
            case v2helper.EMethodGetNetworkQuality /* 929 */:
                return q40.c1.INSTANCE;
            case 930:
                return z30.l.INSTANCE;
            case 931:
                return js0.p7.INSTANCE;
            case 932:
                return nt0.z1.INSTANCE;
            case 933:
                return gb0.b.INSTANCE;
            case z71.c.CTRL_INDEX /* 934 */:
                return GIFJNIFeatureServiceProvider.INSTANCE;
            case z71.b.CTRL_INDEX /* 935 */:
                return b54.k0.INSTANCE;
            case z71.d.CTRL_INDEX /* 936 */:
                return dm1.c.INSTANCE;
            case 937:
                return d00.g.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.lbs.h.CTRL_INDEX /* 938 */:
                return eq3.c0.INSTANCE;
            case 939:
                return oh3.w1.INSTANCE;
            case 940:
                return nt0.d0.INSTANCE;
            case 941:
                return sg4.k.INSTANCE;
            case 942:
                return f74.m8.INSTANCE;
            case 943:
                return xr2.d0.INSTANCE;
            case 944:
                return com.tencent.mm.feature.finder.live.c5.INSTANCE;
            case 945:
                return d80.i.INSTANCE;
            case 946:
                return com.tencent.mm.plugin.appbrand.backgroundfetch.y.INSTANCE;
            case 947:
                return m44.s1.INSTANCE;
            case 948:
                return ux.e.INSTANCE;
            case 949:
                return ui1.c.INSTANCE;
            case 950:
                return cm4.o.INSTANCE;
            case 951:
                return b12.b0.INSTANCE;
            case 952:
                return pq3.w4.INSTANCE;
            case 953:
                return n21.e.INSTANCE;
            case 954:
                return kb0.s.INSTANCE;
            case j61.h0.CTRL_INDEX /* 955 */:
                return i60.p.INSTANCE;
            case 956:
                return m44.l2.INSTANCE;
            case 957:
                return sa3.t.INSTANCE;
            case 958:
                return gb0.f1.INSTANCE;
            case 959:
                return av.n.INSTANCE;
            case TAVPlayer.VIDEO_PLAYER_HEIGHT /* 960 */:
                return vi4.u0.INSTANCE;
            case 961:
                return h6.INSTANCE;
            case 962:
                return com.tencent.mm.feature.wxpay.k.INSTANCE;
            case 963:
                return c30.j.INSTANCE;
            case 964:
                return ww.k1.INSTANCE;
            case 965:
                return xb0.b.INSTANCE;
            case 966:
                return u40.n0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.j.CTRL_INDEX /* 967 */:
                return a43.p.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.channels.r.CTRL_INDEX /* 968 */:
                return com.tencent.mm.feature.lite.n1.INSTANCE;
            case 969:
                return hy.d.INSTANCE;
            case 970:
                return com.tencent.mm.feature.performance.v1.INSTANCE;
            case 971:
                return com.tencent.mm.feature.emoji.m1.INSTANCE;
            case 972:
                return ec3.i.INSTANCE;
            case 973:
                return gx.w1.INSTANCE;
            case 974:
                return com.tencent.mm.feature.emoji.y1.INSTANCE;
            case 975:
                return sc3.i.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.w1.CTRL_INDEX /* 976 */:
                return gl0.o.INSTANCE;
            case 977:
                return u51.h0.INSTANCE;
            case 978:
                return fa.INSTANCE;
            case 979:
                return z90.s.INSTANCE;
            case 980:
                return com.tencent.mm.wexnet.b.INSTANCE;
            case 981:
                return gb0.a1.INSTANCE;
            case w9.CTRL_INDEX /* 982 */:
                return ba0.m.INSTANCE;
            case 983:
                return mu0.t.INSTANCE;
            case 984:
                return l5.INSTANCE;
            case 985:
                return com.tencent.mm.feature.emoji.v0.INSTANCE;
            case 986:
                return h90.i1.INSTANCE;
            case 987:
                return b60.j.INSTANCE;
            case r6.CTRL_INDEX /* 988 */:
                return pb0.i3.INSTANCE;
            case p6.CTRL_INDEX /* 989 */:
                return v52.g1.INSTANCE;
            case ic.CTRL_INDEX /* 990 */:
                return bb0.v.INSTANCE;
            case 991:
                return wb3.h0.INSTANCE;
            case 992:
                return com.tencent.mm.pluginsdk.res.downloader.model.f0.INSTANCE;
            case q51.z1.CTRL_INDEX /* 993 */:
                return i50.b.INSTANCE;
            case i61.f1.CTRL_INDEX /* 994 */:
                return i9.INSTANCE;
            case 995:
                return ib0.r.INSTANCE;
            case 996:
                return tv.b.INSTANCE;
            case 997:
                return j02.g.INSTANCE;
            case y61.f.CTRL_INDEX /* 998 */:
                return com.tencent.mm.plugin.voip_cs.model.h.INSTANCE;
            case 999:
                return c71.h.INSTANCE;
            case 1000:
                return w40.b.INSTANCE;
            case 1001:
                return b12.k.INSTANCE;
            case 1002:
                return l7.INSTANCE;
            case 1003:
                return cc.r.INSTANCE;
            case 1004:
                return q90.u3.INSTANCE;
            case 1005:
                return rj1.y0.INSTANCE;
            case 1006:
                return com.tencent.mm.plugin.finder.assist.k0.INSTANCE;
            case 1007:
                return jo1.w.INSTANCE;
            case 1008:
                return yf4.i.INSTANCE;
            case 1009:
                return xb0.g4.INSTANCE;
            case 1010:
                return com.tencent.mm.feature.emoji.i1.INSTANCE;
            case 1011:
                return o10.z.INSTANCE;
            case 1012:
                return com.tencent.mm.plugin.messenger.foundation.n.INSTANCE;
            case 1013:
                return bu.b.INSTANCE;
            case 1014:
                return ed0.j.INSTANCE;
            case 1015:
                return com.tencent.mm.plugin.game.r1.INSTANCE;
            case 1016:
                return gx.s1.INSTANCE;
            case 1017:
                return com.tencent.mm.plugin.appbrand.appcache.predownload.export.p0.INSTANCE;
            case 1018:
                return j00.q.INSTANCE;
            case TXLiveConstants.PUSH_EVT_ROOM_OUT /* 1019 */:
                return d43.t.INSTANCE;
            case TXLiveConstants.PUSH_EVT_ROOM_USERLIST /* 1020 */:
                return d80.e2.INSTANCE;
            case TXLiveConstants.PUSH_EVT_ROOM_NEED_REENTER /* 1021 */:
                return x50.f0.INSTANCE;
            case TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED /* 1022 */:
                return yc2.i0.INSTANCE;
            case 1023:
                return r7.INSTANCE;
            case 1024:
                return com.tencent.mm.feature.emoji.s3.INSTANCE;
            case 1025:
                return js0.n7.INSTANCE;
            case 1026:
                return j73.g.INSTANCE;
            case 1027:
                return com.tencent.mm.plugin.biz.c.INSTANCE;
            case 1028:
                return com.tencent.mm.plugin.appbrand.backgroundfetch.j0.INSTANCE;
            case 1029:
                return com.tencent.mm.feature.performance.y4.INSTANCE;
            case i51.c.CTRL_INDEX /* 1030 */:
                return com.tencent.mm.feature.emoji.n0.INSTANCE;
            case 1031:
                return com.tencent.mm.feature.appbrand.support.a0.INSTANCE;
            case 1032:
                return ur.v0.INSTANCE;
            case 1033:
                return gz.k.INSTANCE;
            case 1034:
                return vx2.r.INSTANCE;
            case 1035:
                return jx.f.INSTANCE;
            case 1036:
                return ll2.j.INSTANCE;
            case 1037:
                return com.tencent.mm.feature.finder.live.b.INSTANCE;
            case 1038:
                return sy4.g.INSTANCE;
            case i51.h.CTRL_INDEX /* 1039 */:
                return g63.s.INSTANCE;
            case 1040:
                return xw2.l.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.auth.v1.CTRL_INDEX /* 1041 */:
                return o94.b0.INSTANCE;
            case 1042:
                return xr2.n0.INSTANCE;
            case 1043:
                return f73.i2.INSTANCE;
            case 1044:
                return oc4.c0.INSTANCE;
            case 1045:
                return com.tencent.mm.plugin.appbrand.app.t.INSTANCE;
            case 1046:
                return com.tencent.mm.modelsimple.v.INSTANCE;
            case 1047:
                return f90.f.INSTANCE;
            case 1048:
                return f12.z0.INSTANCE;
            case 1049:
                return com.tencent.mm.plugin.game.commlib.r.INSTANCE;
            case pa.CTRL_INDEX /* 1050 */:
                return com.tencent.mm.plugin.appbrand.app.w.INSTANCE;
            case 1051:
                return o53.c.INSTANCE;
            case 1052:
                return mo2.j.INSTANCE;
            case 1053:
                return com.tencent.mm.booter.notification.b0.INSTANCE;
            case 1054:
                return ug3.u.INSTANCE;
            case 1055:
                return wm4.x2.INSTANCE;
            case u51.s.CTRL_INDEX /* 1056 */:
                return rc.INSTANCE;
            case 1057:
                return du.d0.INSTANCE;
            case 1058:
                return q40.t0.INSTANCE;
            case e41.n.CTRL_INDEX /* 1059 */:
                return com.tencent.mm.feature.emoji.w3.INSTANCE;
            case w51.d.CTRL_INDEX /* 1060 */:
                return com.tencent.mm.insane_statistic.n.INSTANCE;
            case 1061:
                return u40.v.INSTANCE;
            case 1062:
                return x10.d0.INSTANCE;
            case 1063:
                return com.tencent.mm.plugin.appbrand.appcache.d8.INSTANCE;
            case 1064:
                return u75.z0.INSTANCE;
            case 1065:
                return b45.e0.INSTANCE;
            case 1066:
                return xr.n.INSTANCE;
            case 1067:
                return com.tencent.mm.plugin.facedetect.h.INSTANCE;
            case 1068:
                return lo4.p.INSTANCE;
            case 1069:
                return ss1.s.INSTANCE;
            case 1070:
                return a90.r0.INSTANCE;
            case 1071:
                return sv.p.INSTANCE;
            case 1072:
                return com.tencent.mm.plugin.webview.modeltools.b0.INSTANCE;
            case 1073:
                return rr1.h.INSTANCE;
            case 1074:
                return z01.c.INSTANCE;
            case 1075:
                return u20.f.INSTANCE;
            case 1076:
                return ip1.c.INSTANCE;
            case i51.l.CTRL_INDEX /* 1077 */:
                return cc.b0.INSTANCE;
            case 1078:
                return pb0.f3.INSTANCE;
            case 1079:
                return com.tencent.mm.plugin.appbrand.app.j2.INSTANCE;
            case 1080:
                return com.tencent.mm.ui.transmit.recent.g.INSTANCE;
            case 1081:
                return com.tencent.mm.plugin.appbrand.screenshot.u.INSTANCE;
            case 1082:
                return as.x.INSTANCE;
            case o6.CTRL_INDEX /* 1083 */:
                return gj1.u.INSTANCE;
            case 1084:
                return com.tencent.mm.feature.avatar.l0.INSTANCE;
            case 1085:
                return e14.i.INSTANCE;
            case 1086:
                return ko3.l.INSTANCE;
            case 1087:
                return com.tencent.mm.feature.finder.live.l1.INSTANCE;
            case 1088:
                return a10.z0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.bluetooth.z.CTRL_INDEX /* 1089 */:
                return com.tencent.mm.plugin.sns.model.j5.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.bluetooth.h0.CTRL_INDEX /* 1090 */:
                return o10.e0.INSTANCE;
            case x31.b.CTRL_INDEX /* 1091 */:
                return ac1.c0.INSTANCE;
            case x31.j.CTRL_INDEX /* 1092 */:
                return com.tencent.mm.plugin.appbrand.jsruntime.y1.INSTANCE;
            case x31.g.CTRL_INDEX /* 1093 */:
                return v80.p2.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.bluetooth.v.CTRL_INDEX /* 1094 */:
                return vm3.e.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.channels.j.CTRL_INDEX /* 1095 */:
                return ea1.e.INSTANCE;
            case 1096:
                return fc3.o0.INSTANCE;
            case 1097:
                return com.tencent.mm.feature.performance.t.INSTANCE;
            case 1098:
                return p1.INSTANCE;
            case 1099:
                return g70.g.INSTANCE;
            case 1100:
                return w33.g.INSTANCE;
            case 1101:
                return ia0.m1.INSTANCE;
            case 1102:
                return me4.h1.INSTANCE;
            case 1103:
                return u51.j0.INSTANCE;
            case 1104:
                return t50.u.INSTANCE;
            case 1105:
                return jo4.f.INSTANCE;
            case 1106:
                return wk0.n.INSTANCE;
            case 1107:
                return xt.l.INSTANCE;
            case 1108:
                return kl0.u.INSTANCE;
            case 1109:
                return com.tencent.mm.feature.finder.live.l5.INSTANCE;
            case 1110:
                return a34.g.INSTANCE;
            case 1111:
                return y40.c.INSTANCE;
            case 1112:
                return vf2.m.INSTANCE;
            case 1113:
                return cx.d.INSTANCE;
            case 1114:
                return com.tencent.mm.plugin.magicbrush.u5.INSTANCE;
            case 1115:
                return v52.y2.INSTANCE;
            case 1116:
                return x50.h0.INSTANCE;
            case 1117:
                return com.tencent.mm.plugin.appbrand.app.m2.INSTANCE;
            case 1118:
                return we3.z.INSTANCE;
            case 1119:
                return x10.h0.INSTANCE;
            case 1120:
                return com.tencent.mm.plugin.messenger.foundation.z1.INSTANCE;
            case FaceManager.FACE_ACQUIRED_MULTI_FACE /* 1121 */:
                return u12.j.INSTANCE;
            case 1122:
                return t30.c.INSTANCE;
            case j51.a.CTRL_INDEX /* 1123 */:
                return u90.t.INSTANCE;
            case 1124:
                return com.tencent.mm.pluginsdk.model.app.j0.INSTANCE;
            case 1125:
                return p80.t0.INSTANCE;
            case 1126:
                return b54.z.INSTANCE;
            case 1127:
                return se3.n.INSTANCE;
            case 1128:
                return a10.w0.INSTANCE;
            case 1129:
                return fh3.f0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.z.CTRL_INDEX /* 1130 */:
                return j20.w.INSTANCE;
            case 1131:
                return com.tencent.mm.pluginsdk.model.p1.INSTANCE;
            case 1132:
                return w2.INSTANCE;
            case 1133:
                return gz.f.INSTANCE;
            case 1134:
                return com.tencent.mm.plugin.finder.service.n2.INSTANCE;
            case 1135:
                return com.tencent.mm.feature.emoji.e1.INSTANCE;
            case 1136:
                return xv4.k.INSTANCE;
            case 1137:
                return a11.d.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.lbs.w.CTRL_INDEX /* 1138 */:
                return d3.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.finder.y0.CTRL_INDEX /* 1139 */:
                return com.tencent.mm.plugin.wear.model.i.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.wccoin.u.CTRL_INDEX /* 1140 */:
                return xt.f.INSTANCE;
            case q81.b.CTRL_INDEX /* 1141 */:
                return gv.t1.INSTANCE;
            case q81.c.CTRL_INDEX /* 1142 */:
                return x60.h.INSTANCE;
            case 1143:
                return q90.y3.INSTANCE;
            case 1144:
                return s9.INSTANCE;
            case 1145:
                return d73.i.INSTANCE;
            case 1146:
                return xt.v.INSTANCE;
            case 1147:
                return n60.l.INSTANCE;
            case 1148:
                return q90.g5.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.finder.c0.CTRL_INDEX /* 1149 */:
                return bo3.r.INSTANCE;
            case 1150:
                return hs1.i.INSTANCE;
            case 1151:
                return com.tencent.mm.plugin.game.j1.INSTANCE;
            case a51.e.CTRL_INDEX /* 1152 */:
                return com.tencent.mm.feature.emoji.h.INSTANCE;
            case u51.u.CTRL_INDEX /* 1153 */:
                return l50.r.INSTANCE;
            case 1154:
                return gx.d.INSTANCE;
            case ec.CTRL_INDEX /* 1155 */:
                return pa0.a3.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.contact.s.CTRL_INDEX /* 1156 */:
                return d63.l.INSTANCE;
            case 1157:
                return t91.i0.INSTANCE;
            case a71.a.CTRL_INDEX /* 1158 */:
                return com.tencent.mm.plugin.websearch.v0.INSTANCE;
            case 1159:
                return xb0.c3.INSTANCE;
            case d5.CTRL_INDEX /* 1160 */:
                return ww.l.INSTANCE;
            case 1161:
                return s02.j.INSTANCE;
            case s5.CTRL_INDEX /* 1162 */:
                return com.tencent.mm.feature.emoji.o1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.webview.s.CTRL_INDEX /* 1163 */:
                return nt0.m0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.webview.w.CTRL_INDEX /* 1164 */:
                return nc0.b0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.webview.c0.CTRL_INDEX /* 1165 */:
                return l8.INSTANCE;
            case 1166:
                return ix0.m.INSTANCE;
            case 1167:
                return v52.n2.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.file.y1.CTRL_INDEX /* 1168 */:
                return uw.f.INSTANCE;
            case i31.m.CTRL_INDEX /* 1169 */:
                return k40.g.INSTANCE;
            case com.tencent.mm.plugin.appbrand.ad.jsapi.r.CTRL_INDEX /* 1170 */:
                return nb0.p.INSTANCE;
            case com.tencent.mm.plugin.appbrand.ad.jsapi.c.CTRL_INDEX /* 1171 */:
                return pa0.s3.INSTANCE;
            case 1172:
                return y8.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.finder.q0.CTRL_INDEX /* 1173 */:
                return h91.q.INSTANCE;
            case 1174:
                return u6.INSTANCE;
            case 1175:
                return q42.f.INSTANCE;
            case 1176:
                return pq.i.INSTANCE;
            case 1177:
                return bd0.INSTANCE;
            case w61.e.CTRL_INDEX /* 1178 */:
                return ur.j1.INSTANCE;
            case w61.h.CTRL_INDEX /* 1179 */:
                return da3.r2.INSTANCE;
            case x31.d.CTRL_INDEX /* 1180 */:
                return v80.x2.INSTANCE;
            case 1181:
                return WxCrossServicesProvider.INSTANCE;
            case 1182:
                return cs.f.INSTANCE;
            case s51.r.CTRL_INDEX /* 1183 */:
                return cb1.f3.INSTANCE;
            case s51.a.CTRL_INDEX /* 1184 */:
                return qh0.f.INSTANCE;
            case 1185:
                return p9.INSTANCE;
            case 1186:
                return qw4.c.INSTANCE;
            case 1187:
                return com.tencent.mm.plugin.normsg.x.INSTANCE;
            case 1188:
                return id1.n.INSTANCE;
            case 1189:
                return rk3.r.INSTANCE;
            case 1190:
                return ba0.k.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX /* 1191 */:
                return uq1.m.INSTANCE;
            case 1192:
                return t80.f.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.profile.p.CTRL_INDEX /* 1193 */:
                return yt4.i1.INSTANCE;
            case aj.d.CTRL_INDEX /* 1194 */:
                return ib0.p.INSTANCE;
            case aj.g.CTRL_INDEX /* 1195 */:
                return dz0.m8.INSTANCE;
            case aj.f.CTRL_INDEX /* 1196 */:
                return com.tencent.mm.plugin.appbrand.appcache.predownload.export.i1.INSTANCE;
            case 1197:
                return yt4.g1.INSTANCE;
            case 1198:
                return com.tencent.mm.plugin.multitask.l1.INSTANCE;
            case 1199:
                return com.tencent.mm.feature.emoji.h0.INSTANCE;
            case 1200:
                return nz0.j.INSTANCE;
            case 1201:
                return xr.z1.INSTANCE;
            case TXLiteAVCode.WARNING_SPEAKER_DEVICE_EMPTY /* 1202 */:
                return xp4.o1.INSTANCE;
            case TXLiteAVCode.WARNING_MICROPHONE_NOT_AUTHORIZED /* 1203 */:
                return dc0.z.INSTANCE;
            case 1204:
                return gx.y1.INSTANCE;
            case 1205:
                return aw0.i2.INSTANCE;
            case 1206:
                return com.tencent.mm.feature.emoji.x0.INSTANCE;
            case 1207:
                return nd2.u0.INSTANCE;
            case TXLiteAVCode.WARNING_MICROPHONE_IS_OCCUPIED /* 1208 */:
                return gn.t.INSTANCE;
            case 1209:
                return d40.l.INSTANCE;
            case 1210:
                return wb3.m0.INSTANCE;
            case 1211:
                return av.s.INSTANCE;
            case 1212:
                return uz0.u.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.contact.u0.CTRL_INDEX /* 1213 */:
                return d40.b.INSTANCE;
            case 1214:
                return xb0.u3.INSTANCE;
            case 1215:
                return dz0.q1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.j0.CTRL_INDEX /* 1216 */:
                return p20.v.INSTANCE;
            case 1217:
                return hc0.m.INSTANCE;
            case 1218:
                return wv.m.INSTANCE;
            case 1219:
                return xb0.s3.INSTANCE;
            case 1220:
                return d80.d.INSTANCE;
            case 1221:
                return kw.p.INSTANCE;
            case 1222:
                return u90.p.INSTANCE;
            case 1223:
                return q5.INSTANCE;
            case 1224:
                return sy3.i0.INSTANCE;
            case 1225:
                return rj1.b1.INSTANCE;
            case 1226:
                return xb0.u2.INSTANCE;
            case zd1.d.CTRL_INDEX /* 1227 */:
                return b8.INSTANCE;
            case 1228:
                return ed3.j.INSTANCE;
            case 1229:
                return com.tencent.mm.plugin.messenger.foundation.c2.INSTANCE;
            case 1230:
                return com.tencent.mm.plugin.appbrand.appusage.u1.INSTANCE;
            case 1231:
                return r00.l.INSTANCE;
            case 1232:
                return com.tencent.mm.plugin.game.commlib.n.INSTANCE;
            case 1233:
                return oh3.z1.INSTANCE;
            case 1234:
                return yk0.g.INSTANCE;
            case 1235:
                return r10.l.INSTANCE;
            case 1236:
                return yz.v.INSTANCE;
            case 1237:
                return f12.p2.INSTANCE;
            case 1238:
                return com.tencent.mm.feature.emoji.l0.INSTANCE;
            case 1239:
                return a63.j.INSTANCE;
            case 1240:
                return ya1.g.INSTANCE;
            case 1241:
                return br.z.INSTANCE;
            case 1242:
                return m53.r.INSTANCE;
            case 1243:
                return l80.j.INSTANCE;
            case 1244:
                return yc2.k0.INSTANCE;
            case 1245:
                return ab4.h.INSTANCE;
            case 1246:
                return com.tencent.mm.plugin.appbrand.complaint.j.INSTANCE;
            case 1247:
                return com.tencent.mm.plugin.zero.r0.INSTANCE;
            case 1248:
                return bb0.r.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.c0.CTRL_INDEX /* 1249 */:
                return ot0.x.INSTANCE;
            case 1250:
                return i62.s0.INSTANCE;
            case 1251:
                return ss1.v.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.x1.CTRL_INDEX /* 1252 */:
                return yj0.m.INSTANCE;
            case com.tencent.mm.plugin.appbrand.ad.jsapi.e.CTRL_INDEX /* 1253 */:
                return u7.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.x0.CTRL_INDEX /* 1254 */:
                return zj.q.INSTANCE;
            case 1255:
                return dj.y.INSTANCE;
            case 1256:
                return v70.f.INSTANCE;
            case 1257:
                return ft2.r0.INSTANCE;
            case 1258:
                return cw2.n0.INSTANCE;
            case 1259:
                return fp2.j.INSTANCE;
            case t8.CTRL_INDEX /* 1260 */:
                return com.tencent.mm.plugin.wxpay.i.INSTANCE;
            case 1261:
                return mz0.l.INSTANCE;
            case 1262:
                return ip1.a0.INSTANCE;
            case 1263:
                return by1.i.INSTANCE;
            case 1264:
                return m44.i2.INSTANCE;
            case 1265:
                return gb0.d1.INSTANCE;
            case 1266:
                return y31.d1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.g1.CTRL_INDEX /* 1267 */:
                return sl3.p.INSTANCE;
            case 1268:
                return xr.v1.INSTANCE;
            case 1269:
                return dw0.t0.INSTANCE;
            case 1270:
                return sb0.f.INSTANCE;
            case 1271:
                return u40.t.INSTANCE;
            case 1272:
                return kc0.j.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.w4.CTRL_INDEX /* 1273 */:
                return sa.INSTANCE;
            case v61.o.CTRL_INDEX /* 1274 */:
                return x01.o.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.finder.e1.CTRL_INDEX /* 1275 */:
                return qo3.s.INSTANCE;
            case s91.b.CTRL_INDEX /* 1276 */:
                return zv.b.INSTANCE;
            case s91.d.CTRL_INDEX /* 1277 */:
                return n60.j.INSTANCE;
            case s91.e.CTRL_INDEX /* 1278 */:
                return com.tencent.mm.feature.avatar.x.INSTANCE;
            case 1279:
                return d63.p.INSTANCE;
            case 1280:
                return com.tencent.mm.plugin.appbrand.appcache.f4.INSTANCE;
            case 1281:
                return f12.k2.INSTANCE;
            case z41.t.CTRL_INDEX /* 1282 */:
                return u60.o.INSTANCE;
            case z41.s.CTRL_INDEX /* 1283 */:
                return p80.n0.INSTANCE;
            case z41.y.CTRL_INDEX /* 1284 */:
                return SubCoreKindaProvider.INSTANCE;
            case z41.w.CTRL_INDEX /* 1285 */:
                return com.tencent.mm.plugin.appbrand.app.q2.INSTANCE;
            case z41.r.CTRL_INDEX /* 1286 */:
                return js0.n0.INSTANCE;
            case z41.z.CTRL_INDEX /* 1287 */:
                return com.tencent.mm.plugin.appbrand.v8_snapshot.m.INSTANCE;
            case 1288:
                return b60.l.INSTANCE;
            case 1289:
                return mp2.i.INSTANCE;
            case zd1.b.CTRL_INDEX /* 1290 */:
                return com.tencent.mm.advertise.impl.jsapi.w.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.finder.t.CTRL_INDEX /* 1291 */:
                return mv0.t0.INSTANCE;
            case j61.x0.CTRL_INDEX /* 1292 */:
                return com.tencent.mm.plugin.appbrand.task.checkdemo.g.INSTANCE;
            case 1293:
                return j00.n.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.m1.CTRL_INDEX /* 1294 */:
                return x3.INSTANCE;
            case 1295:
                return tv.d.INSTANCE;
            case 1296:
                return sb0.z1.INSTANCE;
            case 1297:
                return rw2.e0.INSTANCE;
            case 1298:
                return j00.s.INSTANCE;
            case 1299:
                return vf2.r0.INSTANCE;
            case 1300:
                return vz0.p0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX /* 1301 */:
                return gb0.w0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.finder.s.CTRL_INDEX /* 1302 */:
                return d4.INSTANCE;
            case 1303:
                return com.tencent.mm.plugin.location.ui.impl.y.INSTANCE;
            case 1304:
                return x10.z.INSTANCE;
            case 1305:
                return c20.h.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.z.CTRL_INDEX /* 1306 */:
                return nn1.c.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.c.CTRL_INDEX /* 1307 */:
                return r80.f.INSTANCE;
            case 1308:
                return d80.k2.INSTANCE;
            case 1309:
                return v80.z2.INSTANCE;
            case 1310:
                return u4.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s.CTRL_INDEX /* 1311 */:
                return m01.c.INSTANCE;
            case 1312:
                return oc4.y.INSTANCE;
            case 1313:
                return pq3.p4.INSTANCE;
            case 1314:
                return nt1.i.INSTANCE;
            case z41.u.CTRL_INDEX /* 1315 */:
                return ti1.r0.INSTANCE;
            case 1316:
                return h90.y0.INSTANCE;
            case 1317:
                return sb0.x2.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.audio.i0.CTRL_INDEX /* 1318 */:
                return com.tencent.mm.ui.chatting.manager.n.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.audio.t1.CTRL_INDEX /* 1319 */:
                return ta.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.o1.CTRL_INDEX /* 1320 */:
                return nx.m.INSTANCE;
            case v61.s.CTRL_INDEX /* 1321 */:
                return pt.b.INSTANCE;
            case 1322:
                return q90.o.INSTANCE;
            case 1323:
                return kk2.y.INSTANCE;
            case 1324:
                return r50.f.INSTANCE;
            case 1325:
                return jm2.w.INSTANCE;
            case ic1.c.CTRL_INDEX /* 1326 */:
                return uw2.i.INSTANCE;
            case 1327:
                return fx4.i.INSTANCE;
            case v61.e.CTRL_INDEX /* 1328 */:
                return h11.b.INSTANCE;
            case 1329:
                return com.tencent.mm.legacy.app.u.INSTANCE;
            case 1330:
                return q90.w4.INSTANCE;
            case 1331:
                return b54.c0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.liteapp.c.CTRL_INDEX /* 1332 */:
                return g02.w0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.liteapp.q.CTRL_INDEX /* 1333 */:
                return d20.b0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.liteapp.r.CTRL_INDEX /* 1334 */:
                return x4.INSTANCE;
            case 1335:
                return yc2.r0.INSTANCE;
            case 1336:
                return nc0.z.INSTANCE;
            case 1337:
                return rq3.u.INSTANCE;
            case 1338:
                return xt.z.INSTANCE;
            case 1339:
                return yi4.n.INSTANCE;
            case 1340:
                return tq2.b.INSTANCE;
            case 1341:
                return ft2.a2.INSTANCE;
            case 1342:
                return fj1.y0.INSTANCE;
            case 1343:
                return yw0.v.INSTANCE;
            case 1344:
                return kz.b.INSTANCE;
            case 1345:
                return kw1.h.INSTANCE;
            case 1346:
                return h5.INSTANCE;
            case k31.a.CTRL_INDEX /* 1347 */:
                return fo4.g.INSTANCE;
            case 1348:
                return tw.h.INSTANCE;
            case nc.CTRL_INDEX /* 1349 */:
                return x50.d0.INSTANCE;
            case 1350:
                return com.tencent.mm.feature.emoji.j0.INSTANCE;
            case 1351:
                return at1.c.INSTANCE;
            case 1352:
                return bu2.l0.INSTANCE;
            case k61.b.CTRL_INDEX /* 1353 */:
                return q7.INSTANCE;
            case 1354:
                return l25.b.INSTANCE;
            case 1355:
                return h90.k1.INSTANCE;
            case x31.e.CTRL_INDEX /* 1356 */:
                return r20.f.INSTANCE;
            case 1357:
                return dz.f.INSTANCE;
            case 1358:
                return gx.f.INSTANCE;
            case 1359:
                return v2.INSTANCE;
            case 1360:
                return i5.INSTANCE;
            case 1361:
                return tq2.l.INSTANCE;
            case 1362:
                return com.tencent.mm.feature.performance.adpf.t0.INSTANCE;
            case p61.t.CTRL_INDEX /* 1363 */:
                return com.tencent.mm.feature.emoji.pa.INSTANCE;
            case 1364:
                return com.tencent.mm.feature.emoji.a4.INSTANCE;
            case 1365:
                return cs.t0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.finder.h0.CTRL_INDEX /* 1366 */:
                return cs.r0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.finder.c.CTRL_INDEX /* 1367 */:
                return gv.a2.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.a0.CTRL_INDEX /* 1368 */:
                return u90.n.INSTANCE;
            case 1369:
                return tv.b0.INSTANCE;
            case 1370:
                return jk2.o0.INSTANCE;
            case d41.a.CTRL_INDEX /* 1371 */:
                return gl4.m.INSTANCE;
            case 1372:
                return v00.v.INSTANCE;
            case vc.CTRL_INDEX /* 1373 */:
                return as.v.INSTANCE;
            case cb1.i2.CTRL_INDEX /* 1374 */:
                return com.tencent.mm.plugin.appbrand.v8_snapshot.i2.INSTANCE;
            case 1375:
                return e7.INSTANCE;
            case 1376:
                return v52.t2.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.webrtc.l.CTRL_INDEX /* 1377 */:
                return pa0.o3.INSTANCE;
            case 1378:
                return a10.t0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.webview.j.CTRL_INDEX /* 1379 */:
                return gs.t.INSTANCE;
            case 1380:
                return rq3.b.INSTANCE;
            case 1381:
                return com.tencent.mm.plugin.websearch.e1.INSTANCE;
            case 1382:
                return com.tencent.mm.plugin.appbrand.appcache.predownload.q0.INSTANCE;
            case 1383:
                return ux.e1.INSTANCE;
            case p41.n0.CTRL_INDEX /* 1384 */:
                return pb0.c3.INSTANCE;
            case 1385:
                return nk0.b0.INSTANCE;
            case 1386:
                return pb0.u3.INSTANCE;
            case 1387:
                return wa0.e0.INSTANCE;
            case 1388:
                return com.tencent.mm.legacy.app.z0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.media.i2.CTRL_INDEX /* 1389 */:
                return d10.j.INSTANCE;
            case 1390:
                return nx.o.INSTANCE;
            case 1391:
                return x01.h.INSTANCE;
            case 1392:
                return ss1.m.INSTANCE;
            case 1393:
                return com.tencent.mm.plugin.appbrand.appusage.e0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.finder.p0.CTRL_INDEX /* 1394 */:
                return sv.r.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.finder.d0.CTRL_INDEX /* 1395 */:
                return g63.k.INSTANCE;
            case 1396:
                return q90.e5.INSTANCE;
            case 1397:
                return du.j0.INSTANCE;
            case dx0.d.CTRL_INDEX /* 1398 */:
                return v00.x.INSTANCE;
            case dx0.k.CTRL_INDEX /* 1399 */:
                return h90.v0.INSTANCE;
            case dx0.j.CTRL_INDEX /* 1400 */:
                return q90.g4.INSTANCE;
            case 1401:
                return gt1.t.INSTANCE;
            case dx0.i.CTRL_INDEX /* 1402 */:
                return pa0.e3.INSTANCE;
            case 1403:
                return q90.i4.INSTANCE;
            case 1404:
                return zo3.g.INSTANCE;
            case 1405:
                return bf1.h.INSTANCE;
            case dx0.e.CTRL_INDEX /* 1406 */:
                return rj2.r.INSTANCE;
            case 1407:
                return com.tencent.mm.feature.avatar.v.INSTANCE;
            case 1408:
                return qw.b.INSTANCE;
            case 1409:
                return mz.n.INSTANCE;
            case 1410:
                return LoadProtocolJNIServiceProvider.INSTANCE;
            case s51.o.CTRL_INDEX /* 1411 */:
                return f64.t.INSTANCE;
            case 1412:
                return com.tencent.mm.plugin.appbrand.report.h1.INSTANCE;
            case 1413:
                return fr2.f.INSTANCE;
            case 1414:
                return xb0.a3.INSTANCE;
            case 1415:
                return su0.r.INSTANCE;
            case 1416:
                return e11.g.INSTANCE;
            case 1417:
                return mf3.g.INSTANCE;
            case 1418:
                return s74.n0.INSTANCE;
            case 1419:
                return h80.u.INSTANCE;
            case 1420:
                return com.tencent.mm.feature.appbrand.support.y.INSTANCE;
            case 1421:
                return gx.b.INSTANCE;
            case 1422:
                return com.tencent.mm.plugin.multitask.k1.INSTANCE;
            case 1423:
                return na0.r.INSTANCE;
            case 1424:
                return q90.e4.INSTANCE;
            case 1425:
                return bw.e0.INSTANCE;
            case 1426:
                return sg1.u1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.f5.CTRL_INDEX /* 1427 */:
                return com.tencent.mm.plugin.appbrand.utils.s1.INSTANCE;
            case 1428:
                return n80.p.INSTANCE;
            case 1429:
                return com.tencent.mm.plugin.appbrand.report.i0.INSTANCE;
            case 1430:
                return h10.f.INSTANCE;
            case 1431:
                return wv.i.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.advertise.b.CTRL_INDEX /* 1432 */:
                return com.tencent.mm.plugin.luckymoney.model.s2.INSTANCE;
            case x31.c.CTRL_INDEX /* 1433 */:
                return vt.h0.INSTANCE;
            case 1434:
                return xb0.w3.INSTANCE;
            case 1435:
                return ck.h.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.o.CTRL_INDEX /* 1436 */:
                return ur.s1.INSTANCE;
            case 1437:
                return d80.g.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.game.f.CTRL_INDEX /* 1438 */:
                return oy1.g.INSTANCE;
            case 1439:
                return qy2.h.INSTANCE;
            case 1440:
                return xt.j.INSTANCE;
            case 1441:
                return gk1.s.INSTANCE;
            case u51.c0.CTRL_INDEX /* 1442 */:
                return wi2.l.INSTANCE;
            case i61.s0.CTRL_INDEX /* 1443 */:
                return com.tencent.mm.pluginsdk.model.app.z2.INSTANCE;
            case i61.a1.CTRL_INDEX /* 1444 */:
                return com.tencent.mm.plugin.appbrand.app.d2.INSTANCE;
            case i61.g.CTRL_INDEX /* 1445 */:
                return z90.q.INSTANCE;
            case 1446:
                return ia0.t1.INSTANCE;
            case 1447:
                return nh3.c.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.finder.g1.CTRL_INDEX /* 1448 */:
                return com.tencent.mm.plugin.fav.ui.aa.INSTANCE;
            case i61.u.CTRL_INDEX /* 1449 */:
                return gj1.f.INSTANCE;
            case 1450:
                return xt.b.INSTANCE;
            case 1451:
                return gb0.h1.INSTANCE;
            case 1452:
                return com.tencent.mm.plugin.appbrand.luggage.customize.v.INSTANCE;
            case 1453:
                return v14.y.INSTANCE;
            case 1454:
                return com.tencent.mm.feature.performance.s4.INSTANCE;
            case v41.i.CTRL_INDEX /* 1455 */:
                return br.v.INSTANCE;
            case i61.z0.CTRL_INDEX /* 1456 */:
                return ut.q1.INSTANCE;
            case 1457:
                return tp.f.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 1458");
        }
    }
}

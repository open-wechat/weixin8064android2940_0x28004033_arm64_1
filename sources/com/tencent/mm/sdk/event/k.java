package com.tencent.mm.sdk.event;

import ac0.b2;
import ac0.e2;
import ac0.v1;
import ac0.y1;
import ak.s;
import b90.b1;
import b90.c2;
import b90.w1;
import b90.z1;
import com.tencent.kinda.framework.jsapi.KindaJSInvokeListenerProvider;
import com.tencent.mapsdk.internal.km;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.accessibility.feature.AccStaticReportDisplayListenerProvider;
import com.tencent.mm.app.s4;
import com.tencent.mm.booter.notification.t;
import com.tencent.mm.chatroom.plugin.listener.m0;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.app.f2;
import com.tencent.mm.plugin.appbrand.app.g9;
import com.tencent.mm.plugin.appbrand.appcache.l6;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.plugin.appbrand.jsapi.audio.h2;
import com.tencent.mm.plugin.appbrand.jsapi.audio.k0;
import com.tencent.mm.plugin.appbrand.jsapi.ge;
import com.tencent.mm.plugin.appbrand.jsapi.i6;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import com.tencent.mm.plugin.appbrand.jsapi.mc;
import com.tencent.mm.plugin.appbrand.jsapi.media.a4;
import com.tencent.mm.plugin.appbrand.jsapi.p3;
import com.tencent.mm.plugin.appbrand.jsapi.pay.k2;
import com.tencent.mm.plugin.appbrand.jsapi.pay.u1;
import com.tencent.mm.plugin.appbrand.jsapi.share.f3;
import com.tencent.mm.plugin.appbrand.jsapi.yd;
import com.tencent.mm.plugin.appbrand.launching.ic;
import com.tencent.mm.plugin.appbrand.ui.od;
import com.tencent.mm.plugin.emoji.model.x0;
import com.tencent.mm.plugin.exdevice.model.z2;
import com.tencent.mm.plugin.facedetect.model.h0;
import com.tencent.mm.plugin.fav.ui.qb;
import com.tencent.mm.plugin.finder.assist.e3;
import com.tencent.mm.plugin.finder.extension.reddot.i3;
import com.tencent.mm.plugin.luckymoney.model.s0;
import com.tencent.mm.plugin.luckymoney.model.u3;
import com.tencent.mm.plugin.scanner.model.r0;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.storage.u9;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import com.tencent.thumbplayer.core.player.TPNativePlayerInitConfig;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportParams;
import com.tencent.wcdb.FileUtils;
import com.tencent.wxmm.v2helper;
import da3.y0;
import ep1.m1;
import fc3.a1;
import fc3.d1;
import fc3.g1;
import fc3.u0;
import h43.q0;
import ho1.q2;
import hz0.g0;
import i14.y;
import id3.c1;
import id3.e1;
import id3.k1;
import id3.n1;
import id3.q1;
import id3.z0;
import ip1.i0;
import j61.d2;
import java.util.Iterator;
import m44.o1;
import md3.f0;
import md3.z;
import mi1.a2;
import mi1.h1;
import mi1.j1;
import mi1.r1;
import mi1.t1;
import mi1.x1;
import ml4.j0;
import mv0.n0;
import mv0.p0;
import p60.v0;
import pb0.k3;
import pb0.s1;
import pq3.e5;
import pq3.j2;
import pq3.l2;
import pq3.n2;
import pq3.r4;
import pq3.u2;
import pq3.x2;
import qv1.b0;
import rf4.f1;
import rf4.i1;
import rn0.p1;
import rz0.c0;
import sz.t0;
import sz.w0;
import t90.a5;
import t90.b6;
import t90.d5;
import t90.d6;
import t90.f6;
import t90.h5;
import t90.h6;
import t90.k5;
import t90.k6;
import t90.m6;
import t90.n5;
import t90.o4;
import t90.o6;
import t90.p5;
import t90.t5;
import t90.u4;
import t90.w4;
import t90.y4;
import t90.z5;
import tk3.v;
import u00.r;
import ub0.w;
import ut.a3;
import ut.d3;
import ut.m2;
import ut.p2;
import uz2.o0;
import wm4.l1;
import wr.a6;
import wr.b4;
import wr.c5;
import wr.k4;
import wr.l5;
import wr.q4;
import wr.r5;
import wr.u5;
import wr.x3;
import wr.x5;
import wt1.b3;
import wt1.d0;
import wt1.g3;
import wt1.s2;
import wt1.u;
import wt1.v2;
import wt1.x;
import wt1.y2;
import x35.a0;
import z03.l0;
import zr.e4;
import zr.e6;
import zr.f5;
import zr.h4;
import zr.i5;
import zr.n4;
import zr.o5;
import zr.s5;
import zr.t4;
import zr.v3;
import zr.v5;
import zr.y3;
import zr.z4;

/* loaded from: classes5.dex */
public class k implements Iterator {

    /* renamed from: d */
    public int f181890d = 0;

    public k(l lVar, j jVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f181890d < 554;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f181890d;
        this.f181890d = i16 + 1;
        switch (i16) {
            case 0:
                return e1.INSTANCE;
            case 1:
                return sz.f.INSTANCE;
            case 2:
                return a6.INSTANCE;
            case 3:
                return v.INSTANCE;
            case 4:
                return s2.INSTANCE;
            case 5:
                return i0.INSTANCE;
            case 6:
                return oz3.q.INSTANCE;
            case 7:
                return a0.INSTANCE;
            case 8:
                return y.INSTANCE;
            case 9:
                return i5.INSTANCE;
            case 10:
                return u0.INSTANCE;
            case 11:
                return p0.INSTANCE;
            case 12:
                return b0.INSTANCE;
            case 13:
                return c1.INSTANCE;
            case 14:
                return v1.INSTANCE;
            case 15:
                return qp4.f.INSTANCE;
            case 16:
                return l02.f.INSTANCE;
            case 17:
                return h0.INSTANCE;
            case 18:
                return xy1.d.INSTANCE;
            case 19:
                return b4.INSTANCE;
            case 20:
                return vf1.b.INSTANCE;
            case 21:
                return p20.a0.INSTANCE;
            case 22:
                return y90.g.INSTANCE;
            case 23:
                return m62.b0.INSTANCE;
            case 24:
                return ah4.o.INSTANCE;
            case 25:
                return mc3.f.INSTANCE;
            case 26:
                return r4.INSTANCE;
            case 27:
                return wt1.i.INSTANCE;
            case 28:
                return h6.INSTANCE;
            case 29:
                return s1.INSTANCE;
            case 30:
                return d5.INSTANCE;
            case 31:
                return mk1.b.INSTANCE;
            case 32:
                return t.INSTANCE;
            case 33:
                return z2.INSTANCE;
            case 34:
                return z5.INSTANCE;
            case 35:
                return j1.INSTANCE;
            case 36:
                return r0.INSTANCE;
            case 37:
                return ho1.l.INSTANCE;
            case 38:
                return u.INSTANCE;
            case 39:
                return rm3.i.INSTANCE;
            case 40:
                return k5.INSTANCE;
            case 41:
                return r1.INSTANCE;
            case 42:
                return uz2.b.INSTANCE;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                return t90.h.INSTANCE;
            case 44:
                return o5.INSTANCE;
            case 45:
                return x.INSTANCE;
            case 46:
                return x0.INSTANCE;
            case 47:
                return b1.INSTANCE;
            case 48:
                return w.INSTANCE;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                return wr.i5.INSTANCE;
            case 50:
                return z1.INSTANCE;
            case 51:
                return zv0.g.INSTANCE;
            case 52:
                return e5.INSTANCE;
            case 53:
                return c00.n.INSTANCE;
            case 54:
                return md3.i0.INSTANCE;
            case 55:
                return g0.INSTANCE;
            case 56:
                return o0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                return xd4.b.INSTANCE;
            case 58:
                return uz2.d.INSTANCE;
            case a9.CTRL_INDEX /* 59 */:
                return xz0.o0.INSTANCE;
            case 60:
                return t90.f.INSTANCE;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                return com.tencent.mm.plugin.appbrand.z1.INSTANCE;
            case 62:
                return d0.INSTANCE;
            case 63:
                return ub0.u.INSTANCE;
            case 64:
                return qv1.d0.INSTANCE;
            case 65:
                return wa3.w.INSTANCE;
            case 66:
                return z.INSTANCE;
            case 67:
                return dp1.b.INSTANCE;
            case 68:
                return ho1.h.INSTANCE;
            case 69:
                return nj1.e.INSTANCE;
            case 70:
                return ut.j1.INSTANCE;
            case 71:
                return xz0.e.INSTANCE;
            case 72:
                return wh4.b.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                return r.INSTANCE;
            case 74:
                return n4.INSTANCE;
            case 75:
                return u2.INSTANCE;
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                return com.tencent.mm.plugin.appbrand.debugger.i0.INSTANCE;
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                return n2.INSTANCE;
            case m51.u.CTRL_INDEX /* 78 */:
                return h1.INSTANCE;
            case 79:
                return gq3.n.INSTANCE;
            case 80:
                return ak.e1.INSTANCE;
            case 81:
                return id3.h1.INSTANCE;
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                return t34.r.INSTANCE;
            case 83:
                return pn3.z.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
                return rv.b0.INSTANCE;
            case k2.CTRL_INDEX /* 85 */:
                return m1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
                return ak.v.INSTANCE;
            case 87:
                return qv1.h0.INSTANCE;
            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                return ac0.m1.INSTANCE;
            case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
                return i3.INSTANCE;
            case 90:
                return l0.INSTANCE;
            case PlayerException.EXCEPTION_IN_PREPARE /* 91 */:
                return wt1.r.INSTANCE;
            case 92:
                return jr.a0.INSTANCE;
            case PlayerException.EXCEPTION_IN_PAUSE /* 93 */:
                return com.tencent.mm.plugin.emoji.model.l0.INSTANCE;
            case 94:
                return wr.n4.INSTANCE;
            case PlayerException.EXCEPTION_IN_SEEK /* 95 */:
                return u53.c.INSTANCE;
            case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                return com.tencent.mm.plugin.sns.statistics.m.INSTANCE;
            case PlayerException.EXCEPTION_IN_RELEASE /* 97 */:
                return hz1.b.INSTANCE;
            case 98:
                return q1.INSTANCE;
            case 99:
                return t74.g0.INSTANCE;
            case 100:
                return com.tencent.mm.plugin.scanner.model.x.INSTANCE;
            case 101:
                return w0.INSTANCE;
            case 102:
                return k4.INSTANCE;
            case 103:
                return a44.b.INSTANCE;
            case 104:
                return i14.t.INSTANCE;
            case 105:
                return ea1.q.INSTANCE;
            case 106:
                return sm4.f.INSTANCE;
            case 107:
                return xr2.r0.INSTANCE;
            case 108:
                return xy2.r.INSTANCE;
            case 109:
                return g9.INSTANCE;
            case 110:
                return t24.m.INSTANCE;
            case 111:
                return com.tencent.mm.plugin.walletlock.model.h.INSTANCE;
            case 112:
                return com.tencent.mm.plugin.lite.logic.r0.INSTANCE;
            case 113:
                return n1.INSTANCE;
            case 114:
                return c0.INSTANCE;
            case 115:
                return rz0.z.INSTANCE;
            case 116:
                return t34.v.INSTANCE;
            case 117:
                return lr4.n.INSTANCE;
            case 118:
                return mi1.b1.INSTANCE;
            case 119:
                return com.tencent.mm.plugin.appbrand.g.INSTANCE;
            case 120:
                return l1.INSTANCE;
            case 121:
                return z0.INSTANCE;
            case 122:
                return pb0.d.INSTANCE;
            case 123:
                return u3.INSTANCE;
            case 124:
                return ga4.k.INSTANCE;
            case 125:
                return y0.INSTANCE;
            case 126:
                return cp4.x.INSTANCE;
            case 127:
                return c5.INSTANCE;
            case 128:
                return s.INSTANCE;
            case 129:
                return d1.INSTANCE;
            case 130:
                return hz0.c0.INSTANCE;
            case 131:
                return d45.d0.INSTANCE;
            case 132:
                return jr.c.INSTANCE;
            case 133:
                return cq2.d.INSTANCE;
            case 134:
                return c94.u.INSTANCE;
            case 135:
                return zb3.f.INSTANCE;
            case 136:
                return pb0.q1.INSTANCE;
            case 137:
                return f0.INSTANCE;
            case 138:
                return c00.k.INSTANCE;
            case 139:
                return ho1.c.INSTANCE;
            case 140:
                return r5.INSTANCE;
            case 141:
                return t1.INSTANCE;
            case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
                return o01.u.INSTANCE;
            case TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER /* 143 */:
                return cp4.b.INSTANCE;
            case 144:
                return z4.INSTANCE;
            case 145:
                return jr.i.INSTANCE;
            case 146:
                return q0.INSTANCE;
            case 147:
                return i14.q.INSTANCE;
            case 148:
                return g1.INSTANCE;
            case u1.CTRL_INDEX /* 149 */:
                return rz1.p.INSTANCE;
            case 150:
                return pa4.h0.INSTANCE;
            case 151:
                return mi1.v1.INSTANCE;
            case 152:
                return vq1.z.INSTANCE;
            case ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS /* 153 */:
                return sx1.h.INSTANCE;
            case 154:
                return dv.v.INSTANCE;
            case 155:
                return ut.c.INSTANCE;
            case 156:
                return qb.INSTANCE;
            case 157:
                return x5.INSTANCE;
            case 158:
                return pn3.g.INSTANCE;
            case e0.CTRL_INDEX /* 159 */:
                return com.tencent.mm.plugin.luckymoney.model.w0.INSTANCE;
            case 160:
                return j80.n.INSTANCE;
            case 161:
                return t90.l.INSTANCE;
            case 162:
                return com.tencent.mm.plugin.game.model.silent_download.t.INSTANCE;
            case 163:
                return w4.INSTANCE;
            case 164:
                return t74.c.INSTANCE;
            case 165:
                return wr.i.INSTANCE;
            case 166:
                return cz1.g.INSTANCE;
            case TPPixelFormat.TP_PIX_FMT_MEDIACODEC /* 167 */:
                return f6.INSTANCE;
            case x61.r0.CTRL_INDEX /* 168 */:
                return sl1.h.INSTANCE;
            case x61.r.CTRL_INDEX /* 169 */:
                return l13.n.INSTANCE;
            case 170:
                return n24.d.INSTANCE;
            case 171:
                return hy2.z.INSTANCE;
            case 172:
                return gv2.c.INSTANCE;
            case e41.t.CTRL_INDEX /* 173 */:
                return ub3.r.INSTANCE;
            case 174:
                return fc3.j1.INSTANCE;
            case 175:
                return m84.g.INSTANCE;
            case 176:
                return ak.f.INSTANCE;
            case 177:
                return tk3.s.INSTANCE;
            case 178:
                return ah4.q.INSTANCE;
            case 179:
                return tz.f.INSTANCE;
            case 180:
                return z50.d0.INSTANCE;
            case 181:
                return n30.f.INSTANCE;
            case 182:
                return y4.INSTANCE;
            case 183:
                return am3.b.INSTANCE;
            case 184:
                return ml4.g.INSTANCE;
            case 185:
                return j0.INSTANCE;
            case 186:
                return ub3.n.INSTANCE;
            case 187:
                return fx2.f.INSTANCE;
            case 188:
                return t90.j.INSTANCE;
            case 189:
                return od.INSTANCE;
            case 190:
                return xy2.b.INSTANCE;
            case 191:
                return a1.INSTANCE;
            case 192:
                return eq3.l0.INSTANCE;
            case 193:
                return o4.INSTANCE;
            case 194:
                return o6.INSTANCE;
            case 195:
                return l6.INSTANCE;
            case 196:
                return j21.q.INSTANCE;
            case 197:
                return ou0.d.INSTANCE;
            case j61.b1.CTRL_INDEX /* 198 */:
                return hr1.g.INSTANCE;
            case 199:
                return kp3.j.INSTANCE;
            case 200:
                return e2.INSTANCE;
            case 201:
                return c12.f.INSTANCE;
            case 202:
                return vr0.d.INSTANCE;
            case 203:
                return k1.INSTANCE;
            case 204:
                return t4.INSTANCE;
            case 205:
                return ac0.c.INSTANCE;
            case 206:
                return cg4.g.INSTANCE;
            case 207:
                return u63.l.INSTANCE;
            case 208:
                return wz.h.INSTANCE;
            case 209:
                return oz3.y.INSTANCE;
            case 210:
                return a5.INSTANCE;
            case 211:
                return n0.INSTANCE;
            case 212:
                return me4.o0.INSTANCE;
            case 213:
                return zr.w4.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX /* 214 */:
                return t34.t.INSTANCE;
            case 215:
                return f2.INSTANCE;
            case 216:
                return e4.INSTANCE;
            case 217:
                return sl1.b.INSTANCE;
            case 218:
                return p1.INSTANCE;
            case 219:
                return uz2.q0.INSTANCE;
            case 220:
                return xz0.l0.INSTANCE;
            case TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP /* 221 */:
                return t90.d.INSTANCE;
            case 222:
                return h21.a0.INSTANCE;
            case 223:
                return KindaJSInvokeListenerProvider.INSTANCE;
            case 224:
                return nj1.b.INSTANCE;
            case 225:
                return d11.r.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.contact.j.CTRL_INDEX /* 226 */:
                return v3.INSTANCE;
            case 227:
                return pq3.z2.INSTANCE;
            case la.CTRL_INDEX /* 228 */:
                return wx4.y.INSTANCE;
            case 229:
                return wr.e4.INSTANCE;
            case x61.a1.CTRL_INDEX /* 230 */:
                return ak.i.INSTANCE;
            case x61.z0.CTRL_INDEX /* 231 */:
                return xz0.i0.INSTANCE;
            case x61.b0.CTRL_INDEX /* 232 */:
                return v2.INSTANCE;
            case 233:
                return p5.INSTANCE;
            case 234:
                return tk3.b0.INSTANCE;
            case 235:
                return tl.h.INSTANCE;
            case i6.CTRL_INDEX /* 236 */:
                return x80.f.INSTANCE;
            case 237:
                return md3.w.INSTANCE;
            case 238:
                return wr.r.INSTANCE;
            case 239:
                return yp3.q.INSTANCE;
            case 240:
                return t24.j.INSTANCE;
            case 241:
                return jr.x.INSTANCE;
            case 242:
                return o01.x.INSTANCE;
            case 243:
                return oh3.v2.INSTANCE;
            case 244:
                return i1.INSTANCE;
            case 245:
                return d45.s.INSTANCE;
            case 246:
                return id3.w0.INSTANCE;
            case 247:
                return b90.q1.INSTANCE;
            case 248:
                return me4.z0.INSTANCE;
            case mc.CTRL_INDEX /* 249 */:
                return v94.c0.INSTANCE;
            case 250:
                return ak.l.INSTANCE;
            case 251:
                return com.tencent.mm.chatroom.plugin.listener.p0.INSTANCE;
            case 252:
                return tz.c.INSTANCE;
            case ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR /* 253 */:
                return fh3.v.INSTANCE;
            case 254:
                return f1.INSTANCE;
            case 255:
                return z03.p0.INSTANCE;
            case 256:
                return q4.INSTANCE;
            case CdnLogic.kAppTypeFestivalImage /* 257 */:
                return rb0.o.INSTANCE;
            case CdnLogic.kAppTypeFestivalVideo /* 258 */:
                return com.tencent.mm.smiley.u1.INSTANCE;
            case 259:
                return xy1.b.INSTANCE;
            case 260:
                return h43.i0.INSTANCE;
            case 261:
                return rz0.e.INSTANCE;
            case 262:
                return wr.o5.INSTANCE;
            case TPReportParams.LIVE_STEP_PLAY /* 263 */:
                return fu.a0.INSTANCE;
            case CdnLogic.kGroupNoticeCDNAppType /* 264 */:
                return c02.n.INSTANCE;
            case 265:
                return qv1.z.INSTANCE;
            case 266:
                return cw0.f.INSTANCE;
            case 267:
                return m6.INSTANCE;
            case 268:
                return s24.b.INSTANCE;
            case 269:
                return ho1.f.INSTANCE;
            case 270:
                return ae3.p.INSTANCE;
            case v51.b.CTRL_INDEX /* 271 */:
                return ac0.p1.INSTANCE;
            case 272:
                return ac0.d1.INSTANCE;
            case x51.f.CTRL_INDEX /* 273 */:
                return wt1.o.INSTANCE;
            case 274:
                return sg1.p.INSTANCE;
            case CdnLogic.kAppTypeTingImage /* 275 */:
                return tz.j0.INSTANCE;
            case 276:
                return da3.w0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.bio.soter.k.CTRL_INDEX /* 277 */:
                return c2.INSTANCE;
            case 278:
                return t0.INSTANCE;
            case 279:
                return v5.INSTANCE;
            case CdnLogic.kAppTypeNewLife /* 280 */:
                return s0.INSTANCE;
            case 281:
                return k6.INSTANCE;
            case 282:
                return h43.o0.INSTANCE;
            case yd.CTRL_INDEX /* 283 */:
                return wh4.t.INSTANCE;
            case d2.CTRL_INDEX /* 284 */:
                return lr4.p.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.e2.CTRL_INDEX /* 285 */:
                return w1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.t4.CTRL_INDEX /* 286 */:
                return fm1.b.INSTANCE;
            case 287:
                return wr.c.INSTANCE;
            case 288:
                return z03.n0.INSTANCE;
            case 289:
                return yc4.c0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX /* 290 */:
                return ac0.j1.INSTANCE;
            case 291:
                return zr.b4.INSTANCE;
            case 292:
                return m24.f.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.audio.c0.CTRL_INDEX /* 293 */:
                return z03.j0.INSTANCE;
            case 294:
                return e3.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.audio.k1.CTRL_INDEX /* 295 */:
                return cp4.v.INSTANCE;
            case 296:
                return t90.v5.INSTANCE;
            case k0.CTRL_INDEX /* 297 */:
                return t90.r5.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.webview.t.CTRL_INDEX /* 298 */:
                return fc3.x0.INSTANCE;
            case 299:
                return s24.p.INSTANCE;
            case 300:
                return b3.INSTANCE;
            case 301:
                return t74.e0.INSTANCE;
            case 302:
                return xg3.b.INSTANCE;
            case 303:
                return j2.INSTANCE;
            case 304:
                return f5.INSTANCE;
            case 305:
                return pn3.b.INSTANCE;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET /* 306 */:
                return za0.n.INSTANCE;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE /* 307 */:
                return o1.INSTANCE;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR /* 308 */:
                return ns0.w.INSTANCE;
            case ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL /* 309 */:
                return b6.INSTANCE;
            case 310:
                return cq2.i1.INSTANCE;
            case 311:
                return com.tencent.mm.plugin.appbrand.j1.INSTANCE;
            case 312:
                return md3.c0.INSTANCE;
            case 313:
                return s5.INSTANCE;
            case 314:
                return f01.r.INSTANCE;
            case e81.n.CTRL_INDEX /* 315 */:
                return com.tencent.mm.plugin.facedetect.model.f0.INSTANCE;
            case e81.e.CTRL_INDEX /* 316 */:
                return m80.f.INSTANCE;
            case e81.j.CTRL_INDEX /* 317 */:
                return y1.INSTANCE;
            case e81.f.CTRL_INDEX /* 318 */:
                return uu2.f.INSTANCE;
            case 319:
                return yk4.m.INSTANCE;
            case km.f31538e /* 320 */:
                return com.tencent.mm.plugin.game.o0.INSTANCE;
            case 321:
                return com.tencent.mm.plugin.emoji.model.t.INSTANCE;
            case 322:
                return ub3.p.INSTANCE;
            case ge.CTRL_INDEX /* 323 */:
                return wm4.n1.INSTANCE;
            case p3.CTRL_INDEX /* 324 */:
                return y2.INSTANCE;
            case 325:
                return nr2.j.INSTANCE;
            case 326:
                return z03.h0.INSTANCE;
            case 327:
                return jr.f.INSTANCE;
            case 328:
                return jr.l.INSTANCE;
            case 329:
                return st0.l0.INSTANCE;
            case 330:
                return h4.INSTANCE;
            case 331:
                return zf4.k.INSTANCE;
            case 332:
                return id3.f.INSTANCE;
            case 333:
                return m60.g.INSTANCE;
            case 334:
                return xd4.l.INSTANCE;
            case 335:
                return b90.f2.INSTANCE;
            case 336:
                return wr.t4.INSTANCE;
            case 337:
                return f01.u.INSTANCE;
            case 338:
                return ep1.n2.INSTANCE;
            case 339:
                return cq2.z1.INSTANCE;
            case 340:
                return hz0.d.INSTANCE;
            case 341:
                return cp4.d.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.coverview.n.CTRL_INDEX /* 342 */:
                return l13.r.INSTANCE;
            case q51.t1.CTRL_INDEX /* 343 */:
                return sz.q0.INSTANCE;
            case 344:
                return cq2.t0.INSTANCE;
            case 345:
                return sl1.f.INSTANCE;
            case u51.q.CTRL_INDEX /* 346 */:
                return wh4.w.INSTANCE;
            case u51.a0.CTRL_INDEX /* 347 */:
                return m0.INSTANCE;
            case u51.p.CTRL_INDEX /* 348 */:
                return com.tencent.mm.wexnet.d0.INSTANCE;
            case 349:
                return wa3.t.INSTANCE;
            case TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE /* 350 */:
                return pq3.s2.INSTANCE;
            case 351:
                return d6.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.nfc.r.CTRL_INDEX /* 352 */:
                return uz2.m0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.nfc.t.CTRL_INDEX /* 353 */:
                return sz.n0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.nfc.m.CTRL_INDEX /* 354 */:
                return u63.j.INSTANCE;
            case 355:
                return aj3.f.INSTANCE;
            case 356:
                return e90.b.INSTANCE;
            case 357:
                return oh3.e0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.nfc.j.CTRL_INDEX /* 358 */:
                return fs.f.INSTANCE;
            case 359:
                return cd4.f.INSTANCE;
            case v2helper.VOIP_ENC_HEIGHT_LV1 /* 360 */:
                return cy2.g.INSTANCE;
            case 361:
                return pq3.r.INSTANCE;
            case 362:
                return v02.f.INSTANCE;
            case 363:
                return h5.INSTANCE;
            case 364:
                return z03.d.INSTANCE;
            case 365:
                return p20.x.INSTANCE;
            case 366:
                return s24.r.INSTANCE;
            case 367:
                return jr.r.INSTANCE;
            case 368:
                return com.tencent.mm.plugin.appbrand.task.v1.INSTANCE;
            case 369:
                return zr.q4.INSTANCE;
            case 370:
                return wr.z4.INSTANCE;
            case 371:
                return gz1.c0.INSTANCE;
            case r41.e.CTRL_INDEX /* 372 */:
                return g3.INSTANCE;
            case r41.g.CTRL_INDEX /* 373 */:
                return bn1.m.INSTANCE;
            case ADXml.AD_TURN_CARD_ANIMATION_TIME /* 374 */:
                return ut.w1.INSTANCE;
            case 375:
                return ax2.t.INSTANCE;
            case 376:
                return oy4.n.INSTANCE;
            case 377:
                return mi1.p1.INSTANCE;
            case 378:
                return xy2.p.INSTANCE;
            case 379:
                return wa3.r.INSTANCE;
            case 380:
                return rv.i.INSTANCE;
            case 381:
                return ut.t1.INSTANCE;
            case 382:
                return b2.INSTANCE;
            case 383:
                return ic.INSTANCE;
            case 384:
                return q2.INSTANCE;
            case 385:
                return m62.f0.INSTANCE;
            case 386:
                return oy4.j.INSTANCE;
            case 387:
                return wx4.v.INSTANCE;
            case j61.s0.CTRL_INDEX /* 388 */:
                return f3.INSTANCE;
            case j61.n1.CTRL_INDEX /* 389 */:
                return pn3.e.INSTANCE;
            case 390:
                return a91.e.INSTANCE;
            case 391:
                return b90.h1.INSTANCE;
            case 392:
                return z50.g0.INSTANCE;
            case 393:
                return x1.INSTANCE;
            case 394:
                return com.tencent.mm.plugin.lite.logic.c0.INSTANCE;
            case gd.d.CTRL_INDEX /* 395 */:
                return d11.n.INSTANCE;
            case 396:
                return com.tencent.mm.plugin.facedetect.model.j0.INSTANCE;
            case 397:
                return hz0.g.INSTANCE;
            case 398:
                return l13.p.INSTANCE;
            case 399:
                return wh4.y.INSTANCE;
            case 400:
                return qv1.f0.INSTANCE;
            case 401:
                return sb0.v2.INSTANCE;
            case 402:
                return t90.q4.INSTANCE;
            case 403:
                return wt1.l.INSTANCE;
            case 404:
                return dc3.b.INSTANCE;
            case 405:
                return fx.c.INSTANCE;
            case 406:
                return rv.c.INSTANCE;
            case 407:
                return b90.t1.INSTANCE;
            case 408:
                return p2.INSTANCE;
            case 409:
                return se3.k.INSTANCE;
            case 410:
                return ge0.p.INSTANCE;
            case 411:
                return co1.b.INSTANCE;
            case 412:
                return im1.r.INSTANCE;
            case 413:
                return co1.l.INSTANCE;
            case 414:
                return com.tencent.mm.plugin.fav.ui.w.INSTANCE;
            case v2helper.EMethodOutputVolumeScaleEnable /* 415 */:
                return fm1.x0.INSTANCE;
            case v2helper.EMethodEhanceHeadsetEC /* 416 */:
                return u5.INSTANCE;
            case 417:
                return t90.x5.INSTANCE;
            case 418:
                return uz2.y0.INSTANCE;
            case 419:
                return zf4.n.INSTANCE;
            case v2helper.EMethodSetPlayerPreCorrectCofOn /* 420 */:
                return mi1.l1.INSTANCE;
            case v2helper.EMethodSetPlayerPreCorrectCofOff /* 421 */:
                return zv4.i.INSTANCE;
            case v2helper.EMethodOutputVolumeGainEnable /* 422 */:
                return l5.INSTANCE;
            case v2helper.EMethodSetNgStrength /* 423 */:
                return p60.g0.INSTANCE;
            case v2helper.EMethodSetSpkEnhance /* 424 */:
                return t34.x.INSTANCE;
            case 425:
                return x3.INSTANCE;
            case v2helper.EMethodSetAgcRxOn /* 426 */:
                return com.tencent.mm.plugin.datareport.cgi.k.INSTANCE;
            case v2helper.EMethodPcMicLevel /* 427 */:
                return wr.w4.INSTANCE;
            case v2helper.EMethodSetIosMicAbCheckOn /* 428 */:
                return uz2.w0.INSTANCE;
            case v2helper.EMethodSetIosMicAbCheckOff /* 429 */:
                return cq2.l1.INSTANCE;
            case 430:
                return wt1.f.INSTANCE;
            case 431:
                return f01.o.INSTANCE;
            case v2helper.EMethodSetSendToNetworkOn /* 432 */:
                return sl1.d.INSTANCE;
            case v2helper.EMethodSetSendToNetworkOff /* 433 */:
                return k20.g.INSTANCE;
            case 434:
                return s4.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.y1.CTRL_INDEX /* 435 */:
                return ga4.m.INSTANCE;
            case r41.v.CTRL_INDEX /* 436 */:
                return za0.r.INSTANCE;
            case 437:
                return gq3.p.INSTANCE;
            case 438:
                return jr.o.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.g0.CTRL_INDEX /* 439 */:
                return ak.c.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.v.CTRL_INDEX /* 440 */:
                return com.tencent.mm.plugin.appbrand.appcache.i6.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1.CTRL_INDEX /* 441 */:
                return z03.b.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.CTRL_INDEX /* 442 */:
                return fu.f.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1.CTRL_INDEX /* 443 */:
                return gq3.r.INSTANCE;
            case 444:
                return af3.j.INSTANCE;
            case 445:
                return ml4.m0.INSTANCE;
            case 446:
                return zr.k4.INSTANCE;
            case 447:
                return t90.f5.INSTANCE;
            case FileUtils.S_IRWXU /* 448 */:
                return tk3.y.INSTANCE;
            case 449:
                return AccStaticReportDisplayListenerProvider.INSTANCE;
            case 450:
                return im1.t.INSTANCE;
            case 451:
                return ak.p.INSTANCE;
            case 452:
                return pq3.t4.INSTANCE;
            case 453:
                return ut.s2.INSTANCE;
            case j61.r0.CTRL_INDEX /* 454 */:
                return zr.b6.INSTANCE;
            case TPNativePlayerInitConfig.QUEUE_STRING_HLS_DECRYPTION_PEM /* 455 */:
                return z50.a0.INSTANCE;
            case 456:
                return tz.g0.INSTANCE;
            case 457:
                return hz0.e0.INSTANCE;
            case 458:
                return ml4.c.INSTANCE;
            case 459:
                return t5.INSTANCE;
            case 460:
                return u4.INSTANCE;
            case 461:
                return me4.t0.INSTANCE;
            case 462:
                return mi1.d1.INSTANCE;
            case 463:
                return com.tencent.mm.chatroom.plugin.listener.d0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.o1.CTRL_INDEX /* 464 */:
                return t90.b.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.k1.CTRL_INDEX /* 465 */:
                return mi1.f1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.a6.CTRL_INDEX /* 466 */:
                return gx3.n.INSTANCE;
            case 467:
                return id3.c.INSTANCE;
            case s51.p.CTRL_INDEX /* 468 */:
                return x35.y.INSTANCE;
            case y71.i.CTRL_INDEX /* 469 */:
                return com.tencent.mm.plugin.facedetect.model.p0.INSTANCE;
            case 470:
                return ah4.t.INSTANCE;
            case 471:
                return fh3.y.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.sensor.u.CTRL_INDEX /* 472 */:
                return wa3.y.INSTANCE;
            case 473:
                return n5.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.q.CTRL_INDEX /* 474 */:
                return up3.s.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.appdownload.x.CTRL_INDEX /* 475 */:
                return mi1.n1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.advertise.e.CTRL_INDEX /* 476 */:
                return jr.d0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.bio.face.e.CTRL_INDEX /* 477 */:
                return tz.m0.INSTANCE;
            case 478:
                return wr.f5.INSTANCE;
            case v2helper.EMethodSetCarplayOff /* 479 */:
                return t90.n.INSTANCE;
            case 480:
                return ac0.g1.INSTANCE;
            case h2.CTRL_INDEX /* 481 */:
                return pb0.b.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.g.CTRL_INDEX /* 482 */:
                return wt1.a0.INSTANCE;
            case 483:
                return uz2.s0.INSTANCE;
            case 484:
                return a3.INSTANCE;
            case 485:
                return af3.m.INSTANCE;
            case 486:
                return com.tencent.mm.chatroom.plugin.listener.a0.INSTANCE;
            case 487:
                return l2.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.sensor.z.CTRL_INDEX /* 488 */:
                return cv.y0.INSTANCE;
            case 489:
                return d45.b0.INSTANCE;
            case 490:
                return o05.g.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.sensor.q.CTRL_INDEX /* 491 */:
                return com.tencent.mm.plugin.offline.ui.f1.INSTANCE;
            case q51.o.CTRL_INDEX /* 492 */:
                return d11.p.INSTANCE;
            case 493:
                return ho1.n2.INSTANCE;
            case 494:
                return ac0.b1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX /* 495 */:
                return com.tencent.mm.plugin.profile.c.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX /* 496 */:
                return oe4.g.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.storage.l.CTRL_INDEX /* 497 */:
                return qv1.k0.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.storage.m.CTRL_INDEX /* 498 */:
                return xz0.h.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.storage.z.CTRL_INDEX /* 499 */:
                return p20.g0.INSTANCE;
            case 500:
                return p20.d0.INSTANCE;
            case 501:
                return y3.INSTANCE;
            case 502:
                return a2.INSTANCE;
            case 503:
                return k3.INSTANCE;
            case 504:
                return com.tencent.mm.chatroom.plugin.listener.g0.INSTANCE;
            case 505:
                return n50.m.INSTANCE;
            case 506:
                return v0.INSTANCE;
            case 507:
                return wr.o.INSTANCE;
            case 508:
                return sz.c.INSTANCE;
            case 509:
                return fc3.r0.INSTANCE;
            case x41.g.CTRL_INDEX /* 510 */:
                return gx3.a1.INSTANCE;
            case 511:
                return rv.f.INSTANCE;
            case 512:
                return ac0.s1.INSTANCE;
            case 513:
                return com.tencent.mm.chatroom.plugin.listener.j0.INSTANCE;
            case 514:
                return yk4.k.INSTANCE;
            case 515:
                return b01.m.INSTANCE;
            case i61.s.CTRL_INDEX /* 516 */:
                return d45.v.INSTANCE;
            case i61.c.CTRL_INDEX /* 517 */:
                return mp1.f.INSTANCE;
            case i61.d1.CTRL_INDEX /* 518 */:
                return fn3.q.INSTANCE;
            case i61.e1.CTRL_INDEX /* 519 */:
                return lr4.r.INSTANCE;
            case 520:
                return vu.c.INSTANCE;
            case 521:
                return ca3.n.INSTANCE;
            case 522:
                return x2.INSTANCE;
            case 523:
                return kz2.p.INSTANCE;
            case 524:
                return cq2.w0.INSTANCE;
            case 525:
                return com.tencent.mm.plugin.scanner.model.w0.INSTANCE;
            case q51.x1.CTRL_INDEX /* 526 */:
                return im1.d.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.u5.CTRL_INDEX /* 527 */:
                return ut.f2.INSTANCE;
            case 528:
                return e6.INSTANCE;
            case u51.z.CTRL_INDEX /* 529 */:
                return rb0.y.INSTANCE;
            case 530:
                return tz.p0.INSTANCE;
            case 531:
                return nf3.g.INSTANCE;
            case a4.CTRL_INDEX /* 532 */:
                return sz.k0.INSTANCE;
            case j61.h2.CTRL_INDEX /* 533 */:
                return d3.INSTANCE;
            case x61.x0.CTRL_INDEX /* 534 */:
                return bn1.b.INSTANCE;
            case x61.j0.CTRL_INDEX /* 535 */:
                return lt.f.INSTANCE;
            case 536:
                return wr.f.INSTANCE;
            case 537:
                return me4.e1.INSTANCE;
            case 538:
                return pq3.u.INSTANCE;
            case 539:
                return ep1.k2.INSTANCE;
            case TAVPlayer.VIDEO_PLAYER_WIDTH /* 540 */:
                return com.tencent.mm.plugin.finder.assist.d2.INSTANCE;
            case 541:
                return ho1.f2.INSTANCE;
            case 542:
                return m2.INSTANCE;
            case 543:
                return wr.u3.INSTANCE;
            case 544:
                return mv0.l0.INSTANCE;
            case 545:
                return fm1.z0.INSTANCE;
            case 546:
                return wr.h4.INSTANCE;
            case 547:
                return c02.c.INSTANCE;
            case 548:
                return za0.p.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.media.o4.CTRL_INDEX /* 549 */:
                return b90.n1.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.contact.n0.CTRL_INDEX /* 550 */:
                return u9.INSTANCE;
            case 551:
                return t90.s4.INSTANCE;
            case com.tencent.mm.plugin.appbrand.jsapi.share.c0.CTRL_INDEX /* 552 */:
                return wr.l.INSTANCE;
            case 553:
                return b90.k1.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 554");
        }
    }
}

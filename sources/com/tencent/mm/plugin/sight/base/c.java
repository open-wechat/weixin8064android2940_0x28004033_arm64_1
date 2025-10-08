package com.tencent.mm.plugin.sight.base;

import android.content.Context;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import iw1.d0;
import iw1.e0;
import rg0.j1;

/* loaded from: classes9.dex */
public abstract class c {
    public static boolean a(boolean z16, boolean z17) {
        int iIntValue;
        boolean z18 = true;
        try {
            if (j1.i().f345523k && j1.b().m() && (iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_LOCAL_SIGHT_CAPTURE_USE_FFMPEG_INT_SYNC, -1)).intValue()) > 0) {
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(iIntValue);
                objArr[1] = Boolean.valueOf(iIntValue == 2);
                m2.j("MicroMsg.WechatSight.PacketMuxerController", "WechatSight isIsUseFFmpeg localConfig: %d, isIsUseFFmpeg: %b", objArr);
                return iIntValue == 2;
            }
        } catch (Error e16) {
            m2.n("MicroMsg.WechatSight.PacketMuxerController", e16, "load isIsUseFFmpeg local config fail", new Object[0]);
        }
        boolean z19 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_is_use_ffmpeg_muxer_for_capture, 0) == 1;
        if (z19 || !z17) {
            z18 = z19;
        } else {
            m2.j("MicroMsg.WechatSight.PacketMuxerController", "xSwitch: %b, enableHevc: %b, H265 must use ffmpeg_muxer", Boolean.valueOf(z19), Boolean.valueOf(z17));
        }
        m2.j("MicroMsg.WechatSight.PacketMuxerController", "WechatSight isIsUseFFmpeg xSwitch: %b, useSoftEncode:%s, enableHevc:%s", Boolean.valueOf(z18), Boolean.valueOf(z16), Boolean.valueOf(z17));
        return z18;
    }

    public static String b() {
        Context context = a3.f181960a;
        if (context == null || context.getCacheDir() == null) {
            m2.e("MicroMsg.WechatSight.PacketMuxerController", "path is empty, MMApplicationContext.getContext() == null", null);
            return "";
        }
        String str = a3.f181960a.getCacheDir().getAbsolutePath() + "/mux";
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
            m2.j("MicroMsg.WechatSight.PacketMuxerController", "path is not exists, mkdir path: %s", str);
        }
        return str;
    }

    public static boolean c(boolean z16, boolean z17) {
        int iIntValue;
        boolean z18 = true;
        try {
            if (j1.i().f345523k && j1.b().m() && (iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_LOCAL_SIGHT_RECORD_USE_FFMPEG_INT_SYNC, -1)).intValue()) > 0) {
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(iIntValue);
                objArr[1] = Boolean.valueOf(iIntValue == 2);
                m2.j("MicroMsg.WechatSight.PacketMuxerController", "WechatSight isIsUseFFmpeg localConfig: %d, isIsUseFFmpeg: %b", objArr);
                return iIntValue == 2;
            }
        } catch (Error e16) {
            m2.n("MicroMsg.WechatSight.PacketMuxerController", e16, "load isIsUseFFmpeg local config fail", new Object[0]);
        }
        boolean z19 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_is_use_ffmpeg_muxer, 0) == 1;
        if (z19 || !z17) {
            z18 = z19;
        } else {
            m2.j("MicroMsg.WechatSight.PacketMuxerController", "xSwitch: %b, enableHevc: %b, H265 must use ffmpeg_muxer", Boolean.valueOf(z19), Boolean.valueOf(z17));
        }
        m2.j("MicroMsg.WechatSight.PacketMuxerController", "WechatSight isIsUseFFmpeg xSwitch: %b, useSoftEncode:%s, enableHevc:%s", Boolean.valueOf(z18), Boolean.valueOf(z16), Boolean.valueOf(z17));
        return z18;
    }

    public static boolean d() {
        int iIntValue;
        try {
            if (j1.i().f345523k && j1.b().m() && (iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_LOCAL_SIGHT_RECORD_USE_FFMPEG_INT_SYNC, -1)).intValue()) > 0) {
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(iIntValue);
                objArr[1] = Boolean.valueOf(iIntValue == 2);
                m2.j("MicroMsg.WechatSight.PacketMuxerController", "WechatSight isIsUseFFmpeg localConfig: %d, isIsUseFFmpeg: %b", objArr);
                return iIntValue == 2;
            }
        } catch (Error e16) {
            m2.n("MicroMsg.WechatSight.PacketMuxerController", e16, "load isIsUseFFmpeg local config fail", new Object[0]);
        }
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_sight_video_jni_remuxing_is_use_ffmpeg_muxer, 0) == 1;
        m2.j("MicroMsg.WechatSight.PacketMuxerController", "WechatSight isIsUseFFmpeg xSwitch: %b", Boolean.valueOf(z16));
        return z16;
    }

    public static void e(long j16, long j17) {
        try {
            ql3.f.INSTANCE.idkeyStat(1280L, j16, j17, false);
        } catch (Error e16) {
            m2.n("MicroMsg.WechatSight.PacketMuxerController", e16, "reportIDKey muxer called error", new Object[0]);
        }
    }

    public static void f(int i16, long j16) {
        e(0L, 1L);
        if (i16 < 0) {
            e(2L, 1L);
        } else {
            e(1L, 1L);
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        e(3L, jElapsedRealtime);
        m2.j("MicroMsg.WechatSight.PacketMuxerController", "WechatSight reportMuxingResult retVal: %d", Integer.valueOf(i16));
        switch (i16) {
            case -10006:
                e(40L, 1L);
                e(42L, 1L);
                e(43L, jElapsedRealtime);
                break;
            case -10005:
                e(35L, 1L);
                e(37L, 1L);
                e(38L, jElapsedRealtime);
                break;
            case -10004:
                e(30L, 1L);
                e(32L, 1L);
                e(33L, jElapsedRealtime);
                break;
            case -10003:
                e(25L, 1L);
                e(27L, 1L);
                e(28L, jElapsedRealtime);
                break;
            case -10002:
                e(20L, 1L);
                e(22L, 1L);
                e(23L, jElapsedRealtime);
                break;
            case -10001:
                e(15L, 1L);
                e(17L, 1L);
                e(18L, jElapsedRealtime);
                break;
            default:
                switch (i16) {
                    case 10001:
                        e(15L, 1L);
                        e(16L, 1L);
                        e(18L, jElapsedRealtime);
                        break;
                    case 10002:
                        e(20L, 1L);
                        e(21L, 1L);
                        e(23L, jElapsedRealtime);
                        break;
                    case CodecError.CONFIG_SURFACE_NULL /* 10003 */:
                        e(25L, 1L);
                        e(26L, 1L);
                        e(28L, jElapsedRealtime);
                        break;
                    case CodecError.CONFIG_SURFACE_NOT_VALID /* 10004 */:
                        e(30L, 1L);
                        e(31L, 1L);
                        e(33L, jElapsedRealtime);
                        break;
                    case 10005:
                        e(35L, 1L);
                        e(36L, 1L);
                        e(38L, jElapsedRealtime);
                        break;
                    case 10006:
                        e(40L, 1L);
                        e(41L, 1L);
                        e(43L, jElapsedRealtime);
                        break;
                }
        }
    }

    public static boolean g() {
        try {
            if (j1.i().f345523k && j1.b().m()) {
                int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_LOCAL_SIGHT_RECORD_USE_FFMPEG_CODEC_PTS_INT_SYNC, -1)).intValue();
                if (iIntValue > 0) {
                    return iIntValue == 1;
                }
            }
        } catch (Error e16) {
            m2.n("MicroMsg.WechatSight.PacketMuxerController", e16, "load useCodecPts local config fail", new Object[0]);
        }
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ffmpeg_muxer_use_codec_pts, 1) == 1;
        m2.j("MicroMsg.WechatSight.PacketMuxerController", "WechatSight useCodecPts: %b", Boolean.valueOf(z16));
        return z16;
    }
}

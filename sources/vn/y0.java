package vn;

import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes13.dex */
public class y0 {
    public boolean a(String str, u uVar, e eVar, c cVar, o oVar, o1 o1Var, x1 x1Var, z0 z0Var, h1 h1Var, u1 u1Var, g1 g1Var, b bVar, g1 g1Var2) {
        String str2;
        Exception exc;
        Map mapC;
        c cVar2;
        o oVar2;
        boolean z16;
        x1 x1Var2;
        try {
            mapC = da.c(str, "deviceinfoconfig", null);
        } catch (Exception e16) {
            e = e16;
            str2 = "MicroMsg.DeviceInfoParser";
        }
        try {
            if (mapC == null) {
                m2.i("MicroMsg.DeviceInfoParser", "hy: null device config");
                return false;
            }
            if (mapC.get(".deviceinfoconfig.voip.cpu.armv7") != null) {
                uVar.f384916b = x8.O((String) mapC.get(".deviceinfoconfig.voip.cpu.armv7"), 0);
                uVar.f384915a = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.cpu.armv6") != null) {
                uVar.f384917c = x8.O((String) mapC.get(".deviceinfoconfig.voip.cpu.armv6"), 0);
                uVar.f384915a = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.num") != null) {
                eVar.f384768a = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.num"), 0);
                eVar.f384769b = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.surface") != null) {
                eVar.f384770c = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.surface"), 0);
                eVar.f384771d = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.format") != null) {
                eVar.f384774g = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.format"), 0);
                eVar.f384775h = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.autofloatcamera") != null) {
                eVar.f384772e = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.autofloatcamera"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.manufloat") != null) {
                eVar.f384773f = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.manufloat"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.back.enable") != null) {
                eVar.f384778k.f384755a = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.back.enable"), 0);
                eVar.f384779l = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.back.fps") != null) {
                eVar.f384778k.f384756b = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.back.fps"), 0);
                eVar.f384779l = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.back.orien") != null) {
                eVar.f384778k.f384757c = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.back.orien"), 0);
                eVar.f384779l = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.back.rotate") != null) {
                eVar.f384778k.f384758d = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.back.rotate"), 0);
                eVar.f384779l = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.back.isleft") != null) {
                eVar.f384778k.f384759e = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.back.isleft"), 0);
                eVar.f384779l = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.back.width") != null) {
                eVar.f384778k.f384760f = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.back.width"), 0);
                eVar.f384779l = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.back.height") != null) {
                eVar.f384778k.f384761g = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.back.height"), 0);
                eVar.f384779l = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.front.enable") != null) {
                eVar.f384776i.f384755a = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.front.enable"), 0);
                eVar.f384777j = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.front.fps") != null) {
                eVar.f384776i.f384756b = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.front.fps"), 0);
                eVar.f384777j = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.front.orien") != null) {
                eVar.f384776i.f384757c = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.front.orien"), 0);
                eVar.f384777j = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.front.rotate") != null) {
                eVar.f384776i.f384758d = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.front.rotate"), 0);
                eVar.f384777j = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.front.isleft") != null) {
                eVar.f384776i.f384759e = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.front.isleft"), 0);
                eVar.f384777j = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.front.width") != null) {
                eVar.f384776i.f384760f = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.front.width"), 0);
                eVar.f384777j = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.front.height") != null) {
                eVar.f384776i.f384761g = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.front.height"), 0);
                eVar.f384777j = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.videorecord.frotate") != null) {
                eVar.f384781n = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.videorecord.frotate"), 0);
                eVar.f384780m = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.videorecord.forientation") != null) {
                eVar.f384782o = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.videorecord.forientation"), 0);
                eVar.f384780m = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.videorecord.brotate") != null) {
                eVar.f384783p = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.videorecord.brotate"), 0);
                eVar.f384780m = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.videorecord.borientation") != null) {
                eVar.f384784q = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.videorecord.borientation"), 0);
                eVar.f384780m = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.videorecord.num") != null) {
                eVar.f384785r = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.videorecord.num"), 0);
                eVar.f384786s = true;
                eVar.f384780m = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.videorecord.api20") != null) {
                eVar.f384788u = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.videorecord.api20"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.setframerate") != null) {
                eVar.f384787t = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.setframerate"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.scannerFocusThreshold") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.scannerFocusThreshold"), 0);
                eVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.scannerImageQuality") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.scannerImageQuality"), 0);
                eVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.autoFocusTimeInterval") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.autoFocusTimeInterval"), 0);
                eVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.focusType") != null) {
                eVar.H = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.focusType"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.videorecord.num") != null) {
                eVar.f384785r = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.videorecord.num"), 0);
                eVar.f384786s = true;
                eVar.f384780m = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.videorecord.api20") != null) {
                eVar.f384788u = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.videorecord.api20"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.setframerate") != null) {
                eVar.f384787t = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.setframerate"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.useFixFPSMode") != null) {
                eVar.f384789v = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.useFixFPSMode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.useRangeFPSMode") != null) {
                eVar.f384790w = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.useRangeFPSMode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.setYUV420SPFormat") != null) {
                eVar.f384791x = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.setYUV420SPFormat"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.useMeteringMode") != null) {
                eVar.f384792y = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.useMeteringMode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.useContinueVideoFocusMode") != null) {
                eVar.f384793z = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.useContinueVideoFocusMode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.mUsestabilizationsupported") != null) {
                eVar.A = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.mUsestabilizationsupported"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.sightCameraID") != null) {
                eVar.B = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.sightCameraID"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.needEnhance") != null) {
                eVar.C = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.needEnhance"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.support480enc") != null) {
                eVar.D = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.support480enc"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.supportHWenc") != null) {
                eVar.E = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.supportHWenc"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.voipBeauty") != null) {
                eVar.I = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.voipBeauty"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.voipBeautyWhite") != null) {
                eVar.f384767J = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.voipBeautyWhite"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.enable720cap") != null) {
                eVar.F = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.enable720cap"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.mEnc720pCfg") != null) {
                eVar.G = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.mEnc720pCfg"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.stFilter") != null) {
                eVar.K = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.stFilter"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.stFilteroff") != null) {
                eVar.L = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.stFilteroff"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.fpsMin") != null) {
                eVar.M = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.fpsMin"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.fpsMax") != null) {
                eVar.N = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.fpsMax"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.autoRotate") != null) {
                eVar.O = x8.y((String) mapC.get(".deviceinfoconfig.voip.camera.autoRotate"), false);
            }
            if (mapC.get(".deviceinfoconfig.voip.camera.sharpenFilter") != null) {
                eVar.P = x8.O((String) mapC.get(".deviceinfoconfig.voip.camera.sharpenFilter"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.streamtype") != null) {
                cVar2 = cVar;
                cVar2.f384703b = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.streamtype"), 0);
                cVar2.f384701a = true;
            } else {
                cVar2 = cVar;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.smode") != null) {
                cVar2.f384705c = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.smode"), 0);
                cVar2.f384701a = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.omode") != null) {
                cVar2.f384707d = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.omode"), 0);
                cVar2.f384701a = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.ospeaker") != null) {
                cVar2.f384709e = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.ospeaker"), 0);
                cVar2.f384701a = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.operating") != null) {
                cVar2.f384711f = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.operating"), 0);
                cVar2.f384701a = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.moperating") != null) {
                cVar2.f384713g = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.moperating"), 0);
                cVar2.f384701a = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mstreamtype") != null) {
                cVar2.f384715h = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mstreamtype"), 0);
                cVar2.f384701a = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.recordmode") != null) {
                cVar2.f384717i = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.recordmode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.playenddelay") != null) {
                cVar2.f384719j = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.playenddelay"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.aecmode") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.aecmode"), 0);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.nsmode") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.nsmode"), 0);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.volummode") != null) {
                cVar2.f384721k = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.volummode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.sourcemode") != null) {
                cVar2.A = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.sourcemode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.micmode") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.micmode"), 0);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.speakerMode") != null) {
                cVar2.B = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.speakerMode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.phoneMode") != null) {
                cVar2.C = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.phoneMode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.deviceinfo.voipstreamType") != null) {
                cVar2.D = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.deviceinfo.voipstreamType"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.speakerstreamtype") != null) {
                cVar2.E = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.speakerstreamtype"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.phonestreamtype") != null) {
                cVar2.F = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.phonestreamtype"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.ringphonestream") != null) {
                cVar2.H = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.ringphonestream"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.ringphonemode") != null) {
                cVar2.I = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.ringphonemode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.ringspeakerstream") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.ringspeakerstream"), 0);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.ringspeakermode") != null) {
                cVar2.f384700J = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.ringspeakermode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.aecmodenew") != null) {
                cVar2.K = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.aecmodenew"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.nsmodenew") != null) {
                cVar2.L = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.nsmodenew"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.nsModeNewMulti") != null) {
                cVar2.M = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.nsModeNewMulti"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.voipfullbandcfg") != null) {
                cVar2.N = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.voipfullbandcfg"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agcmodenew") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agcmodenew"), 0);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agcmode") != null) {
                cVar2.O = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agcmode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agctargetdb") != null) {
                cVar2.P = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agctargetdb"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agcgaindb") != null) {
                cVar2.Q = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agcgaindb"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agcspkgaindb") != null) {
                cVar2.T = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agcspkgaindb"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agcphngaindb") != null) {
                cVar2.U = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agcphngaindb"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agchdsgaindb") != null) {
                cVar2.V = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agchdsgaindb"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.playvolvoip") != null) {
                cVar2.W = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.playvolvoip"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.playvolmt") != null) {
                cVar2.X = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.playvolmt"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agcflag") != null) {
                cVar2.R = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agcflag"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agclimiter") != null) {
                cVar2.S = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agclimiter"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agcCompRatio") != null) {
                cVar2.Y = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agcCompRatio"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agcDnGainThr") != null) {
                cVar2.Z = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agcDnGainThr"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.waveAgcMode") != null) {
                cVar2.f384702a0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.waveAgcMode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.waveAgcSpkGain") != null) {
                cVar2.f384704b0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.waveAgcSpkGain"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.waveAgcPhnGain") != null) {
                cVar2.f384706c0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.waveAgcPhnGain"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.waveAgcHeadsetGain") != null) {
                cVar2.f384708d0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.waveAgcHeadsetGain"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.waveAgcCRatio") != null) {
                cVar2.f384712f0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.waveAgcCRatio"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.waveAgcDnTHR") != null) {
                cVar2.f384714g0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.waveAgcDnTHR"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.waveAgcTarget") != null) {
                cVar2.f384710e0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.waveAgcTarget"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.waveAgcBase") != null) {
                cVar2.f384716h0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.waveAgcBase"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.waveAgcGainTHR") != null) {
                cVar2.f384718i0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.waveAgcGainTHR"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.waveAgcDampTHR") != null) {
                cVar2.f384720j0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.waveAgcDampTHR"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.waveAgcDamper") != null) {
                cVar2.f384722k0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.waveAgcDamper"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.inputvolumescale") != null) {
                cVar2.f384723l = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.inputvolumescale"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.outputvolumescale") != null) {
                cVar2.f384725m = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.outputvolumescale"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.inputvolumescaleforspeaker") != null) {
                cVar2.f384727n = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.inputvolumescaleforspeaker"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.outputvolumescaleforspeaker") != null) {
                cVar2.f384729o = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.outputvolumescaleforspeaker"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.ehanceheadsetec") != null) {
                cVar2.f384743v = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.ehanceheadsetec"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.setecmodelevelforheadset") != null) {
                cVar2.f384745w = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.setecmodelevelforheadset"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.setecmodelevelforspeaker") != null) {
                cVar2.f384747x = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.setecmodelevelforspeaker"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.enablespeakerenhanceec") != null) {
                cVar2.f384749y = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.enablespeakerenhanceec"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.enablerectimer") != null) {
                cVar2.f384724l0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.enablerectimer"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.enablePlayTimer") != null) {
                cVar2.f384726m0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.enablePlayTimer"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof0") != null) {
                cVar2.f384730o0[0] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof0"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof1") != null) {
                cVar2.f384730o0[1] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof1"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof2") != null) {
                cVar2.f384730o0[2] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof2"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof3") != null) {
                cVar2.f384730o0[3] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof3"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof4") != null) {
                cVar2.f384730o0[4] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof4"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof5") != null) {
                cVar2.f384730o0[5] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof5"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof6") != null) {
                cVar2.f384730o0[6] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof6"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof7") != null) {
                cVar2.f384730o0[7] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof7"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof8") != null) {
                cVar2.f384730o0[8] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof8"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof9") != null) {
                cVar2.f384730o0[9] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof9"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof10") != null) {
                cVar2.f384730o0[10] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof10"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof11") != null) {
                cVar2.f384730o0[11] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof11"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof12") != null) {
                cVar2.f384730o0[12] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof12"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof13") != null) {
                cVar2.f384730o0[13] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof13"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof14") != null) {
                cVar2.f384730o0[14] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctcof.cof14"), 0);
                cVar2.f384728n0 = 1;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.correctoff") != null && x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.correctoff"), 0) == 1) {
                cVar2.f384728n0 = 0;
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.outputvolumegainforphone") != null) {
                cVar2.f384731p = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.outputvolumegainforphone"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.outputvolumegainforspeaker") != null) {
                cVar2.f384733q = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.outputvolumegainforspeaker"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.noisegatestrength.cof0") != null) {
                cVar2.f384732p0[0] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.noisegatestrength.cof0"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.noisegatestrength.cof1") != null) {
                cVar2.f384732p0[1] = (short) x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.noisegatestrength.cof1"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agcrxflag") != null) {
                cVar2.f384750y0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agcrxflag"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agcrxtargetdb") != null) {
                cVar2.f384752z0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agcrxtargetdb"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agcrxgaindb") != null) {
                cVar2.A0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agcrxgaindb"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.agcrxlimiter") != null) {
                cVar2.B0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.agcrxlimiter"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.spkecenable") != null) {
                cVar2.f384734q0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.spkecenable"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.enableXnoiseSup") != null) {
                cVar2.f384751z = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.enableXnoiseSup"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.playenddelay") != null) {
                cVar2.f384719j = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.playenddelay"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dFlag") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dFlag"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim1") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim1"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim2") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim2"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim3") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim3"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim4") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim4"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim5") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim5"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim6") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim6"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim7") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim7"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim8") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dAzim8"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl1") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl1"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl2") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl2"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl3") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl3"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl4") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl4"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl5") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl5"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl6") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl6"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl7") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl7"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl8") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dElvl8"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.forbiddenUseSco") != null) {
                cVar2.f384735r = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.forbidSco"), -1);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.audioForbiddenStrategy") != null) {
                cVar2.f384737s = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.audioForbiddenStrategy"), -1);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.audioForbiddenRefreshTime") != null) {
                cVar2.f384739t = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.audioForbiddenRefreshTime"), -1);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.audioForbiddenRequestTimes") != null) {
                cVar2.f384741u = x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.audioForbiddenRequestTimes"), -1);
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dPhi") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dPhi"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dTheta1") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dTheta1"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.audio.mt3dTheta2") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.audio.mt3dTheta2"), -1);
                cVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.ipcall.speakermode") != null) {
                cVar2.f384738s0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.ipcall.speakermode"), 0);
                cVar2.f384736r0 = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.ipcall.phonemode") != null) {
                cVar2.f384740t0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.ipcall.phonemode"), 0);
                cVar2.f384736r0 = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.ipcall.sourcemode") != null) {
                cVar2.f384742u0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.ipcall.sourcemode"), 0);
                cVar2.f384736r0 = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.ipcall.streamtype") != null) {
                cVar2.f384744v0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.ipcall.streamtype"), 0);
                cVar2.f384736r0 = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.ipcall.speakerstreamtype") != null) {
                cVar2.f384746w0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.ipcall.speakerstreamtype"), 0);
                cVar2.f384736r0 = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.ipcall.phonestreamtype") != null) {
                cVar2.f384748x0 = x8.O((String) mapC.get(".deviceinfoconfig.voip.ipcall.phonestreamtype"), 0);
                cVar2.f384736r0 = true;
            }
            if (mapC.get(".deviceinfoconfig.voip.common.js") != null) {
                oVar.getClass();
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.js"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.js") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.js"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.stopbluetoothbr") != null) {
                oVar2 = oVar;
                oVar2.f384855a = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.stopbluetoothbr"), 0);
            } else {
                oVar2 = oVar;
            }
            if (mapC.get(".deviceinfoconfig.voip.common.stopbluetoothbu") != null) {
                oVar2.f384856b = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.stopbluetoothbu"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.setbluetoothscoon") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.setbluetoothscoon"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.startbluetoothsco") != null) {
                oVar2.f384857c = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.startbluetoothsco"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.voicesearchfastmode") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.voicesearchfastmode"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.pcmreadmode") != null) {
                oVar2.f384859e = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.pcmreadmode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.pcmbufferrate") != null) {
                oVar2.f384858d = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.pcmbufferrate"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.app") != null) {
                oVar2.f384860f = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.app"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.deviceinfo.voipapp") != null) {
                oVar2.f384872r = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.deviceinfo.voipapp"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.deviceinfo.voipappns") != null) {
                oVar2.f384873s = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.deviceinfo.voipappns"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.deviceinfo.voipappaec") != null) {
                oVar2.f384874t = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.deviceinfo.voipappaec"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.deviceinfo.voipappagc") != null) {
                oVar2.f384875u = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.deviceinfo.voipappagc"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.voipnewrenderer") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.voipnewrenderer"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.voipUseRemovePreviewCallback") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.voipUseRemovePreviewCallback"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.voipForceUseEncodeMode") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.voipForceUseEncodeMode"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.voipFaceBeautyUseHighRank") != null) {
                oVar2.f384879y = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.voipFaceBeautyUseHighRank"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.voipUseCameraApi2") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.voipUseCameraApi2"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.voipUseNewCameraModular") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.voipUseNewCameraModular"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.voipgpurgb2yuv") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.voipgpurgb2yuv"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.voipgpucrop") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.voipgpucrop"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.groupRs") != null) {
                oVar2.f384871q = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.groupRs"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.vmfd") != null) {
                oVar2.f384861g = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.vmfd"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.htcvoicemode") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.htcvoicemode"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.samsungvoicemode") != null) {
                oVar2.f384862h = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.samsungvoicemode"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.speexbufferrate") != null) {
                oVar2.f384863i = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.speexbufferrate"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.linespe") != null) {
                oVar2.f384864j = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.linespe"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.fixspan") != null) {
                oVar2.f384870p = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.fixspan"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.extvideo") != null) {
                oVar2.f384865k = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.extvideo"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.extvideosam") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.extvideosam"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.sysvideodegree") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.sysvideodegree"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.mmnotify") != null) {
                oVar2.f384867m = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.mmnotify"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.extsharevcard") != null) {
                oVar2.f384866l = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.extsharevcard"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.audioformat") != null) {
                oVar2.f384868n = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.audioformat"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.qrcam") != null) {
                oVar2.f384869o = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.qrcam"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.sysvideofdegree") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.sysvideofdegree"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.audioformat") != null) {
                oVar2.f384868n = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.audioformat"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.qrcam") != null) {
                oVar2.f384869o = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.qrcam"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.base") != null) {
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.packageinfo") != null) {
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.classloader") != null) {
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.resources") != null) {
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.sysvideofp") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.sysvideofp"), 0);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.extstoragedir") != null) {
                oVar2.f384880z = (String) mapC.get(".deviceinfoconfig.voip.common.extstoragedir");
            }
            if (mapC.get(".deviceinfoconfig.voip.common.extpubdir") != null) {
                oVar2.A = (String) mapC.get(".deviceinfoconfig.voip.common.extpubdir");
            }
            if (mapC.get(".deviceinfoconfig.voip.common.extdatadir") != null) {
                oVar2.B = (String) mapC.get(".deviceinfoconfig.voip.common.extdatadir");
            }
            if (mapC.get(".deviceinfoconfig.voip.common.extrootdir") != null) {
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.extstoragestate") != null) {
                oVar2.C = (String) mapC.get(".deviceinfoconfig.voip.common.extstoragestate");
            }
            if (mapC.get(".deviceinfoconfig.voip.common.extcachedir") != null) {
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.extvideoplayer") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.extvideoplayer"), -1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.loadDrawable") != null) {
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.loadXmlResourceParser") != null) {
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.sensorNearFar") != null && 1 == x8.O((String) mapC.get(".deviceinfoconfig.voip.common.sensorNearFar"), 0)) {
                int i16 = SensorController.f181936p;
            }
            if (mapC.get(".deviceinfoconfig.voip.common.sensorNearFarDivideRatio") != null) {
                SensorController.f181935o = x8.F((String) mapC.get(".deviceinfoconfig.voip.common.sensorNearFarDivideRatio"), 0.0d);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.sightFullType") != null) {
                oVar2.D = (String) mapC.get(".deviceinfoconfig.voip.common.sightFullType");
            }
            if (mapC.get(".deviceinfoconfig.voip.common.slyTextureView") != null) {
                oVar2.E = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.slyTextureView"), -1);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.checkSightDraftMd5") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.checkSightDraftMd5"), 1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.swipeBackConfig") != null) {
                int iO = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.swipeBackConfig"), 1);
                oVar.getClass();
                p002do.a.b(iO == 1);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.canDecodeWebp") != null) {
                oVar2.F = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.canDecodeWebp"), 1);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.isScanZoom") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.isScanZoom"), -1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.scanMaxZoomDivideRatio") != null) {
                x8.F((String) mapC.get(".deviceinfoconfig.voip.common.scanMaxZoomDivideRatio"), -1.0d);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.notificationSetMode") != null) {
                oVar2.G = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.notificationSetMode"), -1);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.hevcTransCodeMediaCodec") != null) {
                oVar2.H = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.hevcTransCodeMediaCodec"), -1);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.videoSupportHevcDecode") != null) {
                oVar2.I = x8.O((String) mapC.get(".deviceinfoconfig.voip.common.videoSupportHevcDecode"), -1);
            }
            if (mapC.get(".deviceinfoconfig.voip.common.checkOnPauseWindowsFocus") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.checkOnPauseWindowsFocus"), 1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.vcodec1MaxEncRes") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.vcodec1MaxEncRes"), -1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.vcodec2MaxEncRes") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.vcodec2MaxEncRes"), -1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.hw264MaxEncRes") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.hw264MaxEncRes"), -1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.hw265MaxEncRes") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.hw265MaxEncRes"), -1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.vcodec1MixMaxEncRes") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.vcodec1MixMaxEncRes"), -1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.vcodec1MaxDecRes") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.vcodec1MaxDecRes"), -1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.vcodec2MaxDecRes") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.vcodec2MaxDecRes"), -1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.hw264MaxDecRes") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.hw264MaxDecRes"), -1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.hw265MaxDecRes") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.hw265MaxDecRes"), -1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.common.vcodec1MaxDecRes") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.common.vcodec1MixMaxDecRes"), -1);
                oVar.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.mediaRecorder.useThisInfo") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.mediaRecorder.useThisInfo"), 0);
                o1Var.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.mediaRecorder.width") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.mediaRecorder.width"), 0);
                o1Var.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.mediaRecorder.height") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.mediaRecorder.height"), 0);
                o1Var.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.mediaRecorder.frameRate") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.mediaRecorder.frameRate"), 0);
                o1Var.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.mediaRecorder.encodingBitRate") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.mediaRecorder.encodingBitRate"), 0);
                o1Var.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.mediaRecorder.useSystem") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.mediaRecorder.useSystem"), 0);
                o1Var.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.mediaRecorder.yuv420SPSeek") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.mediaRecorder.yuv420SPSeek"), 0);
                o1Var.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.mediaRecorder.useMediaCodecEncodeAAC") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.mediaRecorder.useMediaCodecEncodeAAC"), 0);
                o1Var.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.mediaRecorder.AACSampleRate") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.mediaRecorder.AACSampleRate"), 0);
                o1Var.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.mediaRecorder.useTextureViewForCamera") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.mediaRecorder.useTextureViewForCamera"), 0);
                o1Var.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.mediaRecorder.useFDWithFileSize") != null) {
                o1Var.f384882a = x8.O((String) mapC.get(".deviceinfoconfig.voip.mediaRecorder.useFDWithFileSize"), 0);
            }
            if (mapC.get(".deviceinfoconfig.voip.webview.notifythread") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.voip.webview.notifythread"), 0);
                x1Var.getClass();
            }
            if (mapC.get(".deviceinfoconfig.voip.webview.forceUseSysWebView") != null) {
                if (x8.O((String) mapC.get(".deviceinfoconfig.voip.webview.forceUseSysWebView"), 0) == 1) {
                    x1Var2 = x1Var;
                    z16 = true;
                } else {
                    z16 = false;
                    x1Var2 = x1Var;
                }
                x1Var2.f384978a = z16;
                m2.j("MicroMsg.DeviceInfoParser", "save forceusesystemwebview = %b", Boolean.valueOf(z16));
                a3.b().getSharedPreferences("com.tencent.mm_webview_x5_preferences", 4).edit().putBoolean("tbs_force_user_sys_webview", x1Var2.f384978a).commit();
            }
            oVar.a();
            int iO2 = x8.O((String) mapC.get(".deviceinfoconfig.fingerprint.forceFingerprintStatus"), 0);
            int iO3 = x8.O((String) mapC.get(".deviceinfoconfig.fingerprint.supportExportEntrance"), 0);
            m2.j("MicroMsg.DeviceInfoParser", "hy: got fingerprint force status: %d", Integer.valueOf(iO2));
            if (z0Var != null) {
                z0Var.b(iO2);
                z0Var.a(iO3);
            }
            int iO4 = x8.O((String) mapC.get(".deviceinfoconfig.soter.isSupport"), 0);
            m2.j("MicroMsg.DeviceInfoParser", "hy: get soter status: %d", Integer.valueOf(iO4));
            if (u1Var != null) {
                u1Var.b(iO4 >= 1);
                u1Var.a(iO4);
            }
            if (iO2 == 11 && iO3 == 11 && u1Var != null) {
                z0Var.b(1);
                z0Var.a(1);
                u1Var.b(true);
                u1Var.a(1);
                m2.i("MicroMsg.DeviceInfoParser", "py: hw patch is available now!");
            }
            m2.j("MicroMsg.DeviceInfoParser", "lm: got PublicNum: %s", (String) mapC.get(".deviceinfoconfig.freeWifi.operations.bizUserName"));
            Map mapC2 = da.c(str, "manufacturerName", null);
            m2.j("MicroMsg.DeviceInfoParser", "lm: got manufacturerNameMaps: %s", mapC2);
            if (h1Var != null) {
                h1Var.a(mapC2);
            }
            int iO5 = x8.O((String) mapC.get(".deviceinfoconfig.style.swipback"), 0);
            m2.j("MicroMsg.DeviceInfoParser", "lm: got swipback: %d", Integer.valueOf(iO5));
            if (h1Var != null) {
                h1Var.b(iO5);
            }
            int iO6 = x8.O((String) mapC.get(".deviceinfoconfig.game.isLimit"), 0);
            String str3 = (String) mapC.get(".deviceinfoconfig.game.limitPrompt");
            m2.j("MicroMsg.DeviceInfoParser", "lm: get game status: %d,gamePrompt:%s", Integer.valueOf(iO6), str3);
            if (bVar != null) {
                bVar.a(iO6 == 1);
                bVar.b(str3);
            }
            if (mapC.get(".deviceinfoconfig.appbrand.enableV8Lite") != null) {
                a.f384697a = x8.y((String) mapC.get(".deviceinfoconfig.appbrand.enableV8Lite"), false);
            }
            if (mapC.get(".deviceinfoconfig.debug.multitalkSdkApply") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.debug.multitalkSdkApply"), 0);
            }
            if (mapC.get(".deviceinfoconfig.debug.screenPcCastDebug") != null) {
                oVar2.f384876v = x8.O((String) mapC.get(".deviceinfoconfig.debug.screenPcCastDebug"), 0);
            }
            if (mapC.get(".deviceinfoconfig.debug.screenPcCastUseAsyncCodec") != null) {
                oVar2.f384877w = x8.O((String) mapC.get(".deviceinfoconfig.debug.screenPcCastUseAsyncCodec"), 0);
            }
            if (mapC.get(".deviceinfoconfig.debug.screenCast2PcRenderUseAsyncCodec") != null) {
                oVar2.f384878x = x8.O((String) mapC.get(".deviceinfoconfig.debug.screenCast2PcRenderUseAsyncCodec"), 0);
            }
            if (mapC.get(".deviceinfoconfig.debug.screenCast2PcDebugIgnoreScan") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.debug.screenCast2PcDebugIgnoreScan"), 0);
            }
            if (mapC.get(".deviceinfoconfig.debug.blackBoardProjectDebug") != null) {
                x8.O((String) mapC.get(".deviceinfoconfig.debug.blackBoardProjectDebug"), 0);
            }
            int iO7 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.recordertype"), -1);
            int iO8 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.needRotateEachFrame"), -1);
            int iO9 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.enableHighResolutionRecord"), -1);
            int iO10 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.landscapeRecordModeEnable"), -1);
            int iO11 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.transcodeDecoderType"), -1);
            int iO12 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.mediaPlayerType"), -1);
            int iO13 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.strategyMask"), -1);
            int iO14 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.recorderOption"), -1);
            int iO15 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.useMetering"), -1);
            int iO16 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.transcodeEncoderType"), -1);
            int iO17 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.checkSendVideoBitrate"), -1);
            int iO18 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.cpuCrop"), -1);
            int iO19 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.storyRecorderType"), -1);
            int iO20 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.backgroundRemux"), -1);
            int iO21 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.emojiPreviewSize"), -1);
            try {
                int iO22 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.emojiStickerSampleSize"), -1);
                int iO23 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.emojiUseSmallModel"), -1);
                int iO24 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.emojiUseGpuSegment"), -1);
                int iO25 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.c2cRemuxUseSoftEncode"), -1);
                int iO26 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.snsRemuxUseSoftEncode"), -1);
                int iO27 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.takePhotoAlignType"), -1);
                int iO28 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.nativeToThumb"), -1);
                int iO29 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.HWQPCfg"), -1);
                int iO30 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.useCameraApi2"), -1);
                int iO31 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.fullFuncApi2"), -1);
                int iO32 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.camera2UseRecordStream"), -1);
                int iO33 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.vendorCameraEffectSupported"), -1);
                int iO34 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.useImageStreamCapture"), -1);
                int iO35 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.useRenderScriptCropImage"), -1);
                int iO36 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.isVendorDebugModeSupported"), -1);
                int iO37 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.captureHwHevcEncodeEnable"), -1);
                int iO38 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.captureSwHevcEncodeEnable"), -1);
                int iO39 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.remuxHwHevcEncodeEnable"), -1);
                int iO40 = x8.O((String) mapC.get(".deviceinfoconfig.mmsight.remuxSwHevcEncodeEnable"), -1);
                if (g1Var != null) {
                    g1Var.f384799a = iO7;
                    g1Var.f384800b = iO8;
                    g1Var.f384801c = iO9;
                    g1Var.f384802d = iO10;
                    g1Var.f384803e = iO11;
                    g1Var.f384804f = iO12;
                    g1Var.f384805g = iO13;
                    g1Var.f384806h = iO14;
                    g1Var.f384807i = iO15;
                    g1Var.f384808j = iO16;
                    g1Var.f384809k = iO17;
                    g1Var.f384812n = iO21;
                    g1Var.f384813o = iO22;
                    g1Var.f384814p = iO23;
                    g1Var.f384815q = iO24;
                    g1Var.f384823y = iO25;
                    g1Var.f384824z = iO26;
                    g1Var.B = iO27;
                    g1Var.C = iO28;
                    g1Var.A = iO29;
                    g1Var.f384816r = iO30;
                    g1Var.f384818t = iO31;
                    g1Var.f384817s = iO32;
                    g1Var.f384819u = iO33;
                    g1Var.f384820v = iO34;
                    g1Var.f384821w = iO35;
                    g1Var.f384822x = iO36;
                    g1Var.D = iO37;
                    g1Var.E = iO38;
                    g1Var.F = iO39;
                    g1Var.G = iO40;
                    str2 = "MicroMsg.DeviceInfoParser";
                    try {
                        m2.j(str2, "get mmSightRecorderInfo: %s", g1Var.toString());
                    } catch (Exception e17) {
                        e = e17;
                        exc = e;
                        m2.n(str2, exc, "", new Object[0]);
                        return false;
                    }
                } else {
                    str2 = "MicroMsg.DeviceInfoParser";
                }
                if (g1Var2 == null) {
                    return true;
                }
                g1Var2.f384799a = iO19;
                g1Var2.f384800b = iO8;
                g1Var2.f384801c = iO9;
                g1Var2.f384802d = iO10;
                g1Var2.f384803e = iO11;
                g1Var2.f384804f = iO12;
                g1Var2.f384805g = iO13;
                g1Var2.f384806h = iO14;
                g1Var2.f384807i = iO15;
                g1Var2.f384808j = iO16;
                g1Var2.f384809k = iO17;
                g1Var2.f384810l = iO18;
                g1Var2.f384811m = iO20;
                m2.j(str2, "get mmStoryRecorderInfo: %s", g1Var2.toString());
                return true;
            } catch (Exception e18) {
                e = e18;
                str2 = "MicroMsg.DeviceInfoParser";
            }
        } catch (Exception e19) {
            exc = e19;
            str2 = "MicroMsg.DeviceInfoParser";
            m2.n(str2, exc, "", new Object[0]);
            return false;
        }
    }
}

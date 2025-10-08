package gp;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AppBrandVoipCheckIsDeviceUsingEvent;
import com.tencent.mm.autogen.events.FaceFlashStateEvent;
import com.tencent.mm.autogen.events.FinderLiveStateActionEvent;
import com.tencent.mm.autogen.events.FinderVideoStateActionEvent;
import com.tencent.mm.autogen.events.LiveStateActionEvent;
import com.tencent.mm.autogen.events.MultiTalkActionEvent;
import com.tencent.mm.autogen.events.TingChatRoomStateActionEvent;
import com.tencent.mm.autogen.events.VoipCheckIsDeviceUsingEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import dl.bj;
import dl.qd;
import dl.r9;
import dl.v00;
import dl.wy;
import dl.z;
import dl.zb;
import tw4.e1;
import tw4.u7;

/* loaded from: classes9.dex */
public abstract class b {
    public static boolean A() {
        TingChatRoomStateActionEvent tingChatRoomStateActionEvent = new TingChatRoomStateActionEvent();
        tingChatRoomStateActionEvent.e();
        wy wyVar = tingChatRoomStateActionEvent.f52233g;
        boolean z16 = wyVar.f214510a && wyVar.f214511b;
        m2.j("MicroMsg.DeviceOccupy", "checkTingChatRoomStateExist isExist %b ", Boolean.valueOf(z16));
        return z16;
    }

    public static boolean B(Context context, boolean z16) {
        boolean zA = A();
        m2.j("MicroMsg.DeviceOccupy", "checkTingChatRoomStateExist isExist %b ", Boolean.valueOf(zA));
        if (zA && z16 && context != null) {
            u7.makeText(context, R.string.n5d, 0).show();
        }
        return zA;
    }

    public static boolean C(Context context) {
        VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
        voipCheckIsDeviceUsingEvent.e();
        v00 v00Var = voipCheckIsDeviceUsingEvent.f52284g;
        if (!v00Var.f214313c) {
            if (m(context, true, null) || q(context, true) || B(context, true)) {
                return true;
            }
            s(context);
            return false;
        }
        m2.j("MicroMsg.DeviceOccupy", "isVoiceUsing", null);
        String strG = G(context, v00Var.f214311a);
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = strG;
        b4Var.c();
        return v00Var.f214313c;
    }

    public static boolean D(Context context, DialogInterface.OnClickListener onClickListener) {
        VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
        voipCheckIsDeviceUsingEvent.e();
        v00 v00Var = voipCheckIsDeviceUsingEvent.f52284g;
        if (v00Var.f214313c) {
            m2.j("MicroMsg.DeviceOccupy", "isVoiceUsing", null);
            e1.x(context, "", G(context, v00Var.f214311a), context.getString(R.string.vi), onClickListener);
            return v00Var.f214313c;
        }
        if (q(context, true) || B(context, true)) {
            return true;
        }
        s(context);
        return false;
    }

    public static boolean E() {
        VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
        voipCheckIsDeviceUsingEvent.e();
        return voipCheckIsDeviceUsingEvent.f52284g.f214312b;
    }

    public static boolean F(Context context, boolean z16) {
        VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
        voipCheckIsDeviceUsingEvent.e();
        v00 v00Var = voipCheckIsDeviceUsingEvent.f52284g;
        if (v00Var.f214313c && z16) {
            u7.makeText(context, G(context, v00Var.f214311a), 0).show();
        }
        return v00Var.f214313c;
    }

    public static String G(Context context, boolean z16) {
        return z16 ? context.getString(R.string.aqd) : context.getString(R.string.aqf);
    }

    public static boolean H() {
        MultiTalkActionEvent multiTalkActionEvent = new MultiTalkActionEvent();
        multiTalkActionEvent.f51849g.f212324a = 1;
        multiTalkActionEvent.e();
        return multiTalkActionEvent.f51850h.f212425a;
    }

    public static boolean a() {
        AppBrandVoipCheckIsDeviceUsingEvent appBrandVoipCheckIsDeviceUsingEvent = new AppBrandVoipCheckIsDeviceUsingEvent();
        appBrandVoipCheckIsDeviceUsingEvent.e();
        z zVar = appBrandVoipCheckIsDeviceUsingEvent.f51332g;
        m2.j("MicroMsg.DeviceOccupy", "checkAppBrandCameraUsing isVoiceUsing:%b, isCameraUsing:%b", Boolean.valueOf(zVar.f214690b), Boolean.valueOf(zVar.f214689a));
        if (zVar.f214689a) {
            m2.j("MicroMsg.DeviceOccupy", "app brand voip camera using", null);
        }
        return zVar.f214689a;
    }

    public static boolean b(Context context) {
        return c(context, true);
    }

    public static boolean c(Context context, boolean z16) {
        AppBrandVoipCheckIsDeviceUsingEvent appBrandVoipCheckIsDeviceUsingEvent = new AppBrandVoipCheckIsDeviceUsingEvent();
        appBrandVoipCheckIsDeviceUsingEvent.e();
        z zVar = appBrandVoipCheckIsDeviceUsingEvent.f51332g;
        m2.j("MicroMsg.DeviceOccupy", "checkAppBrandCameraUsingAndShowToast isVoiceUsing:%b, isCameraUsing:%b", Boolean.valueOf(zVar.f214690b), Boolean.valueOf(zVar.f214689a));
        if (zVar.f214689a) {
            m2.j("MicroMsg.DeviceOccupy", "app brand voip camera using", null);
            if (z16) {
                co.a.makeText(context, G(context, zVar.f214689a), 0).show();
            }
        }
        return zVar.f214689a;
    }

    public static boolean d() {
        AppBrandVoipCheckIsDeviceUsingEvent appBrandVoipCheckIsDeviceUsingEvent = new AppBrandVoipCheckIsDeviceUsingEvent();
        appBrandVoipCheckIsDeviceUsingEvent.e();
        z zVar = appBrandVoipCheckIsDeviceUsingEvent.f51332g;
        m2.j("MicroMsg.DeviceOccupy", "checkAppBrandVoiceUsing isVoiceUsing:%b, isCameraUsing:%b", Boolean.valueOf(zVar.f214690b), Boolean.valueOf(zVar.f214689a));
        if (zVar.f214690b) {
            m2.j("MicroMsg.DeviceOccupy", "app brand voip voice using", null);
        }
        return zVar.f214690b;
    }

    public static boolean e(Context context) {
        AppBrandVoipCheckIsDeviceUsingEvent appBrandVoipCheckIsDeviceUsingEvent = new AppBrandVoipCheckIsDeviceUsingEvent();
        appBrandVoipCheckIsDeviceUsingEvent.e();
        z zVar = appBrandVoipCheckIsDeviceUsingEvent.f51332g;
        m2.j("MicroMsg.DeviceOccupy", "checkAppBrandVoiceUsingAndShowToast isVoiceUsing:%b, isCameraUsing:%b", Boolean.valueOf(zVar.f214690b), Boolean.valueOf(zVar.f214689a));
        if (zVar.f214690b) {
            m2.j("MicroMsg.DeviceOccupy", "app brand voip voice using", null);
            e1.x(context, "", G(context, zVar.f214689a), context.getString(R.string.vi), new a());
        }
        return zVar.f214690b;
    }

    public static boolean f(Context context, DialogInterface.OnClickListener onClickListener) {
        AppBrandVoipCheckIsDeviceUsingEvent appBrandVoipCheckIsDeviceUsingEvent = new AppBrandVoipCheckIsDeviceUsingEvent();
        appBrandVoipCheckIsDeviceUsingEvent.e();
        z zVar = appBrandVoipCheckIsDeviceUsingEvent.f51332g;
        m2.j("MicroMsg.DeviceOccupy", "checkAppBrandVoiceUsingAndShowToast isVoiceUsing:%b, isCameraUsing:%b", Boolean.valueOf(zVar.f214690b), Boolean.valueOf(zVar.f214689a));
        if (zVar.f214690b) {
            m2.j("MicroMsg.DeviceOccupy", "app brand voip voice using", null);
            e1.x(context, "", G(context, zVar.f214689a), context.getString(R.string.vi), onClickListener);
        }
        return zVar.f214690b;
    }

    public static boolean g(Context context) {
        return i(context, true, null);
    }

    public static boolean h(Context context, boolean z16, DialogInterface.OnClickListener onClickListener) {
        VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
        voipCheckIsDeviceUsingEvent.e();
        v00 v00Var = voipCheckIsDeviceUsingEvent.f52284g;
        if (!v00Var.f214312b) {
            t(context, onClickListener);
            return false;
        }
        m2.j("MicroMsg.DeviceOccupy", "isCameraUsing", null);
        if (z16) {
            e1.x(context, "", G(context, v00Var.f214311a), context.getString(R.string.vi), onClickListener);
        }
        return v00Var.f214312b;
    }

    public static boolean i(Context context, boolean z16, Bundle bundle) {
        VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
        voipCheckIsDeviceUsingEvent.e();
        v00 v00Var = voipCheckIsDeviceUsingEvent.f52284g;
        if (v00Var.f214312b) {
            m2.j("MicroMsg.DeviceOccupy", "isCameraUsing", null);
            if (z16) {
                String strG = G(context, v00Var.f214311a);
                int i16 = c4.f198366n;
                b4 b4Var = new b4(context);
                b4Var.f198353c = strG;
                b4Var.c();
            }
            return v00Var.f214312b;
        }
        if (m(context, z16, bundle)) {
            return true;
        }
        LiveStateActionEvent liveStateActionEvent = new LiveStateActionEvent();
        liveStateActionEvent.e();
        liveStateActionEvent.f51824g.getClass();
        Boolean bool = Boolean.FALSE;
        m2.j("MicroMsg.DeviceOccupy", "isLiving %b isAnchor %b isAudioMicing %s isVideoMicing %s", bool, bool, bool, bool);
        return false;
    }

    public static int j() {
        if (E()) {
            return 1;
        }
        VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
        voipCheckIsDeviceUsingEvent.e();
        if (voipCheckIsDeviceUsingEvent.f52284g.f214313c) {
            return 2;
        }
        if (x(a3.f181960a)) {
            return 3;
        }
        return H() ? 4 : 0;
    }

    public static boolean k(Context context, DialogInterface.OnClickListener onClickListener) {
        FaceFlashStateEvent faceFlashStateEvent = new FaceFlashStateEvent();
        faceFlashStateEvent.e();
        r9 r9Var = faceFlashStateEvent.f51581g;
        if (!r9Var.f213984a) {
            return false;
        }
        m2.j("MicroMsg.DeviceOccupy", "is Face page exist", null);
        e1.x(context, "", context.getString(R.string.c72), context.getString(R.string.vi), onClickListener);
        return r9Var.f213984a;
    }

    public static boolean l(Context context, boolean z16) {
        FinderLiveStateActionEvent finderLiveStateActionEvent = new FinderLiveStateActionEvent();
        finderLiveStateActionEvent.e();
        zb zbVar = finderLiveStateActionEvent.f51641g;
        m2.j("MicroMsg.DeviceOccupy", "checkFinderLive isLiving %b isAnchor %b", Boolean.valueOf(zbVar.f214729a), Boolean.valueOf(zbVar.f214730b));
        boolean z17 = zbVar.f214729a || zbVar.f214734f;
        if (z17 && z16) {
            u7.makeText(context, zbVar.f214730b ? context.getString(R.string.e2g) : context.getString(R.string.e2j), 0).show();
        }
        return z17;
    }

    public static boolean m(Context context, boolean z16, Bundle bundle) {
        FinderLiveStateActionEvent finderLiveStateActionEvent = new FinderLiveStateActionEvent();
        finderLiveStateActionEvent.e();
        zb zbVar = finderLiveStateActionEvent.f51641g;
        m2.j("MicroMsg.DeviceOccupy", "checkFinderLive isLiving %b isAnchor %b", Boolean.valueOf(zbVar.f214729a), Boolean.valueOf(zbVar.f214730b));
        boolean z17 = zbVar.f214729a && zbVar.f214730b;
        boolean z18 = zbVar.f214732d;
        boolean z19 = zbVar.f214733e;
        boolean z26 = bundle != null ? bundle.getBoolean("CLICK_ENTER_SCAN", false) : false;
        boolean z27 = zbVar.f214734f;
        boolean z28 = ((!z26 && !z27) || z18 || z19) ? false : true;
        m2.j("MicroMsg.DeviceOccupy", "isAnchorLinkMic %b isEnterScan %b isMicIntercomEnable %b isFloatModeBeforePost %b", Boolean.valueOf(z18), Boolean.valueOf(z26), Boolean.valueOf(z19), Boolean.valueOf(z27));
        boolean z29 = z17 && !z28;
        if (z29 && z16) {
            u7.makeText(context, z18 ? context.getString(R.string.e2h) : z19 ? context.getString(R.string.e2i) : zbVar.f214730b ? context.getString(R.string.e2g) : context.getString(R.string.e2j), 0).show();
        }
        return z29;
    }

    public static boolean n(Context context, boolean z16) {
        FinderLiveStateActionEvent finderLiveStateActionEvent = new FinderLiveStateActionEvent();
        finderLiveStateActionEvent.e();
        zb zbVar = finderLiveStateActionEvent.f51641g;
        m2.j("MicroMsg.DeviceOccupy", "checkFinderLive isLiving %b isAnchor %b", Boolean.valueOf(zbVar.f214729a), Boolean.valueOf(zbVar.f214730b));
        boolean z17 = zbVar.f214729a && !zbVar.f214730b && zbVar.f214731c;
        if (z17 && z16) {
            u7.makeText(context, zbVar.f214730b ? context.getString(R.string.e2g) : context.getString(R.string.e2j), 0).show();
        }
        return z17;
    }

    public static boolean o(Context context, boolean z16) {
        FinderLiveStateActionEvent finderLiveStateActionEvent = new FinderLiveStateActionEvent();
        finderLiveStateActionEvent.e();
        zb zbVar = finderLiveStateActionEvent.f51641g;
        boolean z17 = zbVar.f214732d;
        boolean z18 = zbVar.f214733e;
        m2.j("MicroMsg.DeviceOccupy", "checkFinderLiveStateAsVisitorMicOrIntercom isLiving %b isAnchor %b isLinkMic %b isMicIntercomEnable %b", Boolean.valueOf(zbVar.f214729a), Boolean.valueOf(zbVar.f214730b), Boolean.valueOf(z17), Boolean.valueOf(z18));
        boolean z19 = zbVar.f214729a && !zbVar.f214730b && (z17 || z18);
        if (z19 && z16) {
            u7.makeText(context, z17 ? context.getString(R.string.e2h) : z18 ? context.getString(R.string.e2i) : context.getString(R.string.e2j), 0).show();
        }
        return z19;
    }

    public static boolean p() {
        FinderLiveStateActionEvent finderLiveStateActionEvent = new FinderLiveStateActionEvent();
        finderLiveStateActionEvent.e();
        zb zbVar = finderLiveStateActionEvent.f51641g;
        m2.j("MicroMsg.DeviceOccupy", "checkFinderLiveStatePlaying isLiving %b isAnchor %b", Boolean.valueOf(zbVar.f214729a), Boolean.valueOf(zbVar.f214730b));
        return zbVar.f214729a && !zbVar.f214730b;
    }

    public static boolean q(Context context, boolean z16) {
        FinderVideoStateActionEvent finderVideoStateActionEvent = new FinderVideoStateActionEvent();
        finderVideoStateActionEvent.e();
        qd qdVar = finderVideoStateActionEvent.f51683g;
        m2.j("MicroMsg.DeviceOccupy", "checkFinderVideoState isExist %b ", Boolean.valueOf(qdVar.f213911a));
        if (qdVar.f213911a && z16 && context != null) {
            u7.makeText(context, R.string.elf, 0).show();
        }
        return qdVar.f213911a;
    }

    public static boolean r() {
        LiveStateActionEvent liveStateActionEvent = new LiveStateActionEvent();
        liveStateActionEvent.e();
        bj bjVar = liveStateActionEvent.f51824g;
        bjVar.getClass();
        Boolean bool = Boolean.FALSE;
        bjVar.getClass();
        m2.j("MicroMsg.DeviceOccupy", "isLiving %b isAnchor %b", bool, bool);
        bjVar.getClass();
        return false;
    }

    public static boolean s(Context context) {
        t(context, null);
        return false;
    }

    public static boolean t(Context context, DialogInterface.OnClickListener onClickListener) {
        LiveStateActionEvent liveStateActionEvent = new LiveStateActionEvent();
        liveStateActionEvent.e();
        bj bjVar = liveStateActionEvent.f51824g;
        bjVar.getClass();
        Boolean bool = Boolean.FALSE;
        bjVar.getClass();
        m2.j("MicroMsg.DeviceOccupy", "isLiving %b isAnchor %b", bool, bool);
        bjVar.getClass();
        return false;
    }

    public static boolean u(Context context, boolean z16) {
        LiveStateActionEvent liveStateActionEvent = new LiveStateActionEvent();
        liveStateActionEvent.e();
        bj bjVar = liveStateActionEvent.f51824g;
        bjVar.getClass();
        Boolean bool = Boolean.FALSE;
        bjVar.getClass();
        m2.j("MicroMsg.DeviceOccupy", "checkFinderLiveStatePlaying isLiving %b isAnchor %b", bool, bool);
        bjVar.getClass();
        return false;
    }

    public static boolean v(Context context) {
        if (!H()) {
            return false;
        }
        m2.j("MicroMsg.DeviceOccupy", "isMultiTalking", null);
        String string = context.getString(R.string.aqf);
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = string;
        b4Var.c();
        return true;
    }

    public static boolean w(Context context, DialogInterface.OnClickListener onClickListener) {
        if (!H()) {
            return false;
        }
        m2.j("MicroMsg.DeviceOccupy", "isMultiTalking", null);
        String string = context.getString(R.string.aqf);
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = string;
        b4Var.c();
        return true;
    }

    public static boolean x(Context context) {
        MultiTalkActionEvent multiTalkActionEvent = new MultiTalkActionEvent();
        multiTalkActionEvent.f51849g.f212324a = 2;
        multiTalkActionEvent.e();
        return multiTalkActionEvent.f51850h.f212425a;
    }

    public static boolean y() {
        boolean z16 = l(null, false) || q(null, false) || B(null, false);
        m2.j("MicroMsg.DeviceOccupy", "checkMutePlay=" + z16, null);
        return z16;
    }

    public static boolean z(Context context) {
        boolean zFa = p5.fa();
        if (zFa) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = context.getString(R.string.aqe);
            b4Var.c();
        }
        return zFa;
    }
}

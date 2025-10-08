package gr2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Process;
import b10.b0;
import b10.c0;
import b10.d0;
import bv4.n0;
import ce3.r;
import cm3.i;
import com.tencent.mm.R;
import com.tencent.mm.app.p7;
import com.tencent.mm.feature.avatar.k0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.pigeon.settings.FlutterSettingApi;
import com.tencent.pigeon.settings.FlutterSettingCallback;
import df4.y;
import ff4.h;
import hp3.g;
import i70.e;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.PluginRegistry;
import kotlin.jvm.internal.o;
import l44.a0;
import np3.c;
import np3.d;
import np3.m;
import nt0.na;
import nt0.w1;
import p53.u0;
import p80.q0;
import q80.w0;
import r53.i3;
import rg0.j1;
import s53.h0;
import tl3.i0;
import tw4.e1;

/* loaded from: classes9.dex */
public final class b implements FlutterSettingApi, FlutterPlugin, ActivityAware, PluginRegistry.ActivityResultListener, b0 {

    /* renamed from: d */
    public Activity f255492d;

    /* renamed from: e */
    public FlutterSettingCallback f255493e;

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public String getDisplayUsername() {
        String strD = w1.d();
        String strS = w1.s();
        if (!x8.K0(strD)) {
            return strD;
        }
        if (d3.y3(strS)) {
            return null;
        }
        return strS;
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public String getDistrict() {
        na naVarA = na.a();
        String strD = naVarA.d();
        if (strD == null) {
            strD = "";
        }
        String strC = naVarA.c();
        return ((o53.a) ((u0) n0.c(u0.class))).ma(strD) + ' ' + (strC != null ? strC : "");
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public String getNickname() {
        Object objL = j1.u().d().l(4, null);
        if (objL instanceof String) {
            return (String) objL;
        }
        return null;
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public String getPatTail() {
        Object objM = j1.u().d().m(y2.USERINFO_PAT_SUFFIX_STRING_SYNC, null);
        if (objM instanceof String) {
            return (String) objM;
        }
        return null;
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public boolean getSendMsgInKeybaord() {
        Object objL = j1.u().d().l(66832, Boolean.FALSE);
        o.e(objL, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objL).booleanValue();
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public Long getSex() {
        return Long.valueOf(x8.j1(j1.u().d().l(12290, null) instanceof Integer ? (Integer) r0 : null, 0));
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public String getSignature() {
        Object objL = j1.u().d().l(12291, null);
        String str = objL instanceof String ? (String) objL : null;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (!(str.length() == 0)) {
            return str;
        }
        Context context = this.f255492d;
        if (context == null) {
            context = a3.f181960a;
            o.f(context, "getContext(...)");
        }
        return context.getString(R.string.iy8);
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public String getUsername() {
        return w1.s();
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public boolean getVoicePlayMode() {
        Object objL = j1.u().d().l(26, Boolean.FALSE);
        o.e(objL, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objL).booleanValue();
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public String getVoipRingtone() {
        String str;
        ((q0) ((w0) n0.c(w0.class))).getClass();
        i iVarI = i0.i("");
        return (iVarI == null || (str = iVarI.f25284i) == null) ? "" : str;
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public String getWeCoin() {
        d0 d0Var = (d0) n0.c(d0.class);
        Context context = this.f255492d;
        if (context == null) {
            context = a3.f181960a;
            o.f(context, "getContext(...)");
        }
        ((h90.j1) d0Var).getClass();
        ((y) ((af4.i) j1.s(af4.i.class))).getClass();
        long jLongValue = Long.valueOf(h.i()).longValue();
        m2.j("MicroMsg.SettingsHelperService", "updateWeCoinEntry balance catch: %s", Long.valueOf(jLongValue));
        if (jLongValue <= 0) {
            return "";
        }
        return jLongValue + " " + context.getString(R.string.j1_);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0022  */
    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isInvoiceEnable() {
        /*
            r4 = this;
            com.tencent.mm.sdk.platformtools.i9 r0 = com.tencent.mm.sdk.platformtools.i9.MeAvatarInvoiceTitle
            boolean r0 = r0.h()
            r1 = 1
            if (r0 != 0) goto L22
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            com.tencent.mm.storage.y2 r2 = com.tencent.mm.storage.y2.USERINFO_ABOUT_INVOICE_ENTRANCE_BOOLEAN
            r3 = 0
            boolean r0 = r0.o(r2, r3)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.n1(r0)
            if (r0 != 0) goto L23
        L22:
            r3 = r1
        L23:
            r0 = r3 ^ 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gr2.b.isInvoiceEnable():boolean");
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public boolean isLandscapeMode() {
        return a3.d().getBoolean("settings_landscape_mode", false);
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public boolean isMultipleUser() {
        return Process.myUid() / 100000 != 0;
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public boolean isMyAddressEnable() {
        Context context = this.f255492d;
        if (context == null) {
            context = a3.f181960a;
            o.f(context, "getContext(...)");
        }
        return !(x8.P0(context) || i9.MeAvatarAddress.h());
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public boolean isPatEnable() {
        ((h90.j1) ((d0) n0.c(d0.class))).getClass();
        return ((r) n0.c(r.class)).ga();
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public boolean isWeCoinEnable() {
        return !((a0) n0.c(a0.class)).isTeenMode();
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        x1 x1VarM;
        if (i16 != 2 && i16 != 4) {
            return false;
        }
        d0 d0Var = (d0) n0.c(d0.class);
        Activity activity = this.f255492d;
        ((h90.j1) d0Var).getClass();
        m2.j("MicroMsg.SettingChangeAvatarHelp", "onAcvityResult requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 != -1) {
            if (i16 == 3 || i16 == 2 || i16 == 4) {
                new q3(Looper.getMainLooper()).post(new c());
            }
        } else if (i16 != 2) {
            if (i16 == 3) {
                j70.o oVar = (j70.o) n0.c(j70.o.class);
                Context context = a3.f181960a;
                String strA = py2.a.a();
                ((e) oVar).getClass();
                String strB = g7.b(context, intent, strA);
                if (strB != null) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("CropImageMode", 1);
                    intent2.putExtra("CropImage_OutputPath", strB);
                    intent2.putExtra("CropImage_ImgPath", strB);
                    intent2.putExtra("CropImage_from_scene", 3);
                    ((p7) g.b()).m(activity, intent2, 4);
                }
            } else if (i16 == 4) {
                new q3(Looper.getMainLooper()).post(new d());
                if (intent != null) {
                    String stringExtra = intent.getStringExtra("CropImage_OutputPath");
                    String strS = w1.s();
                    ((w) ((rt.a0) n0.c(rt.a0.class))).getClass();
                    Bitmap bitmapJ = b1.da().j(strS);
                    if (stringExtra == null) {
                        m2.e("MicroMsg.SettingChangeAvatarHelp", "crop picture failed", null);
                    } else {
                        z7 z7VarA = z7.a(stringExtra);
                        String str = z7VarA.f199965f;
                        if (str != null) {
                            String strK = e8.k(str, false, false);
                            if (!str.equals(strK)) {
                                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                            }
                        }
                        z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                        m2.j("MicroMsg.SettingChangeAvatarHelp", "onActivityResult(CONTEXT_MENU_CROP_PICTURE)  file:%s, size:%d", stringExtra, Long.valueOf((z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L));
                        ((k0) ((rt.k0) n0.c(rt.k0.class))).getClass();
                        new com.tencent.mm.modelavatar.w0(activity, stringExtra, false).b(1, new np3.e(bitmapJ), true);
                    }
                }
            }
        } else if (intent != null) {
            Intent intent3 = new Intent();
            intent3.putExtra("CropImageMode", 1);
            intent3.putExtra("CropImage_Filter", true);
            ((w) ((rt.a0) n0.c(rt.a0.class))).getClass();
            intent3.putExtra("CropImage_OutputPath", b1.da().f(w1.s() + ".crop", true, false));
            intent3.putExtra("CropImage_ImgPath", (String) null);
            intent3.putExtra("CropImage_from_scene", 3);
            ((p7) g.b()).n(activity, intent, intent3, py2.a.a(), 4, null);
        }
        return true;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        this.f255492d = binding.getActivity();
        binding.addActivityResultListener(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        FlutterSettingApi.Companion companion = FlutterSettingApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterSettingApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f255493e = new FlutterSettingCallback(binaryMessenger2, null, 2, null);
        fr2.e eVar = (fr2.e) ((c0) n0.c(c0.class));
        eVar.getClass();
        eVar.f232957d.add(this);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f255492d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f255492d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        FlutterSettingApi.Companion companion = FlutterSettingApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterSettingApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f255493e = new FlutterSettingCallback(binaryMessenger2, null, 2, null);
        fr2.e eVar = (fr2.e) ((c0) n0.c(c0.class));
        eVar.getClass();
        eVar.f232957d.remove(this);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        o.g(binding, "binding");
        this.f255492d = binding.getActivity();
        binding.removeActivityResultListener(this);
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public void resetChatRecord() {
        d0 d0Var = (d0) n0.c(d0.class);
        Activity activity = this.f255492d;
        ((h90.j1) d0Var).getClass();
        m mVar = new m(activity);
        Context context = mVar.f313294a;
        e1.A(context, context.getResources().getString(R.string.ixr), "", context.getString(R.string.sl), context.getString(R.string.sg), new np3.i(mVar), null, R.color.ch);
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public void saveUserInfo() {
        m2.j("MicroMsg.FlutterSettingsPlugin", "saveUserInfo: ", null);
        na naVarA = na.a();
        long jLongValue = getSex().longValue();
        if (jLongValue != -1) {
            naVarA.f314349b = (int) jLongValue;
        }
        ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(1, na.e(naVarA)));
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public void sendMsgInKeyboard(boolean z16) {
        m2.j("MicroMsg.FlutterSettingsPlugin", "sendMsgInKeyboard: " + z16, null);
        j1.u().d().w(66832, Boolean.valueOf(z16));
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public void setSex(long j16) {
        na naVarA = na.a();
        if (j16 != -1) {
            naVarA.f314349b = (int) j16;
        }
        ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(1, na.e(naVarA)));
        c1.e(4, 4);
    }

    @Override // com.tencent.pigeon.settings.FlutterSettingApi
    public void voicePlayMode(boolean z16) {
        Object objL = j1.u().d().l(26, Boolean.FALSE);
        o.e(objL, "null cannot be cast to non-null type kotlin.Boolean");
        m2.j("MicroMsg.FlutterSettingsPlugin", "set voice mode from %B to %B", Boolean.valueOf(((Boolean) objL).booleanValue()), Boolean.valueOf(z16));
        j1.u().d().w(26, Boolean.valueOf(z16));
    }
}

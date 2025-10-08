package com.tencent.mm.plugin.webview.stub;

import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.autogen.events.GetAppSettingEvent;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import com.tencent.mm.plugin.webview.model.x5;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import nt0.b2;
import nt0.w1;
import org.json.JSONException;
import rg0.j1;

/* loaded from: classes9.dex */
public abstract class t0 extends Binder implements v0 {
    public t0() {
        attachInterface(this, "com.tencent.mm.plugin.webview.stub.WebViewStub_AIDL");
    }

    public static v0 c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.plugin.webview.stub.WebViewStub_AIDL");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof v0)) ? new s0(iBinder) : (v0) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) throws JSONException, IOException {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.webview.stub.WebViewStub_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.webview.stub.WebViewStub_AIDL");
            return true;
        }
        z0 w0Var = null;
        switch (i16) {
            case 1:
                oq4.l.g(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 2:
                String displayName = ((s) this).getDisplayName(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(displayName);
                return true;
            case 3:
                boolean zH = b2.H(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zH ? 1 : 0);
                return true;
            case 4:
                boolean zB = b2.B(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zB ? 1 : 0);
                return true;
            case 5:
                boolean zW7 = ((s) this).w7(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zW7 ? 1 : 0);
                return true;
            case 6:
                String strP8 = ((s) this).P8(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strP8);
                return true;
            case 7:
                boolean zB2 = eo.i.b();
                parcel2.writeNoException();
                parcel2.writeInt(zB2 ? 1 : 0);
                return true;
            case 8:
                boolean zIsSDCardAvailable = ((s) this).isSDCardAvailable();
                parcel2.writeNoException();
                parcel2.writeInt(zIsSDCardAvailable ? 1 : 0);
                return true;
            case 9:
                boolean zA = j1.a();
                parcel2.writeNoException();
                parcel2.writeInt(zA ? 1 : 0);
                return true;
            case 10:
                boolean zT = w1.t();
                parcel2.writeNoException();
                parcel2.writeInt(zT ? 1 : 0);
                return true;
            case 11:
                int iHe = ((s) this).He(parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(iHe);
                return true;
            case 12:
                ((s) this).jh(parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 13:
                int i18 = parcel.readInt();
                String string = parcel.readString();
                String str = (String) j1.u().d().l(i18, null);
                boolean z16 = x8.f182599a;
                if (str != null) {
                    string = str;
                }
                parcel2.writeNoException();
                parcel2.writeString(string);
                return true;
            case 14:
                ((s) this).Qe(parcel.readInt(), (Bundle) u0.a(parcel, Bundle.CREATOR), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 15:
                e eVarMe = ((s) this).Me((Bundle) u0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeStrongInterface(eVarMe);
                return true;
            case 16:
                boolean zQd = ((s) this).Qd((Bundle) u0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zQd ? 1 : 0);
                return true;
            case 17:
                int iRf = ((s) this).rf(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iRf);
                return true;
            case 18:
                ((s) this).favEditTag();
                parcel2.writeNoException();
                return true;
            case 19:
                boolean zV3 = ((s) this).V3(parcel.readInt(), (Bundle) u0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zV3 ? 1 : 0);
                return true;
            case 20:
                boolean zH1 = ((s) this).H1(parcel.readLong(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zH1 ? 1 : 0);
                return true;
            case 21:
                ((s) this).V8(parcel.readString(), parcel.readInt(), (Bundle) u0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 22:
                boolean zD = bu0.z.d();
                parcel2.writeNoException();
                parcel2.writeInt(zD ? 1 : 0);
                return true;
            case 23:
                List listP3 = ((s) this).p3();
                parcel2.writeNoException();
                parcel2.writeStringList(listP3);
                return true;
            case 24:
                ((s) this).zh(parcel.readInt(), parcel.createStringArrayList());
                parcel2.writeNoException();
                return true;
            case 25:
                boolean zN9 = ((s) this).N9(parcel.readString(), parcel.readInt() != 0, (Bundle) u0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zN9 ? 1 : 0);
                return true;
            case 26:
                String strG1 = ((s) this).G1(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strG1);
                return true;
            case 27:
                ((s) this).ic(parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 28:
                ((s) this).l1(parcel.readString(), parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 29:
                boolean zM5 = ((s) this).M5(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zM5 ? 1 : 0);
                return true;
            case 30:
                Bundle bundleQ6 = ((s) this).q6(parcel.readInt(), (Bundle) u0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                u0.b(parcel2, bundleQ6, 1);
                return true;
            case 31:
                Bundle bundleMa = ((s) this).ma(parcel.readInt(), (Bundle) u0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                u0.b(parcel2, bundleMa, 1);
                return true;
            case 32:
                ((s) this).k8(parcel.readString(), parcel.readInt() != 0, parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 33:
                Bundle bundleS6 = h8.a(parcel.readInt()).s6();
                parcel2.writeNoException();
                u0.b(parcel2, bundleS6, 1);
                return true;
            case 34:
                boolean zJ9 = ((s) this).j9(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(zJ9 ? 1 : 0);
                return true;
            case 35:
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Parcelable.Creator creator = Bundle.CREATOR;
                boolean zI7 = ((s) this).I7(string2, string3, string4, (Bundle) u0.a(parcel, creator), (Bundle) u0.a(parcel, creator), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(zI7 ? 1 : 0);
                return true;
            case 36:
                ((s) this).G6(parcel.readString(), parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 37:
                String string5 = parcel.readString();
                Bundle bundle = (Bundle) u0.a(parcel, Bundle.CREATOR);
                int i19 = parcel.readInt();
                Bundle bundle2 = new Bundle();
                JsapiPermissionWrapper jsapiPermissionWrapper = new JsapiPermissionWrapper();
                jsapiPermissionWrapper.b(bundle);
                bundle2.putParcelable("proxyui_perm_key", jsapiPermissionWrapper);
                bundle2.putString("proxyui_username_key", string5);
                bundle2.putInt("webview_binder_id", i19);
                WebViewStubService.a(((s) this).f173512d, 4, bundle2, i19);
                parcel2.writeNoException();
                return true;
            case 38:
                String string6 = parcel.readString();
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(string6, false, false);
                if (mVarI != null && x8.K0(mVarI.field_openId)) {
                    m2.j("MicroMsg.WebViewStubService", "initView trigger getappsetting, appId = " + string6, null);
                    GetAppSettingEvent getAppSettingEvent = new GetAppSettingEvent();
                    getAppSettingEvent.f51726g.f213031a = string6;
                    getAppSettingEvent.e();
                }
                parcel2.writeNoException();
                return true;
            case 39:
                String strJ2 = ((s) this).J2(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strJ2);
                return true;
            case 40:
                int i26 = parcel.readInt();
                int i27 = parcel.readInt();
                int i28 = parcel.readInt();
                Bundle bundle3 = new Bundle();
                bundle3.putInt("proxyui_expired_errtype", i26);
                bundle3.putInt("proxyui_expired_errcode", i27);
                WebViewStubService.a(((s) this).f173512d, 6, bundle3, i28);
                parcel2.writeNoException();
                return true;
            case 41:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.plugin.webview.stub.WebViewStub_Callback_AIDL");
                    w0Var = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof z0)) ? new w0(strongBinder) : (z0) iInterfaceQueryLocalInterface;
                }
                ((s) this).Re(w0Var, parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 42:
                ((s) this).Q4(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                String strB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).a().b(1, "WebViewConfig", "removeJavascriptInterface");
                String[] strArrSplit = x8.K0(strB) ? null : strB.split(";");
                parcel2.writeNoException();
                parcel2.writeStringArray(strArrSplit);
                return true;
            case 44:
                String strR9 = ((s) this).r9();
                parcel2.writeNoException();
                parcel2.writeString(strR9);
                return true;
            case 45:
                String strB2 = x5.b(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strB2);
                return true;
            case 46:
                String strE = a3.e();
                WebViewStubService webViewStubService = ((s) this).f173512d;
                String strN = k2.n(webViewStubService.getSharedPreferences(strE, 0), webViewStubService);
                parcel2.writeNoException();
                parcel2.writeString(strN);
                return true;
            case 47:
                String strMa = ((s) this).Ma(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strMa);
                return true;
            case 48:
                ho.h hVarD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).a().d(1);
                Map map = hVarD != null ? hVarD.f263482d : null;
                parcel2.writeNoException();
                parcel2.writeMap(map);
                return true;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                parcel.readString();
                parcel.readString();
                parcel2.writeNoException();
                parcel2.writeString("");
                return true;
            case 50:
                ((s) this).gc(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 51:
                String strE2 = ((s) this).e2(parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeString(strE2);
                return true;
            case 52:
                String language = ((s) this).getLanguage();
                parcel2.writeNoException();
                parcel2.writeString(language);
                return true;
            case 53:
                String strN2 = ((s) this).N2();
                parcel2.writeNoException();
                parcel2.writeString(strN2);
                return true;
            case 54:
                int iF3 = ((s) this).f3();
                parcel2.writeNoException();
                parcel2.writeInt(iF3);
                return true;
            case 55:
                int iMb = ((s) this).Mb();
                parcel2.writeNoException();
                parcel2.writeInt(iMb);
                return true;
            case 56:
                ((s) this).hh();
                parcel2.writeNoException();
                return true;
            case s1.CTRL_INDEX /* 57 */:
                ((s) this).F2();
                parcel2.writeNoException();
                return true;
            case 58:
                ((s) this).cb(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case a9.CTRL_INDEX /* 59 */:
                ((s) this).c7(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 60:
                ((s) this).lc(parcel.readInt(), parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                ((s) this).Ra(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 62:
                ((s) this).m1(parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 63:
                boolean zJ = w1.J();
                parcel2.writeNoException();
                parcel2.writeInt(zJ ? 1 : 0);
                return true;
            case 64:
                ((s) this).jd(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString("");
                return true;
            case 65:
                boolean zJ7 = ((s) this).j7();
                parcel2.writeNoException();
                parcel2.writeInt(zJ7 ? 1 : 0);
                return true;
            case 66:
                boolean zTg = ((s) this).tg();
                parcel2.writeNoException();
                parcel2.writeInt(zTg ? 1 : 0);
                return true;
            case 67:
                ((s) this).T7(parcel.readString(), parcel.createIntArray(), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 68:
                ((s) this).z5(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 69:
                ((s) this).Wd(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), (Bundle) u0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 70:
                Bundle bundleF1 = ((s) this).f1(parcel.readInt(), (Bundle) u0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                u0.b(parcel2, bundleF1, 1);
                return true;
            case 71:
                ((s) this).Ed((Intent) u0.a(parcel, Intent.CREATOR));
                parcel2.writeNoException();
                return true;
            case 72:
                ((s) this).O6(parcel.readInt(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                List listPa = ((s) this).Pa();
                parcel2.writeNoException();
                parcel2.writeStringList(listPa);
                return true;
            case 74:
                ((s) this).ga((Bundle) u0.a(parcel, Bundle.CREATOR), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 75:
                int i29 = mq4.f0.f306261a;
                parcel2.writeNoException();
                parcel2.writeInt(i29);
                return true;
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                String strB3 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).a().b(1, "AsyncCheckUrl", "UrlHost");
                String[] strArrSplit2 = x8.K0(strB3) ? null : strB3.split(";");
                parcel2.writeNoException();
                parcel2.writeStringArray(strArrSplit2);
                return true;
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                ((s) this).A6(parcel.readInt(), (Bundle) u0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i16, parcel, parcel2, i17);
        }
    }
}

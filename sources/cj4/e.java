package cj4;

import android.os.Bundle;
import android.os.RemoteException;
import bv4.w;
import com.tencent.mm.plugin.webview.stub.z0;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.y0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.TPOptionalID;
import yb0.g3;

@cv4.b
/* loaded from: classes9.dex */
public class e extends w implements g3 {
    public void Ba(int i16, int i17, String str) {
        y0 y0VarA = h8.a(i16);
        y0VarA.getClass();
        m2.j("MicroMsg.MsgHandler", "onSearchImageListReady ret %d data %s", Integer.valueOf(i17), str);
        Bundle bundle = new Bundle();
        bundle.putInt("fts_key_ret", i17);
        bundle.putString("fts_key_data", str);
        try {
            z0 z0Var = y0VarA.f175455x;
            if (z0Var != null) {
                z0Var.callback(120, bundle);
            }
        } catch (RemoteException e16) {
            m2.s("MicroMsg.MsgHandler", "onSearchImageListReady exception" + e16.getMessage(), null);
        }
    }

    public void Ca(int i16, String str) {
        y0 y0VarA = h8.a(i16);
        y0VarA.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("fts_key_json_data", str);
        try {
            z0 z0Var = y0VarA.f175455x;
            if (z0Var != null) {
                z0Var.callback(124, bundle);
            }
        } catch (RemoteException e16) {
            m2.s("MicroMsg.MsgHandler", "onSearchSuggestionDataReady exception" + e16.getMessage(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Fa(int r20, int r21, java.lang.String r22, int r23, java.lang.String r24) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 779
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cj4.e.Fa(int, int, java.lang.String, int, java.lang.String):void");
    }

    public void Ia(int i16, int i17, int i18) {
        y0 y0VarA = h8.a(i16);
        y0VarA.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("fts_key_data", i17);
        bundle.putInt("fts_key_cache", i18);
        try {
            z0 z0Var = y0VarA.f175455x;
            if (z0Var != null) {
                z0Var.callback(155, bundle);
            }
        } catch (RemoteException e16) {
            m2.s("MicroMsg.MsgHandler", "showNavBarShadow exception" + e16.getMessage(), null);
        }
    }

    public Bundle aa(int i16) {
        y0 y0VarA = h8.a(i16);
        y0VarA.getClass();
        Bundle bundleF1 = null;
        try {
            bundleF1 = y0VarA.f175455x.f1(33, null);
        } catch (RemoteException e16) {
            m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
        }
        m2.j("MicroMsg.MsgHandler", "getWebViewIntentExtras(%s)", bundleF1);
        return bundleF1;
    }

    public void da(int i16) {
        y0 y0VarA = h8.a(i16);
        y0VarA.getClass();
        try {
            z0 z0Var = y0VarA.f175455x;
            if (z0Var != null) {
                z0Var.callback(156, new Bundle());
            }
        } catch (RemoteException e16) {
            m2.s("MicroMsg.MsgHandler", "hideNavBarShadow exception" + e16.getMessage(), null);
        }
    }

    public void fa(int i16, String str) {
        y0 y0VarA = h8.a(i16);
        y0VarA.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("fts_key_json_data", str);
        try {
            z0 z0Var = y0VarA.f175455x;
            if (z0Var != null) {
                z0Var.callback(128, bundle);
            }
        } catch (RemoteException e16) {
            m2.s("MicroMsg.MsgHandler", "onSearchSuggestionDataReady exception" + e16.getMessage(), null);
        }
    }

    public void ga(int i16, boolean z16) {
        y0 y0VarA = h8.a(i16);
        y0VarA.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("fts_key_interactivepopgesture_enabled", z16);
        try {
            z0 z0Var = y0VarA.f175455x;
            if (z0Var != null) {
                z0Var.callback(161, bundle);
            }
        } catch (RemoteException e16) {
            m2.s("MicroMsg.MsgHandler", "onGestrueOnPressBackControl exception" + e16.getMessage(), null);
        }
    }

    public void ma(int i16, String str, int i17) {
        y0 y0VarA = h8.a(i16);
        y0VarA.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("fts_key_sns_id", str);
        bundle.putInt("fts_key_status", i17);
        try {
            z0 z0Var = y0VarA.f175455x;
            if (z0Var != null) {
                z0Var.callback(125, bundle);
            }
        } catch (RemoteException e16) {
            m2.s("MicroMsg.MsgHandler", "onMusicStatusChanged exception" + e16.getMessage(), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0163 A[Catch: RemoteException -> 0x0169, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x0169, blocks: (B:173:0x015f, B:175:0x0163), top: B:180:0x015f }] */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void sa(int r14, java.util.Map r15) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cj4.e.sa(int, java.util.Map):void");
    }

    public void ya(int i16, String str, int i17, int i18, int i19) {
        y0 y0VarA = h8.a(i16);
        y0VarA.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("fts_key_json_data", str);
        bundle.putInt("fts_key_is_cache_data", i17);
        bundle.putInt("fts_key_is_expired", i18);
        bundle.putInt("fts_key_is_preload", i19);
        try {
            z0 z0Var = y0VarA.f175455x;
            if (z0Var != null) {
                z0Var.callback(TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS, bundle);
            }
        } catch (Exception unused) {
        }
    }
}

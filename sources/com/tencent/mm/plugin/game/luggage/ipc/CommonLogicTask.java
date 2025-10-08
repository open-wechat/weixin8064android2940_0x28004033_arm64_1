package com.tencent.mm.plugin.game.luggage.ipc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.app.plugin.j;
import com.tencent.mm.autogen.events.GameCommOperationEvent;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.game.commlib.i;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.j5;
import com.tencent.mm.plugin.webview.modeltools.z;
import com.tencent.mm.plugin.webview.ui.tools.game.GameSettingParams;
import com.tencent.mm.plugin.zero.a;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ke;
import fv2.c;
import gl.d4;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import kk4.v;
import org.json.JSONException;
import oy1.e;
import qo4.x1;
import rg0.j1;
import vv2.i5;

/* loaded from: classes6.dex */
public class CommonLogicTask extends MainProcessTask {
    public static final Parcelable.Creator<CommonLogicTask> CREATOR = new c();

    /* renamed from: f */
    public Bundle f131160f = new Bundle();

    /* renamed from: g */
    public int f131161g;

    public CommonLogicTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f131161g = parcel.readInt();
        this.f131160f = parcel.readBundle(getClass().getClassLoader());
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() throws JSONException {
        int iO;
        switch (this.f131161g) {
            case 1:
                Bundle bundle = this.f131160f;
                if (bundle != null) {
                    boolean z16 = bundle.getBoolean("permission_allow", false);
                    String string = this.f131160f.getString("url");
                    if (x8.K0(string)) {
                        m2.e("MicroMsg.ComonLogicTask", "ACTIVITY_JUMP_HANDLER, url is null", null);
                        return;
                    } else {
                        ((j) x1.a()).c(a3.f181960a, string, z16, null);
                        break;
                    }
                }
                break;
            case 2:
                Bundle bundle2 = this.f131160f;
                if (bundle2 != null) {
                    int[] intArray = bundle2.getIntArray("getConfigStgKey");
                    if (intArray != null && intArray.length != 0) {
                        ArrayList<String> arrayList = new ArrayList<>();
                        for (int i16 : intArray) {
                            j1.i();
                            String str = (String) j1.u().d().l(i16, null);
                            boolean z17 = x8.f182599a;
                            if (str == null) {
                                str = "";
                            }
                            arrayList.add(str);
                        }
                        this.f131160f.putStringArrayList("getConfigStgValue", arrayList);
                        break;
                    } else {
                        return;
                    }
                }
                break;
            case 3:
                Bundle bundle3 = this.f131160f;
                if (bundle3 != null) {
                    WebViewJSSDKFileItem webViewJSSDKFileItemB = z.Ca().b(bundle3.getString(d4.COL_LOCALID));
                    if (webViewJSSDKFileItemB != null) {
                        this.f131160f.putParcelable("item", webViewJSSDKFileItemB);
                        break;
                    }
                }
                break;
            case 4:
                boolean z18 = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_open_webview_allow_download_file, 1) == 1;
                if (this.f131160f == null) {
                    this.f131160f = new Bundle();
                }
                this.f131160f.putBoolean("allowDownloadFile", z18);
                break;
            case 5:
                try {
                    iO = x8.O(((a) ((eo4.e) j1.s(eo4.e.class))).b().d("EnableWebviewScanQRCode"), 1);
                } catch (Exception unused) {
                    m2.e("MicroMsg.ComonLogicTask", "getIntValFromDynamicConfig parseInt failed, val: EnableWebviewScanQRCode", null);
                    iO = 1;
                }
                this.f131160f.putBoolean("allow_webview_scan", iO == 1);
                break;
            case 6:
                this.f131160f.putBoolean("has_set_uin", j1.a());
                break;
            case 8:
                this.f131160f.putString("file_path", j5.e(this.f131160f.getString(d4.COL_LOCALID)));
                break;
            case 9:
                String string2 = this.f131160f.getString("game_hv_menu_appid");
                GameCommOperationEvent gameCommOperationEvent = new GameCommOperationEvent();
                ke keVar = gameCommOperationEvent.f51703g;
                keVar.f213413a = 3;
                keVar.f213414b = string2;
                gameCommOperationEvent.e();
                this.f131160f.putString("game_hv_menu_pbcache", gameCommOperationEvent.f51704h.f213503a);
                break;
            case 10:
                i5 i5VarP = i.p();
                if (i5VarP != null) {
                    GameSettingParams gameSettingParams = new GameSettingParams();
                    gameSettingParams.f174721d = i5VarP.f386508d;
                    gameSettingParams.f174722e = i5VarP.f386509e;
                    gameSettingParams.f174723f = i5VarP.f386510f;
                    this.f131160f.putParcelable("game_setting_params", gameSettingParams);
                    break;
                }
                break;
            case 11:
                v.a(this.f131160f);
                break;
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f131161g);
        parcel.writeBundle(this.f131160f);
    }

    public CommonLogicTask(Parcel parcel) {
        q(parcel);
    }
}

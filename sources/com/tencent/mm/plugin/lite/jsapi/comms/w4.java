package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class w4 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f135195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z4 f135196e;

    public w4(z4 z4Var, Activity activity) {
        this.f135196e = z4Var;
        this.f135195d = activity;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        y5 y5Var = (y5) obj;
        if (y5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("LiteAppJsApiSendFileMessage", "invoke, shareResult is null", null);
            y5Var = y5.f135220f;
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiSendFileMessage", "invoke, shareResult: " + y5Var, null);
        int iOrdinal = y5Var.ordinal();
        z4 z4Var = this.f135196e;
        if (iOrdinal == 0) {
            Activity activity = this.f135195d;
            com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.fw6), null, activity, null, null);
            HashMap map = new HashMap();
            map.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, z4Var.f135225g);
            map.put(gl.d4.COL_LOCALID, z4Var.f135226h);
            map.put("err_msg", "sendFileMessage:ok");
            z4Var.f134947f.c(map);
        } else if (iOrdinal == 1) {
            z4Var.f134947f.a("sendFileMessage fail, cancel");
        } else if (iOrdinal == 2) {
            z4Var.f134947f.a("sendFileMessage fail");
        }
        return oh5.f0.f319900a;
    }
}

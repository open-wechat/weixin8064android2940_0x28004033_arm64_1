package com.tencent.mars.mm;

import android.content.Context;
import com.tencent.mars.app.AppLogic;
import com.tencent.mars.app.AppManager;
import com.tencent.mm.network.u2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.io.PrintWriter;
import java.io.StringWriter;
import qy1.d;
import tq4.lf;
import vn.q;

/* loaded from: classes11.dex */
public class AppManagerCallback implements AppManager.CallBack {
    private static final String TAG = "AppCallBack";
    private Context context;
    AppLogic.DeviceInfo info = new AppLogic.DeviceInfo(lf.f366623d, q.f384892a);

    public AppManagerCallback(Context context) {
        this.context = null;
        this.context = context;
    }

    private static String exception2String(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    @Override // com.tencent.mars.app.AppManager.CallBack
    public AppLogic.AccountInfo getAccountInfo() {
        AppLogic.AccountInfo accountInfo = new AppLogic.AccountInfo();
        if (u2.c() != null && u2.c().f67861n != null) {
            try {
                accountInfo.uin = u2.c().f67861n.f67779n;
                String str = u2.c().f67861n.f67783r;
                accountInfo.userName = str;
                if (x8.K0(str)) {
                    accountInfo.userName = u2.c().f67861n.f67773e;
                }
            } catch (Exception unused) {
            }
        }
        return accountInfo;
    }

    @Override // com.tencent.mars.app.AppManager.CallBack
    public String getAppFilePath() {
        Context context = this.context;
        if (context == null) {
            Assert.assertTrue(false);
            return null;
        }
        try {
            r6 r6VarJ = r6.j(context.getFilesDir());
            if (!r6VarJ.m()) {
                r6VarJ.k();
            }
            return r6VarJ.toString();
        } catch (Exception e16) {
            m2.e(TAG, exception2String(e16), null);
            Assert.assertTrue(e16.getClass().getSimpleName() + ":" + e16.getStackTrace()[0] + ", " + e16.getStackTrace()[1], false);
            return "";
        }
    }

    @Override // com.tencent.mars.app.AppManager.CallBack
    public String getClientConfig(String str, String str2) {
        return d.g().j(str, str2, true, true);
    }

    @Override // com.tencent.mars.app.AppManager.CallBack
    public int getClientVersion() {
        return lf.f366626g;
    }

    @Override // com.tencent.mars.app.AppManager.CallBack
    public AppLogic.DeviceInfo getDeviceType() {
        return this.info;
    }
}

package er4;

import android.content.Context;
import com.tencent.mars.app.AppLogic;
import com.tencent.mars.app.AppManager;
import tq4.lf;
import vn.q;

/* loaded from: classes11.dex */
public class a implements AppManager.CallBack {

    /* renamed from: a, reason: collision with root package name */
    public final Context f223289a;

    /* renamed from: b, reason: collision with root package name */
    public final AppLogic.DeviceInfo f223290b = new AppLogic.DeviceInfo(lf.f366623d, q.f384892a);

    public a(Context context) {
        this.f223289a = null;
        this.f223289a = context;
    }

    @Override // com.tencent.mars.app.AppManager.CallBack
    public AppLogic.AccountInfo getAccountInfo() {
        return new AppLogic.AccountInfo();
    }

    @Override // com.tencent.mars.app.AppManager.CallBack
    public String getAppFilePath() {
        return this.f223289a.getFilesDir().toString();
    }

    @Override // com.tencent.mars.app.AppManager.CallBack
    public String getClientConfig(String str, String str2) {
        return qy1.d.g().j(str, str2, true, true);
    }

    @Override // com.tencent.mars.app.AppManager.CallBack
    public int getClientVersion() {
        return lf.f366626g;
    }

    @Override // com.tencent.mars.app.AppManager.CallBack
    public AppLogic.DeviceInfo getDeviceType() {
        return this.f223290b;
    }
}

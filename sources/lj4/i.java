package lj4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.webview.luggage.ipc.IpcProxyUI;

/* loaded from: classes6.dex */
public class i implements e {

    /* renamed from: a */
    public final /* synthetic */ IpcProxyUI f298404a;

    public i(IpcProxyUI ipcProxyUI) {
        this.f298404a = ipcProxyUI;
    }

    @Override // lj4.e
    public void f(Bundle bundle) {
        Intent intent = new Intent();
        intent.putExtra("input_data", bundle);
        IpcProxyUI ipcProxyUI = this.f298404a;
        ipcProxyUI.setResult(-1, intent);
        ipcProxyUI.finish();
    }

    @Override // lj4.e
    public void g(Bundle bundle) {
        Intent intent = new Intent();
        intent.putExtra("input_data", bundle);
        intent.putExtra("event_type", true);
        IpcProxyUI ipcProxyUI = this.f298404a;
        ipcProxyUI.setResult(-1, intent);
        ipcProxyUI.finish();
    }
}

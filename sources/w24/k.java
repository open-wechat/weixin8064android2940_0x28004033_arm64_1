package w24;

import android.os.Message;
import com.tencent.mm.plugin.subapp.ui.openapi.AppProfileUI;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public class k extends q3 {

    /* renamed from: a */
    public final /* synthetic */ AppProfileUI f388653a;

    public k(AppProfileUI appProfileUI) {
        this.f388653a = appProfileUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        this.f388653a.finish();
    }
}

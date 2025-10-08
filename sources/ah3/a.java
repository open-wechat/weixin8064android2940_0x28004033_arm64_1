package ah3;

import com.tencent.mm.plugin.qqmail.stub.ReadMailProxy;
import com.tencent.mm.pluginsdk.ui.tools.o6;

/* loaded from: classes6.dex */
public class a implements o6 {

    /* renamed from: a */
    public final /* synthetic */ ReadMailProxy f3549a;

    public a(ReadMailProxy readMailProxy) {
        this.f3549a = readMailProxy;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.o6
    public void a() {
        this.f3549a.CLIENT_CALL("onGetQQMailUnreadFailed", new Object[0]);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.o6
    public void onSuccess(int i16) {
        this.f3549a.CLIENT_CALL("onGetQQMailUnreadSuccess", Integer.valueOf(i16));
    }
}

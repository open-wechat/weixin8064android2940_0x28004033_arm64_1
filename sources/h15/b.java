package h15;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public class b extends q3 {

    /* renamed from: a */
    public final /* synthetic */ c f258077a;

    public b(c cVar) {
        this.f258077a = cVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what != 256) {
            return;
        }
        this.f258077a.dismiss();
    }
}

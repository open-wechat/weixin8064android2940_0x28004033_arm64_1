package w34;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public class a extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f388813a;

    public a(b bVar) {
        this.f388813a = bVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        this.f388813a.f388815a.dismiss();
    }
}

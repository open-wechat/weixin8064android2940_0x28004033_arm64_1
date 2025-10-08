package pu0;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes4.dex */
public class a extends q3 {

    /* renamed from: a */
    public final /* synthetic */ b f330721a;

    public a(b bVar) {
        this.f330721a = bVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        this.f330721a.onGYNetEnd(999, 0, 0, "", null, null);
    }
}

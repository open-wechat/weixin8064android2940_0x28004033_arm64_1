package k24;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f285847a;

    public a(b bVar) {
        this.f285847a = bVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        o.g(msg, "msg");
        b bVar = this.f285847a;
        if (bVar.f285849l) {
            return;
        }
        bVar.n(200);
        bVar.p("record");
    }
}

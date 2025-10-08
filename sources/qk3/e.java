package qk3;

import android.content.Intent;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.am;

/* loaded from: classes6.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f337767d;

    public e(h hVar) {
        this.f337767d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f337767d;
        am amVar = hVar.f337770f;
        if (amVar == null) {
            o.o("mHomeContext");
            throw null;
        }
        m2.j("MicroMsg.SelectTextDialog", "startLoadUrl %s", amVar.f394892f);
        yb0.m2 m2Var = hVar.f337772h;
        if (m2Var != null) {
            Intent intent = new Intent();
            am amVar2 = hVar.f337770f;
            if (amVar2 == null) {
                o.o("mHomeContext");
                throw null;
            }
            intent.putExtra("rawUrl", amVar2.f394892f);
            intent.putExtra("useJs", true);
            ((c3) m2Var).j(intent);
        }
    }
}

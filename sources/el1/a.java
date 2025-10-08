package el1;

import android.app.Dialog;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a extends o9.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f221966a;

    public a(d dVar) {
        this.f221966a = dVar;
    }

    @Override // o9.c
    public void a(View view, float f16) {
        o.g(view, "view");
    }

    @Override // o9.c
    public void b(View view, int i16) {
        o.g(view, "view");
        StringBuilder sb6 = new StringBuilder("onStateChanged ");
        sb6.append(i16);
        sb6.append(", isShowing:");
        d dVar = this.f221966a;
        Dialog dialog = dVar.f221970e;
        sb6.append(dialog != null ? Boolean.valueOf(dialog.isShowing()) : null);
        m2.j("MicroMsg.BizBottomSheet", sb6.toString(), null);
        if (i16 == 5 || i16 == 4) {
            Dialog dialog2 = dVar.f221970e;
            o.d(dialog2);
            if (dialog2.isShowing()) {
                dVar.f();
            }
        }
    }
}

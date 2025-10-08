package cj2;

import android.content.ClipboardManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes.dex */
public final class f1 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f24078a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r1 f24079b;

    public f1(String str, r1 r1Var) {
        this.f24078a = str;
        this.f24079b = r1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        Object systemService = a3.f181960a.getSystemService("clipboard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setText(this.f24078a);
        this.f24079b.e(e1.f24068d);
    }
}

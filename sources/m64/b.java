package m64;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity;
import com.tencent.mm.ui.widget.dialog.t1;
import d05.z;
import f64.j;
import f64.k;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f302890a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f302891b;

    public b(d dVar, TextStatusEditActivity textStatusEditActivity) {
        this.f302890a = dVar;
        this.f302891b = textStatusEditActivity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        AppCompatActivity activity = this.f302890a.getActivity();
        o.g(activity, "activity");
        f fVar = (f) z.f207384a.a(activity).a(f.class);
        fVar.getClass();
        fVar.f302899d = k.f226120f;
        fVar.B3(j.f226116g);
        this.f302891b.finish();
    }
}

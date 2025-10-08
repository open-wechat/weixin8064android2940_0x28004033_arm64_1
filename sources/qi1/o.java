package qi1;

import android.content.Context;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes8.dex */
public class o implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nq3.b f337282a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f337283b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f337284c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f337285d;

    public o(nq3.b bVar, Context context, boolean z16, int i16, String str) {
        this.f337282a = bVar;
        this.f337283b = context;
        this.f337284c = z16;
        this.f337285d = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        this.f337282a.c(this.f337283b);
        if (this.f337284c) {
            g0.INSTANCE.c(15783, 1, 0, this.f337285d);
        }
    }
}

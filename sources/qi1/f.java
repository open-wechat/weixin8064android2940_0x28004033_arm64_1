package qi1;

import android.content.Context;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes8.dex */
public class f implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f337249a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f337250b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m90.e f337251c;

    public f(Context context, int i16, String str, m90.e eVar) {
        this.f337249a = context;
        this.f337250b = str;
        this.f337251c = eVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        d.a(this.f337249a, false, 3, this.f337250b, this.f337251c);
    }
}

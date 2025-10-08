package qi1;

import android.content.Context;

/* loaded from: classes8.dex */
public class g implements com.tencent.mm.ui.widget.snackbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f337252a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f337253b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f337254c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m90.e f337255d;

    public g(Context context, int i16, String str, m90.e eVar) {
        this.f337252a = context;
        this.f337253b = i16;
        this.f337254c = str;
        this.f337255d = eVar;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public void a() {
        d.a(this.f337252a, true, this.f337253b, this.f337254c, this.f337255d);
    }
}

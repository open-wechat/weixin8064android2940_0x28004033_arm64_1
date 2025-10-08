package b12;

import android.content.Context;
import vz1.d2;
import wq4.vl0;

/* loaded from: classes7.dex */
public class m implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f10915a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f10916b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f10917c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d2 f10919e;

    public m(Context context, long j16, String str, int i16, d2 d2Var) {
        this.f10915a = context;
        this.f10916b = j16;
        this.f10917c = str;
        this.f10918d = i16;
        this.f10919e = d2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        y.i(this.f10915a, this.f10916b, this.f10917c, this.f10918d, this.f10919e, false, new vl0());
    }
}

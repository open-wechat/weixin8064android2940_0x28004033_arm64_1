package x02;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.ui.component.UIComponent;
import d05.z;
import wq4.xl0;

/* loaded from: classes13.dex */
public final class s extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public long f419181d;

    /* renamed from: e, reason: collision with root package name */
    public final int f419182e;

    /* renamed from: f, reason: collision with root package name */
    public final z02.a f419183f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f419184g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f419182e = -1;
        this.f419183f = new z02.a();
    }

    public final void B3(int i16, boolean z16) {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(d.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        int iD3 = ((d) c1VarA).D3();
        int i17 = 0;
        int i18 = this.f419182e;
        if (i18 == 1) {
            i17 = 2;
        } else {
            if (i18 == 0) {
                i17 = 1;
            }
        }
        z02.a aVar = this.f419183f;
        String str = aVar.f440937g;
        int i19 = aVar.f440938h;
        if (!z16) {
            i19 = (int) (aVar.f440942l - aVar.f440941k);
        }
        kotlin.jvm.internal.o.d(str);
        aVar.f440931a = i16;
        aVar.f440933c = i17;
        aVar.f440932b = 2;
        aVar.f440936f = 10;
        aVar.f440934d = ((int) (System.currentTimeMillis() - this.f419181d)) / 1000;
        aVar.f440937g = str;
        aVar.f440938h = i19;
        aVar.f440940j = iD3;
        aVar.b();
        this.f419184g = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f419181d = System.currentTimeMillis();
        String strA = z02.a.a();
        z02.a aVar = this.f419183f;
        aVar.f440937g = strA;
        aVar.f440941k = this.f419181d;
        ((y80.e) ((z80.e) n0.c(z80.e.class))).Ca(getContext(), new qo3.e(xl0.class, 17, true));
        aVar.e((xl0) ((y80.e) ((z80.e) n0.c(z80.e.class))).ya(getContext(), 17, xl0.class));
        this.f419184g = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        if (this.f419184g) {
            return;
        }
        B3(1, false);
    }
}

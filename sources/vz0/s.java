package vz0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.o3;
import java.lang.ref.WeakReference;
import xp4.l3;

/* loaded from: classes.dex */
public class s extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ WeakReference f387268e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, int i16, l3 l3Var, WeakReference weakReference) {
        super(i16, l3Var);
        this.f387268e = weakReference;
    }

    @Override // p53.a
    public void a(View view) {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.HandleUnavailableAccountTipClickListener", "onClickDetail", null);
        Context context = (Context) this.f387268e.get();
        if (context != null) {
            o3 o3Var = new o3(context, 2, 0, true);
            o3Var.w(context.getString(R.string.vi));
            o3Var.F = new s$$a(o3Var);
            o3Var.v(1);
            o3Var.j(ad.b(context).inflate(R.layout.dpi, (ViewGroup) null));
            o3Var.A();
        }
    }
}

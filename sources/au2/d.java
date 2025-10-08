package au2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r1;

/* loaded from: classes9.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f9294d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f9295e;

    public d(f fVar, Context context, String str) {
        this.f9294d = context;
        this.f9295e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f9294d;
        r1 r1Var = new r1(context);
        r1Var.g(this.f9295e);
        r1Var.n(context.getString(R.string.l_e));
        r1Var.o();
    }
}

package rs1;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public class e implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f348934d;

    public e(Context context) {
        this.f348934d = context;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        Context context = this.f348934d;
        g4Var.f(1, context.getString(R.string.lp5));
        g4Var.f(2, context.getString(R.string.f48050lp3));
    }
}

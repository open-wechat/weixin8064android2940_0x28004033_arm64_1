package km;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public class f0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f291365d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f291366e;

    public f0(boolean z16, Context context) {
        this.f291365d = z16;
        this.f291366e = context;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        boolean z16 = this.f291365d;
        Context context = this.f291366e;
        if (z16) {
            g4Var.f(0, context.getString(R.string.ayk));
        } else {
            g4Var.d(0, context.getResources().getColor(R.color.f35373ac), context.getString(R.string.ayj));
        }
    }
}

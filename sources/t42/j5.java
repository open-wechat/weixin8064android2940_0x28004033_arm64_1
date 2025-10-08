package t42;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class j5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f361022d;

    public j5(Context context) {
        this.f361022d = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        Context context = this.f361022d;
        g4Var.d(4, context.getResources().getColor(R.color.f35373ac), context.getResources().getString(R.string.f47617e22));
    }
}

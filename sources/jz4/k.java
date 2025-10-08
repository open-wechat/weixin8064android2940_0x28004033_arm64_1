package jz4;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public class k implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f285237d;

    public k(n nVar, Context context) {
        this.f285237d = context;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        Context context = this.f285237d;
        g4Var.d(101, context.getResources().getColor(R.color.f36314a31), context.getString(R.string.ayb));
    }
}

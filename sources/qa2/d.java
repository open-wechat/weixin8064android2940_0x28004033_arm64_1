package qa2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.i1;
import kotlin.jvm.internal.h0;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class d implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f334058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f334059e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f334060f;

    public d(h0 h0Var, int i16, Context context, String str) {
        this.f334058d = h0Var;
        this.f334059e = context;
        this.f334060f = str;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        i1 i1Var = (i1) this.f334058d.f292782d;
        if (i1Var != null) {
            i1Var.o(null);
        }
        g4Var.clear();
        g4Var.d(0, this.f334059e.getResources().getColor(R.color.f36152wd), this.f334060f);
    }
}

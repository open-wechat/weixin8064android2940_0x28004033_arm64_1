package lf2;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class a implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f298039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f298040e;

    public a(int i16, Context context, String str) {
        this.f298039d = context;
        this.f298040e = str;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            g4Var.d(1, this.f298039d.getResources().getColor(R.color.f35373ac), this.f298040e);
        }
    }
}

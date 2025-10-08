package jz4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public class h implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f285222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f285223e;

    public h(j jVar, Context context) {
        this.f285223e = jVar;
        this.f285222d = context;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        Context context = this.f285222d;
        g4Var.f(100, context.getResources().getString(R.string.i4p));
        g4Var.f(101, x8.z1(context.getResources().getString(R.string.ayg), this.f285223e.f285229g));
    }
}

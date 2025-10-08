package x35;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.storage.aa;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f419914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f419915e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f419916f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ aa f419917g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i8 f419918h;

    public b0(f0 f0Var, Context context, int i16, aa aaVar, i8 i8Var) {
        this.f419914d = f0Var;
        this.f419915e = context;
        this.f419916f = i16;
        this.f419917g = aaVar;
        this.f419918h = i8Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f419914d.da(this.f419915e, this.f419916f, this.f419917g, this.f419918h);
    }
}

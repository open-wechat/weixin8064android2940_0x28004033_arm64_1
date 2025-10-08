package rv2;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class h3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f349832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m3 f349833e;

    public h3(m3 m3Var, String str) {
        this.f349833e = m3Var;
        this.f349832d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f349833e.b(this.f349832d);
    }
}

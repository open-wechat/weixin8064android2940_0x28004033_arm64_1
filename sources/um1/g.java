package um1;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f374310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f374311e;

    public g(q qVar, String str) {
        this.f374310d = qVar;
        this.f374311e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f374310d.b(this.f374311e);
    }
}

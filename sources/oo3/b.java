package oo3;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class b implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f321234d;

    public b(c cVar) {
        this.f321234d = cVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f321234d.f321235d.finish();
    }
}

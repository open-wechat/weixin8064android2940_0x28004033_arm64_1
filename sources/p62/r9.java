package p62;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class r9 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb f325106d;

    public r9(gb gbVar) {
        this.f325106d = gbVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f325106d.getActivity().finish();
    }
}

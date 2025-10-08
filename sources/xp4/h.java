package xp4;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f425976d;

    public h(a aVar) {
        this.f425976d = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        a aVar = this.f425976d;
        aVar.f425879x = false;
        aVar.d();
        aVar.e();
    }
}

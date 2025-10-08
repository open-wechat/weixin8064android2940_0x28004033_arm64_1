package y51;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f430015d;

    /* renamed from: e */
    public final /* synthetic */ String f430016e;

    /* renamed from: f */
    public final /* synthetic */ i f430017f;

    public h(i iVar, int i16, String str) {
        this.f430017f = iVar;
        this.f430015d = i16;
        this.f430016e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f430017f.e(this.f430015d, this.f430016e);
    }
}

package pm;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class d implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.roomsdk.model.factory.a f328680d;

    public d(com.tencent.mm.roomsdk.model.factory.a aVar) {
        this.f328680d = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f328680d.a();
    }
}

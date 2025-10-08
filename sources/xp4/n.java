package xp4;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class n implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f426059d;

    public n(o oVar) {
        this.f426059d = oVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddContactDialog", "doAddContact fail, contact not biz", null);
        this.f426059d.b(-1);
    }
}

package x02;

import android.content.DialogInterface;
import com.tencent.mm.plugin.fav.ui.ob;

/* loaded from: classes13.dex */
public final class l implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f419169d;

    public l(r rVar) {
        this.f419169d = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        r rVar = this.f419169d;
        ob.h(rVar.getContext(), 4105, rVar.D3().F3());
    }
}

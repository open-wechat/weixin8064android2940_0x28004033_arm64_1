package gh3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes7.dex */
public class d implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f247148d;

    public d(h hVar) {
        this.f247148d = hVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        g0.INSTANCE.c(15413, 4, "", "");
        h hVar = this.f247148d;
        hVar.d(hVar.f247169e, false, null);
    }
}

package np3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes7.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f313289d;

    public h(i iVar) {
        this.f313289d = iVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        g0.INSTANCE.c(14553, 5, 3, "");
        i iVar = this.f313289d;
        iVar.f313290d.f313295b.show();
        m mVar = iVar.f313290d;
        mVar.f313296c = false;
        mVar.f313297d = new CancellationSignal();
        mVar.getClass();
        ot4.d.b(new l(mVar), "doResetChatHistory");
    }
}

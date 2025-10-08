package np3;

import android.content.Context;
import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes7.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f313290d;

    public i(m mVar) {
        this.f313290d = mVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.SettingChattingResetHelper", "Clean all messages confirmed.", null);
        g0 g0Var = g0.INSTANCE;
        g0Var.c(14553, 5, 2, "");
        g0Var.idkeyStat(324L, 0L, 1L, false);
        m mVar = this.f313290d;
        mVar.f313296c = false;
        mVar.f313297d = new CancellationSignal();
        Context context = mVar.f313294a;
        mVar.f313295b = e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.f46576zq), true, true, new f(this));
        ArrayList arrayListDa = ((nb0.o) ((ob0.n) n0.c(ob0.n.class))).da();
        if (arrayListDa == null || arrayListDa.size() <= 0) {
            ot4.d.b(new l(mVar), "doResetChatHistory");
        } else {
            mVar.f313295b.dismiss();
            e1.K(context, false, context.getString(R.string.kkb, Integer.valueOf(arrayListDa.size())), null, context.getString(R.string.fs8), context.getString(R.string.b98), new g(this, arrayListDa), new h(this), -1, R.color.f35461ch);
        }
    }
}

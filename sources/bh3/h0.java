package bh3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.qqmail.ui.MailAddrsViewControl;

/* loaded from: classes6.dex */
public class h0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MailAddrsViewControl f16011d;

    /* renamed from: e */
    public final /* synthetic */ i0 f16012e;

    public h0(i0 i0Var, MailAddrsViewControl mailAddrsViewControl) {
        this.f16012e = i0Var;
        this.f16011d = mailAddrsViewControl;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f16012e.f16021a.Y.postDelayed(new g0(this), 150L);
    }
}

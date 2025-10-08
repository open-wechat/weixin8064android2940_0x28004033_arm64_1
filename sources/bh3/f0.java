package bh3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.qqmail.ui.MailAddrsViewControl;

/* loaded from: classes6.dex */
public class f0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MailAddrsViewControl f15985d;

    /* renamed from: e */
    public final /* synthetic */ i0 f15986e;

    public f0(i0 i0Var, MailAddrsViewControl mailAddrsViewControl) {
        this.f15986e = i0Var;
        this.f15985d = mailAddrsViewControl;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f15985d.f145670f.setText("");
        this.f15986e.f16021a.Y.postDelayed(new e0(this), 150L);
    }
}

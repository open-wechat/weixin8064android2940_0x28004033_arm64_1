package um1;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.autogen.events.GotoCardHomePageEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class o implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f374321d;

    public o(Context context) {
        this.f374321d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        GotoCardHomePageEvent gotoCardHomePageEvent = new GotoCardHomePageEvent();
        gotoCardHomePageEvent.f51772g.f212420a = this.f374321d;
        gotoCardHomePageEvent.e();
        m2.j("MicroMsg.CardDialogHelper", "enter to cardhome", null);
    }
}

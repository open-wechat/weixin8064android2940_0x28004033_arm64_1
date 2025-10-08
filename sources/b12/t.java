package b12;

import android.content.Context;
import android.content.Intent;
import vz1.d2;

/* loaded from: classes7.dex */
public class t implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f10930a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f10931b;

    public t(d2 d2Var, Context context) {
        this.f10930a = d2Var;
        this.f10931b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        Intent intent = new Intent();
        intent.putExtra("Retr_Msg_content", this.f10930a.field_favProto.f410848s);
        Context context = this.f10931b;
        oq4.l.u(context, ".ui.transmit.RetransmitPreviewUI", intent, null);
        tw4.f.h(context);
    }
}

package q40;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import r53.q3;

/* loaded from: classes7.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f333006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f333007e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f333008f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LocationInfo f333009g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(Context context, b1 b1Var, String str, LocationInfo locationInfo) {
        super(3);
        this.f333006d = context;
        this.f333007e = b1Var;
        this.f333008f = str;
        this.f333009g = locationInfo;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        ((Number) obj3).intValue();
        Context context = this.f333006d;
        if (context instanceof MMActivity) {
            ((MMActivity) context).hideVKB();
        }
        if (zBooleanValue) {
            b1 b1Var = this.f333007e;
            b1Var.getClass();
            StringBuilder sb6 = new StringBuilder("quickShareLocation: ");
            String str2 = this.f333008f;
            sb6.append(str2);
            sb6.append(", ");
            LocationInfo locationInfo = this.f333009g;
            sb6.append(locationInfo.f135920m);
            m2.j(b1Var.f332935d, sb6.toString(), null);
            ((PluginMessengerFoundation) ((q3) bv4.n0.c(q3.class))).da().g(str2);
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_content", x03.w.b(locationInfo));
            intent.putExtra("Retr_Msg_Type", 9);
            intent.putExtra("Retr_MsgQuickShare", true);
            intent.putExtra("custom_send_text", str);
            intent.putExtra("Select_Conv_User", str2);
            oq4.l.u(context, ".ui.transmit.MsgRetransmitUI", intent, null);
        }
        return oh5.f0.f319900a;
    }
}

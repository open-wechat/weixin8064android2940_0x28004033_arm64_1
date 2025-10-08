package q40;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sendtowework.LocationData;
import tw4.g4;
import tw4.h4;
import vz1.b3;

@cv4.b
/* loaded from: classes2.dex */
public final class b1 extends bv4.w implements r40.i0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f332935d = "MicroMsg.POIMoreActionSheetLogicService";

    public static final void aa(b1 b1Var, g4 g4Var, r40.p0 p0Var, r40.m0 m0Var) {
        b1Var.getClass();
        if (g4Var == null) {
            return;
        }
        int iOrdinal = p0Var.f341907a.ordinal();
        r40.o0 o0Var = p0Var.f341907a;
        if (iOrdinal == 0) {
            g4Var.j(o0Var.ordinal(), a3.j(R.string.f46531yh), R.raw.icons_filled_share, a3.a(R.color.f35342m), p0Var.f341908b);
            return;
        }
        if (iOrdinal == 1) {
            g4Var.clear();
            ((h4) g4Var.j(o0Var.ordinal(), a3.j(R.string.guz), R.raw.icons_filled_share, a3.a(R.color.f35342m), p0Var.f341908b)).f367659o = TextUtils.TruncateAt.END;
            return;
        }
        boolean z16 = p0Var.f341908b;
        if (iOrdinal == 2) {
            g4Var.l(o0Var.ordinal(), a3.j(R.string.guw), R.raw.location_copy, z16);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            g4Var.l(o0Var.ordinal(), a3.j(R.string.gux), R.raw.location_correct, z16);
        }
    }

    public static final void da(b1 b1Var, Context context, MenuItem menuItem, int i16, r40.m0 m0Var) {
        String str = b1Var.f332935d;
        if (menuItem == null) {
            m2.j(str, "handleMenuSelect: menuItem null", null);
            return;
        }
        int itemId = menuItem.getItemId();
        r40.o0 o0Var = r40.o0.f341900d;
        if (itemId == 0) {
            LocationInfo locationInfo = m0Var.f341895c;
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_content", x03.w.b(locationInfo));
            intent.putExtra("Retr_Msg_Type", 9);
            b3.a(intent, new LocationData(locationInfo.f135920m, locationInfo.f135918h, Double.valueOf(locationInfo.f135916f), Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135917g)));
            oq4.l.u(context, ".ui.transmit.MsgRetransmitUI", intent, null);
            di5.l lVar = m0Var.f341897e;
            if (lVar != null) {
                lVar.invoke(o0Var);
                return;
            }
            return;
        }
        r40.o0 o0Var2 = r40.o0.f341902f;
        if (itemId == 2) {
            LocationInfo locationInfo2 = m0Var.f341895c;
            StringBuilder sb6 = new StringBuilder();
            String str2 = locationInfo2.f135920m;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            sb6.append(str2);
            sb6.append(' ');
            String str3 = locationInfo2.f135918h;
            sb6.append(str3 != null ? str3 : "");
            com.tencent.mm.sdk.platformtools.b0.e(sb6.toString());
            co.a.makeText(context, R.string.f46332st, 0).show();
            di5.l lVar2 = m0Var.f341897e;
            if (lVar2 != null) {
                lVar2.invoke(o0Var2);
                return;
            }
            return;
        }
        if (itemId == 3) {
            LocationInfo locationInfo3 = m0Var.f341895c;
            StringBuilder sb7 = new StringBuilder("showPOICorrectGuideView: ");
            sb7.append(locationInfo3 != null ? locationInfo3.f135920m : null);
            m2.j(str, sb7.toString(), null);
            String str4 = locationInfo3 != null ? locationInfo3.f135923p : null;
            String str5 = str4 == null ? "" : str4;
            String str6 = locationInfo3 != null ? locationInfo3.f135920m : null;
            String str7 = str6 == null ? "" : str6;
            String str8 = locationInfo3 != null ? locationInfo3.f135918h : null;
            ((s0) ((r40.h0) bv4.n0.c(r40.h0.class))).aa(context, new r40.l0(str5, str7, str8 == null ? "" : str8, locationInfo3 != null ? (float) locationInfo3.f135916f : 0.0f, locationInfo3 != null ? (float) locationInfo3.f135915e : 0.0f));
            di5.l lVar3 = m0Var.f341897e;
            if (lVar3 != null) {
                lVar3.invoke(o0Var2);
            }
        }
    }
}

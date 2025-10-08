package ky1;

import com.tencent.mm.sdk.platformtools.m2;
import ie0.d;
import java.util.Map;
import kotlin.jvm.internal.o;
import ox1.g;
import ox1.l;
import wq4.pm6;

/* loaded from: classes14.dex */
public final class a implements d {
    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        if (objArr.length == 0) {
            return;
        }
        Object obj2 = objArr[0];
        o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj2).intValue();
        b.f294548a = 10 == iIntValue;
        b.f294550c = Integer.MAX_VALUE == iIntValue;
        pm6 pm6Var = new pm6();
        pm6Var.f407502d = String.valueOf(iIntValue);
        pm6Var.f407510o = System.currentTimeMillis();
        pm6Var.f407503e = pm6Var.f407502d;
        pm6Var.f407504f = "MMPopupWindow$PopupViewContainer";
        pm6Var.f407506h = "MMPopupWindow$PopupViewContainer";
        g gVar = g.f323015e;
        pm6Var.f407507i = 1;
        pm6Var.f407516u = 0;
        m2.j("HABBYGE-MALI.SubMenuMonitor", "SubMenuMonitor, viewCallback:\nid=" + pm6Var.f407502d + "\ntimestamp=" + pm6Var.f407510o + "\neventId=" + pm6Var.f407507i, null);
        Map map = l.f323031a;
        l.f323035e.a(null, pm6Var);
    }
}

package cs2;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import bv4.m;
import bv4.n0;
import com.tencent.mm.autogen.events.NotifyEnterChattingEvent;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import dl.ll;
import dz0.w6;
import e10.q;
import kotlin.jvm.internal.o;
import nt0.w1;
import oq4.l;
import org.json.JSONObject;
import pp2.f5;
import pp2.i9;
import s00.x0;
import tw4.u7;
import v52.f1;
import wq4.a04;
import wq4.jp1;
import wq4.zg0;
import wq4.zx3;
import xr2.c0;
import yr2.p;
import zb5.e0;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f205722a = new d();

    public final void a(Context context, yr2.c item, int i16) {
        o.g(context, "context");
        o.g(item, "item");
        if (item instanceof p) {
            p pVar = (p) item;
            NotifyEnterChattingEvent notifyEnterChattingEvent = new NotifyEnterChattingEvent();
            ll llVar = notifyEnterChattingEvent.f51886g;
            String str = pVar.f438984h;
            llVar.f213523a = str;
            if (notifyEnterChattingEvent.e()) {
                m2.j("ForceNotifyUtil", "jumpChattingUI LauncherUI running, jump chatting username:" + str, null);
            } else {
                m2.j("ForceNotifyUtil", "jumpChattingUI LauncherUI background, jump chatting username:" + str, null);
                Intent intent = new Intent();
                intent.putExtra("Chat_Self", w1.s());
                intent.putExtra("Chat_User", str);
                intent.putExtra("finish_direct", true);
                l.u(context, ".ui.chatting.ChattingUI", intent, null);
            }
            ((c0) ((q) n0.c(q.class))).ma(1, 1, pVar.f438984h, i16, item.f438946d);
            return;
        }
        if (item instanceof yr2.o) {
            yr2.o oVar = (yr2.o) item;
            String str2 = oVar.f438980s;
            long jY = v.Y(oVar.f438973i);
            long jY2 = v.Y(oVar.f438974m);
            m mVarC = n0.c(i9.class);
            o.f(mVarC, "getService(...)");
            i9.X6((i9) mVarC, jY, jY2, "", -1, -1, 7L, "temp_7", -1, -1, "", "", System.currentTimeMillis(), -1, null, null, 24576, null);
            ((w6) ((f5) n0.c(f5.class))).getClass();
            ((mz.m) ((nz.q) n0.c(nz.q.class))).getClass();
            ex1.a.f("temp_7");
            Intent intent2 = new Intent();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("notice_id", str2 == null ? "" : str2);
            } catch (Throwable unused) {
            }
            intent2.putExtra("key_chnl_extra", jSONObject.toString());
            String strLc = ((w6) ((f5) n0.c(f5.class))).lc(25, 14, 65);
            zx3 zx3Var = new zx3();
            zx3Var.set(0, Long.valueOf(jY));
            zx3Var.set(1, Long.valueOf(jY2));
            String str3 = oVar.f438975n;
            if (str3 == null) {
                str3 = "";
            }
            zx3Var.set(2, str3);
            String str4 = oVar.f438979r;
            if (str4 == null) {
                str4 = "";
            }
            zx3Var.set(3, str4);
            zx3Var.set(4, "");
            zx3Var.set(5, "");
            zx3Var.set(6, ((v4) ((x0) n0.c(x0.class))).mc(jY2));
            String str5 = z.f182616a;
            if (vs4.c.a() && ((jp1) zx3Var.getCustom(6)) != null) {
                u7.m(a3.f181960a, "\u547d\u4e2dliveinfo\u9884\u52a0\u8f7d");
            }
            zg0 zg0Var = new zg0();
            zg0Var.set(0, strLc);
            zg0Var.set(1, "");
            zg0Var.set(3, -1);
            zg0Var.set(4, -1);
            zg0Var.set(5, -1);
            a04 a04Var = new a04();
            a04Var.set(0, Integer.valueOf(str2 == null || str2.length() == 0 ? 2 : 1));
            a04Var.set(12, Integer.valueOf(x8.D1(oVar.f438981t, 0)));
            zg0Var.set(7, a04Var);
            ((f1) ((e0) n0.c(e0.class))).sa(context, intent2, zx3Var, true, zg0Var, null);
            ((c0) ((q) n0.c(q.class))).ma(1, 2, oVar.f438973i, i16, item.f438946d);
        }
    }
}

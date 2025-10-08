package pm;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.ChatroomInfoUI;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.b2;
import nt0.q1;
import nt0.s1;
import nt0.w1;
import r53.i3;
import rg0.j1;
import tw4.e1;
import wk5.t;

/* loaded from: classes7.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f328694a;

    /* renamed from: b, reason: collision with root package name */
    public final String f328695b;

    /* renamed from: c, reason: collision with root package name */
    public final String f328696c;

    /* renamed from: d, reason: collision with root package name */
    public final ChatroomInfoUI.LocalHistoryInfo f328697d;

    /* renamed from: e, reason: collision with root package name */
    public final long f328698e;

    /* renamed from: f, reason: collision with root package name */
    public final b f328699f;

    /* renamed from: g, reason: collision with root package name */
    public final e2 f328700g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f328701h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f328702i;

    public n(MMActivity context, String str, String str2, ChatroomInfoUI.LocalHistoryInfo localHistoryInfo, long j16, b iChatRoomAddContactCallback) {
        o.g(context, "context");
        o.g(iChatRoomAddContactCallback, "iChatRoomAddContactCallback");
        this.f328694a = context;
        this.f328695b = str;
        this.f328696c = str2;
        this.f328697d = localHistoryInfo;
        this.f328698e = j16;
        this.f328699f = iChatRoomAddContactCallback;
        e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(str);
        this.f328700g = e2VarG0;
        this.f328701h = oh5.h.a(new m(this));
        this.f328702i = oh5.h.a(new l(this));
        if (e2VarG0 == null) {
            m2.e("MicroMsg.ChatRoomAddContactProcess", "member is null!!!", null);
            return;
        }
        int iG0 = e2VarG0.G0();
        if (!(!e2VarG0.S0() && (!d3.h4(str) ? iG0 != 2 : (iG0 & 1) != 1))) {
            b(null, R.string.f45827dm);
            return;
        }
        r1 r1Var = new r1(context);
        r1Var.g(c(R.string.f48630i20));
        r1Var.n(c(R.string.f46523ya));
        r1Var.a(true);
        r1Var.f(Boolean.TRUE);
        r1Var.j(c(R.string.f46319sg));
        r1Var.f198587a.f198396b.f198320d = c(R.string.hs9);
        r1Var.b(new a(this));
        r1Var.o();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(pm.n r20, int r21, int r22, ns4.d r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 1007
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pm.n.a(pm.n, int, int, ns4.d, java.lang.String):void");
    }

    public final void b(String str, int i16) {
        ArrayList arrayListP1;
        String str2 = this.f328695b;
        boolean zA4 = d3.A4(str2);
        MMActivity mMActivity = this.f328694a;
        String str3 = this.f328696c;
        if (zA4 && !b2.C(str2) && !q1.a(str3)) {
            e1.r(mMActivity, c(R.string.i5c), c(R.string.f46545yv));
            return;
        }
        String strS = w1.s();
        boolean z16 = x8.f182599a;
        if (strS == null) {
            strS = "";
        }
        boolean z17 = true;
        if (!o.b(strS, str3)) {
            ((hw.a) ((iw.i) n0.c(iw.i.class))).getClass();
            List listM = s1.m(str2);
            if (listM == null) {
                z17 = false;
            } else {
                Iterator it = listM.iterator();
                boolean z18 = false;
                while (it.hasNext()) {
                    if (o.b((String) it.next(), str3)) {
                        z18 = true;
                    }
                }
                z17 = z18;
            }
        }
        if (z17) {
            e1.r(mMActivity, c(R.string.f45813d8), c(R.string.f46545yv));
        } else {
            if (str3 == null || (arrayListP1 = x8.P1((String[]) new t(",").e(str3, 0).toArray(new String[0]))) == null) {
                return;
            }
            com.tencent.mm.roomsdk.model.factory.a aVarJ = ((r80.e) ((s80.e) n0.c(s80.e.class))).aa(str2).j(str2, arrayListP1, str, this.f328697d);
            aVarJ.f181771d = new c(this);
            aVarJ.c(this.f328694a, c(R.string.f46545yv), c(i16), true, true, new d(aVarJ));
        }
    }

    public final String c(int i16) {
        String string = this.f328694a.getString(i16);
        o.f(string, "getString(...)");
        return string;
    }

    public final String d(int i16, Object... formatArgs) {
        o.g(formatArgs, "formatArgs");
        String string = this.f328694a.getString(i16, Arrays.copyOf(formatArgs, formatArgs.length));
        o.f(string, "getString(...)");
        return string;
    }

    public final void e(String str, List list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            linkedList.add(list.get(i16));
        }
        q1.c(str, linkedList, c(R.string.b07), true, "weixin://findfriend/verifycontact/" + str + '/');
    }

    public final boolean f() {
        return x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("ChatroomGlobalSwitch"), 1) == 1;
    }

    public final List g(List list) {
        LinkedList linkedList = new LinkedList();
        if (!j1.a() || list == null) {
            return linkedList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strL2 = (String) it.next();
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(strL2, true);
            if (d3VarN != null && ((int) d3VarN.f61774x2) != 0) {
                strL2 = d3VarN.l2();
                o.f(strL2, "getDisplayRemark(...)");
            }
            linkedList.add(strL2);
        }
        return linkedList;
    }
}

package y42;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.assist.u3;
import com.tencent.mm.plugin.finder.feed.bg;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.sdk.platformtools.a3;
import dz0.a8;
import g32.i4;
import java.util.LinkedList;
import org.json.JSONException;
import pp2.c7;
import pp2.i9;
import wq4.al2;
import wq4.f22;
import wq4.g22;
import wq4.i22;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class s0 extends o {
    @Override // y42.k, y42.u2
    public void d(c75.s0 holder, View jumpView, l0 infoEx) {
        long jY;
        BaseFinderFeed baseFinderFeed;
        FinderItem feedObject;
        jp1 liveInfo;
        String necessary_params;
        BaseFinderFeed baseFinderFeed2;
        FinderItem feedObject2;
        jp1 liveInfo2;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.d(holder, jumpView, infoEx);
        Context context = holder.f20431e;
        if (context == null) {
            return;
        }
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c7 c7Var = (c7) zVar.a((AppCompatActivity) context).c(c7.class);
        l0 l0Var = this.f429587b;
        long j16 = 0;
        u3.f97096a.d(((a8) ((i9) bv4.n0.c(i9.class))).aa(((bg) c7Var).getActivity()), yc2.q1.f434330w2, ph5.c1.h(new oh5.l("liveid", String.valueOf((l0Var == null || (baseFinderFeed2 = l0Var.f429616f) == null || (feedObject2 = baseFinderFeed2.getFeedObject()) == null || (liveInfo2 = feedObject2.getLiveInfo()) == null) ? 0L : liveInfo2.getLong(0)))));
        i9 i9Var = (i9) bv4.n0.c(i9.class);
        if (context == null) {
            return;
        }
        al2 al2VarAa = ((a8) i9Var).aa(context);
        StringBuilder sb6 = new StringBuilder("contextId = ");
        sb6.append(al2VarAa != null ? al2VarAa.getString(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRightBottomSearchComponentJumperViewHandler", sb6.toString(), null);
        NativeInfo native_info = infoEx.f429607a.getNative_info();
        if (native_info == null || (necessary_params = native_info.getNecessary_params()) == null) {
            jY = 0;
        } else {
            try {
                lf0.g gVar = new lf0.g(necessary_params);
                try {
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
                }
                String string = gVar.has("params") ? gVar.getString("params") : null;
                lf0.g gVar2 = new lf0.g(string);
                try {
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
                }
                String string2 = gVar2.has("refer_object_id") ? gVar2.getString("refer_object_id") : null;
                jY = ah0.v.Y(string2);
            } catch (JSONException unused) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveRightBottomSearchComponentJumperViewHandler", "Failed to parse JSON from necessary_params:".concat(necessary_params), null);
            }
        }
        i22 i22Var = new i22();
        i22Var.set(1, i4.f235504a.b(13215, al2VarAa));
        l0 l0Var2 = this.f429587b;
        if (l0Var2 != null && (baseFinderFeed = l0Var2.f429616f) != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (liveInfo = feedObject.getLiveInfo()) != null) {
            j16 = liveInfo.getLong(0);
        }
        i22Var.set(3, Long.valueOf(j16));
        i22Var.set(4, Long.valueOf(jY));
        i22Var.set(7, w(infoEx, false));
        Context context2 = a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        i22Var.set(6, np2.c.e(context2));
        i22Var.d().j().K(q0.f429674a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00af, code lost:
    
        r13 = r13.getNecessary_params();
     */
    @Override // y42.k, y42.u2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(boolean r12, c75.s0 r13, android.view.View r14, y42.l0 r15) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.s0.e(boolean, c75.s0, android.view.View, y42.l0):void");
    }

    public final LinkedList w(l0 l0Var, boolean z16) {
        LinkedList linkedList = new LinkedList();
        g22 g22Var = new g22();
        g22Var.set(0, 1);
        g22Var.set(1, l0Var.f429607a);
        f22 f22Var = new f22();
        f22Var.set(0, Integer.valueOf(z16 ? 7 : 8));
        f22Var.set(3, g22Var);
        linkedList.add(f22Var);
        return linkedList;
    }
}

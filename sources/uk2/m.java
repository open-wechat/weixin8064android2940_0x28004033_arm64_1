package uk2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import dz0.na;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import sf2.j5;
import wq4.ao1;
import wq4.bn2;
import wq4.f14;
import wq4.gu2;
import wq4.ts5;
import zd2.c6;

/* loaded from: classes3.dex */
public final class m implements wk2.q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f373781a;

    public m(h1 h1Var) {
        this.f373781a = h1Var;
    }

    public void a() {
        gu2 gu2Var;
        gu2 gu2Var2;
        h1 h1Var = this.f373781a;
        tb2.e eVar = h1Var.f373698f;
        ao1 ao1Var = ((c6) eVar.a(c6.class)).N;
        String string = null;
        FinderJumpInfo finderJumpInfo = ao1Var != null ? (FinderJumpInfo) ao1Var.getCustom(35) : null;
        ViewGroup viewGroup = h1Var.f373696d;
        if (finderJumpInfo != null) {
            StringBuilder sb6 = new StringBuilder("jump manage mini app, appId = ");
            MiniAppInfo mini_app_info = finderJumpInfo.getMini_app_info();
            sb6.append(mini_app_info != null ? mini_app_info.getApp_id() : null);
            sb6.append(", path = ");
            MiniAppInfo mini_app_info2 = finderJumpInfo.getMini_app_info();
            sb6.append(mini_app_info2 != null ? mini_app_info2.getPath() : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", sb6.toString(), null);
            pa paVar = (pa) bv4.n0.c(pa.class);
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            f14 f14Var = new f14();
            f14Var.set(1, finderJumpInfo);
            ((dz0.d2) paVar).fa(context, f14Var, null, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "jump manage native", null);
            Intent intent = new Intent();
            ts5 ts5Var = new ts5();
            ao1 ao1Var2 = ((c6) eVar.a(c6.class)).f443651n;
            ts5Var.set(0, (ao1Var2 == null || (gu2Var2 = (gu2) ao1Var2.getCustom(2)) == null) ? null : gu2Var2.getString(0));
            ao1 ao1Var3 = ((c6) eVar.a(c6.class)).f443651n;
            if (ao1Var3 != null && (gu2Var = (gu2) ao1Var3.getCustom(2)) != null) {
                string = gu2Var.getString(1);
            }
            ts5Var.set(1, string);
            ts5Var.set(2, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444313m));
            ts5Var.set(3, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0)));
            ts5Var.set(4, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
            ts5Var.set(5, String.valueOf(((zd2.v0) eVar.a(zd2.v0.class)).f444144f2));
            ts5Var.set(6, ((zd2.v0) eVar.a(zd2.v0.class)).E3);
            ts5Var.set(7, ((zd2.v0) eVar.a(zd2.v0.class)).T2);
            ts5Var.set(8, Integer.valueOf(((zd2.v0) eVar.a(zd2.v0.class)).Q ? 3 : 1));
            LinkedList linkedList = h1Var.M.f383830q;
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedList) {
                j5 j5Var = (j5) obj;
                if ((j5Var instanceof qd2.i0) || ((j5Var instanceof qd2.m0) && ((qd2.m0) j5Var).f335606v.getInteger(43) != 10)) {
                    arrayList.add(obj);
                }
            }
            intent.putExtra("KEY_PARAMS", ts5Var.toByteArray());
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                j5 j5Var2 = (j5) it.next();
                bn2 bn2Var = new bn2();
                if (j5Var2 instanceof qd2.i0) {
                    bn2Var.set(0, 1L);
                    qd2.i0 i0Var = (qd2.i0) j5Var2;
                    bn2Var.set(1, i0Var.f335592v);
                    i0Var.f335592v.toByteArray();
                } else if (j5Var2 instanceof qd2.m0) {
                    bn2Var.set(0, 0L);
                    bn2Var.set(2, ((qd2.m0) j5Var2).f335606v);
                }
                arrayList2.add(bn2Var.toByteArray());
            }
            intent.putExtra("KEY_PRODUCTLIST", arrayList2);
            na naVar = (na) bv4.n0.c(na.class);
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context2;
            ((com.tencent.mm.plugin.finder.assist.j0) naVar).getClass();
            intent.setClass(activity, (Class) ((oh5.n) zp2.v0.I).getValue());
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(1013);
            arrayList3.add(intent);
            Collections.reverse(arrayList3);
            ie0.a.k(activity, arrayList3.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveShoppingManagerUIForResult", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            activity.overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
        }
        if (h1Var.w()) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).lb(2, 5, 0);
        }
    }
}

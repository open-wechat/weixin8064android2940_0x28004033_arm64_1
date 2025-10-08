package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.k94;
import wq4.l94;
import wq4.sm2;
import wq4.um2;

/* loaded from: classes7.dex */
public abstract class lc {
    public static void a(mc mcVar, List list) {
        k94 k94Var = (k94) list.get(0);
        int i16 = mcVar.f191784k;
        int i17 = (int) ((k94Var.getFloat(3) * i16) / k94Var.getFloat(2));
        double d16 = i17;
        double d17 = i16;
        double d18 = 1.3333333730697632d * d17;
        if (d16 > d18) {
            i16 = (int) d18;
        } else if (d16 >= d17 * 1.0d) {
            i16 = i17;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mcVar.f191777d.getLayoutParams();
        layoutParams.height = i16;
        mcVar.f191777d.setLayoutParams(layoutParams);
    }

    public static void b(Activity activity, com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        if (com.tencent.mm.sdk.platformtools.x8.K0(i8Var.j()) || (qVarU = rn0.q.u(i8Var.j())) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        intent.putExtra("Retr_Msg_Type", 26);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_Msg_content", rn0.q.t(qVarU, null, null));
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        intent.putExtra("scene_from", 17);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMegaVideo", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMegaVideo", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void c(View view, nx4.c cVar, pp2.o oVar, Intent intent, boolean z16, boolean z17) {
        boolean z18;
        ImageView imageView = (ImageView) view.findViewById(R.id.bo1);
        LinkedList list = oVar.f329520b.getList(6);
        Activity activityG = cVar.g();
        int i16 = 0;
        if (imageView == null || list.isEmpty() || ((k94) list.get(0)).getFloat(2) == 0.0f || ((k94) list.get(0)).getFloat(3) == 0.0f) {
            z18 = false;
        } else {
            intent.putExtra("key_view_info", s65.m6.b(imageView, activityG.getWindow().getDecorView()));
            intent.putExtra("key_image_url", com.tencent.mm.sdk.platformtools.x8.K0(((k94) list.get(0)).getString(4)) ? ((k94) list.get(0)).getString(4) : ((k94) list.get(0)).getString(1));
            intent.putExtra("key_image_height", ((k94) list.get(0)).getFloat(3));
            intent.putExtra("key_image_width", ((k94) list.get(0)).getFloat(2));
            if (z16) {
                intent.putExtra("key_nine_patch_id", R.drawable.c0g);
            } else {
                intent.putExtra("key_nine_patch_id", R.drawable.c05);
            }
            z18 = intent.getIntExtra("business_type", 0) == 0;
            View view2 = (View) view.getParent();
            if (view2 != null && (view2.getTag() instanceof Long)) {
                Long l16 = (Long) view2.getTag();
                intent.putExtra("key_animate_id", l16.longValue());
                ChattingItemAppMsgMegaVideo$ShareCloseListener chattingItemAppMsgMegaVideo$ShareCloseListener = new ChattingItemAppMsgMegaVideo$ShareCloseListener();
                chattingItemAppMsgMegaVideo$ShareCloseListener.f190405e = l16.longValue();
                chattingItemAppMsgMegaVideo$ShareCloseListener.f190404d = new WeakReference(view2);
                chattingItemAppMsgMegaVideo$ShareCloseListener.alive();
            }
        }
        pp2.w9 w9Var = (pp2.w9) bv4.n0.c(pp2.w9.class);
        l94 megaObject = oVar.f329520b;
        ((f12.m2) w9Var).getClass();
        kotlin.jvm.internal.o.g(megaObject, "megaObject");
        com.tencent.mm.plugin.finder.assist.r7 r7Var = com.tencent.mm.plugin.finder.assist.r7.f97042a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", "getFinderShareObject from megaVideo", null);
        um2 um2Var = new um2();
        um2Var.set(0, megaObject.getString(0));
        um2Var.set(8, megaObject.getString(7));
        um2Var.set(2, megaObject.getString(2));
        um2Var.set(1, megaObject.getString(1));
        um2Var.set(4, megaObject.getString(4));
        um2Var.set(3, megaObject.getString(3));
        um2Var.set(10, megaObject.getString(8));
        um2Var.set(11, megaObject.getString(9));
        um2Var.set(5, 11111);
        um2Var.set(6, Integer.valueOf(megaObject.getList(6).size()));
        LinkedList list2 = um2Var.getList(7);
        LinkedList<k94> list3 = megaObject.getList(6);
        kotlin.jvm.internal.o.f(list3, "getMediaList(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list3, 10));
        for (k94 k94Var : list3) {
            sm2 sm2Var = new sm2();
            sm2Var.set(i16, 4);
            sm2Var.set(1, k94Var.getString(i16));
            sm2Var.set(2, k94Var.getString(1));
            sm2Var.set(6, k94Var.getString(4));
            sm2Var.set(3, Float.valueOf(k94Var.getFloat(2)));
            sm2Var.set(4, Float.valueOf(k94Var.getFloat(3)));
            sm2Var.set(5, Integer.valueOf(k94Var.getInteger(5)));
            arrayList.add(sm2Var);
            i16 = 0;
        }
        list2.addAll(arrayList);
        intent.putExtra("KEY_AUTHORIZATION_CONTENT", rn0.q.t(r7Var.i(um2Var), null, null));
        wi2.o oVar2 = (wi2.o) ((pp2.y9) bv4.n0.c(pp2.y9.class));
        if (oVar2.aa() && oVar2.da()) {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(z17 ? 3 : 2, 2, 20, intent);
            intent.putExtra("KEY_FINDER_JUMP_HOT_TAB", true);
            al2 al2VarAa = ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).aa(cVar.g());
            long jY = ah0.v.Y(oVar.f329520b.getString(0));
            String string = oVar.f329520b.getString(7);
            String string2 = oVar.f329520b.getString(1);
            Activity activityG2 = cVar.g();
            lc$$a lc__a = new lc$$a(intent, cVar);
            String str = string == null ? "" : string;
            androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(bj2.k.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            bj2.k kVar = (bj2.k) c1VarA;
            if (!kVar.A3(jY, 4, 6) && activityG2 != null) {
                kVar.F3(jY, 4, 6);
                g32.d4 d4Var = new g32.d4(jY, string2 == null ? "" : string2, str, 4, al2VarAa);
                qp2.j.r(d4Var, activityG2, null, 0L, 6, null);
                d4Var.j().s(new wi2.n(kVar, 4, jY, lc__a));
            }
        } else {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(z17 ? 3 : 2, 2, 25, intent);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1.f11528a.w(cVar.g(), intent, false);
        }
        if (z18) {
            activityG.overridePendingTransition(R.anim.p, R.anim.p);
        }
    }
}

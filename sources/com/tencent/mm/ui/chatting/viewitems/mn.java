package com.tencent.mm.ui.chatting.viewitems;

import android.util.Base64;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes3.dex */
public final class mn extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public final String f191806s = "ChattingItemFinderLiveSubscriptionNotifyTmpl";

    /* renamed from: t, reason: collision with root package name */
    public nx4.c f191807t;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view == null || view.getTag() == null) {
            view = new zi(layoutInflater, R.layout.cnf);
            jn jnVar = new jn();
            jnVar.f191594b = view.findViewById(R.id.bkn);
            jnVar.checkBox = (CheckBox) view.findViewById(R.id.bkf);
            jnVar.maskView = view.findViewById(R.id.bpa);
            jnVar.timeTV = (TextView) view.findViewById(R.id.f40375br1);
            View view2 = jnVar.f191594b;
            if (view2 != null) {
                jnVar.f191595c = (ImageView) view2.findViewById(R.id.qmn);
                jnVar.f191596d = (TextView) view2.findViewById(R.id.qmt);
                jnVar.f191597e = (ImageView) view2.findViewById(R.id.qmm);
                jnVar.f191598f = view2.findViewById(R.id.qms);
                TextView textView = (TextView) view2.findViewById(R.id.i0j);
                jnVar.f191599g = textView;
                com.tencent.mm.ui.oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
                jnVar.f191600h = (LinearLayout) view2.findViewById(R.id.qmq);
                jnVar.f191601i = (TextView) view2.findViewById(R.id.qmw);
                jnVar.f191602j = view2.findViewById(R.id.qmu);
                jnVar.f191603k = view2.findViewById(R.id.kgg);
            }
            view.setTag(jnVar);
        }
        return view;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean J() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        Object tag = view != null ? view.getTag() : null;
        gt gtVar = tag instanceof gt ? (gt) tag : null;
        boolean z16 = false;
        if (gtVar == null) {
            return false;
        }
        int iC = gtVar.c();
        nx4.c cVar = this.f191807t;
        if (cVar != null && !cVar.D()) {
            z16 = true;
        }
        if (z16 && g4Var != null) {
            g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c ui6, com.tencent.mm.storage.i8 i8Var, String str) {
        oh5.f0 f0Var;
        ImageView imageView;
        kotlin.jvm.internal.o.g(ui6, "ui");
        this.f191807t = ui6;
        kotlin.jvm.internal.o.e(g0Var, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ChattingItemFinderLiveSubscriptionNotifyTmpl.FinderLiveSubscriptionNotifyHolder");
        jn jnVar = (jn) g0Var;
        kotlin.jvm.internal.o.d(i8Var);
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.j(), "msg", null);
        String str2 = "tmplId = " + ((String) mapC.get(".msg.appmsg.templateid"));
        String str3 = this.f191806s;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        String str4 = (String) mapC.get(".msg.appmsg.service_notify.title.avatar");
        String str5 = str4 == null ? "" : str4;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str6 = (String) mapC.get(".msg.appmsg.service_notify.title.nickname");
        String str7 = str6 == null ? "" : str6;
        String str8 = (String) mapC.get(".msg.appmsg.service_notify.title.iconUrl");
        String str9 = str8 == null ? "" : str8;
        String str10 = (String) mapC.get(".msg.appmsg.service_notify.header");
        String str11 = str10 == null ? "" : str10;
        String str12 = (String) mapC.get(".msg.appmsg.service_notify.jump_info_base64");
        if (str12 == null) {
            str12 = "";
        }
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        byte[] bArrDecode = Base64.decode(str12, 0);
        if (bArrDecode == null) {
            finderJumpInfo = null;
        } else {
            try {
                finderJumpInfo.parseFrom(bArrDecode);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        StringBuilder sb6 = new StringBuilder("jumpinfo type = ");
        sb6.append(finderJumpInfo != null ? Integer.valueOf(finderJumpInfo.getJumpinfo_type()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str3, sb6.toString(), null);
        ImageView imageView2 = jnVar.f191595c;
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (imageView2 != null) {
            p1Var.a().c(((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).aa(str5, f40.f119622f), imageView2, p1Var.h(oe2.o1.f319034p));
        }
        TextView textView = jnVar.f191596d;
        if (textView != null) {
            textView.setText(str7);
        }
        ImageView imageView3 = jnVar.f191597e;
        if (imageView3 != null) {
            if (str9.length() > 0) {
                ImageView imageView4 = jnVar.f191597e;
                if (imageView4 != null) {
                    imageView4.setVisibility(0);
                }
                p1Var.a().c(((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).aa(str9, f40.f119622f), imageView3, p1Var.h(oe2.o1.f319034p));
            } else {
                ImageView imageView5 = jnVar.f191597e;
                if (imageView5 != null) {
                    imageView5.setVisibility(8);
                }
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null && (imageView = jnVar.f191597e) != null) {
            imageView.setVisibility(8);
        }
        TextView textView2 = jnVar.f191599g;
        if (textView2 != null) {
            textView2.setText(str11);
        }
        LinkedList<kn> linkedList = new LinkedList();
        int i16 = 1;
        String str13 = ".msg.appmsg.service_notify.display_list.item";
        while (mapC.containsKey(str13)) {
            String str14 = (String) mapC.get(str13 + ".topic");
            if (str14 == null) {
                str14 = "";
            }
            String str15 = (String) mapC.get(str13 + ".content");
            if (str15 == null) {
                str15 = "";
            }
            linkedList.add(new kn(str14, str15));
            str13 = ".msg.appmsg.service_notify.display_list.item" + i16;
            i16++;
        }
        StringBuilder sb7 = new StringBuilder("infoList = ");
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        for (kn knVar : linkedList) {
            arrayList.add(knVar.f191678a + ": " + knVar.f191679b);
        }
        sb7.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j(str3, sb7.toString(), null);
        View view = jnVar.f191594b;
        if (view != null) {
            LinearLayout linearLayout = jnVar.f191600h;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            for (kn knVar2 : linkedList) {
                View viewInflate = com.tencent.mm.ui.ad.b(view.getContext()).inflate(R.layout.awa, (ViewGroup) null);
                TextView textView3 = (TextView) viewInflate.findViewById(R.id.hcp);
                if (textView3 != null) {
                    textView3.setText(knVar2.f191678a);
                }
                TextView textView4 = (TextView) viewInflate.findViewById(R.id.hcw);
                if (textView4 != null) {
                    textView4.setMaxLines(2);
                    textView4.setText(knVar2.f191679b);
                }
                LinearLayout linearLayout2 = jnVar.f191600h;
                if (linearLayout2 != null) {
                    linearLayout2.addView(viewInflate);
                }
            }
        }
        String str16 = (String) mapC.get(".msg.appmsg.service_notify.tail");
        String str17 = str16 != null ? str16 : "";
        if (str17.length() > 0) {
            View view2 = jnVar.f191602j;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemFinderLiveSubscriptionNotifyTmpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemFinderLiveSubscriptionNotifyTmpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView5 = jnVar.f191601i;
            if (textView5 != null) {
                textView5.setText(str17);
            }
        } else {
            View view3 = jnVar.f191602j;
            if (view3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemFinderLiveSubscriptionNotifyTmpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemFinderLiveSubscriptionNotifyTmpl", "filling", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        View view4 = jnVar.f191594b;
        if (view4 != null) {
            view4.setOnClickListener(new ln(finderJumpInfo));
        }
    }
}

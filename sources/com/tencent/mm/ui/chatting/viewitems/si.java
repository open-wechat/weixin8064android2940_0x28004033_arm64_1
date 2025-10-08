package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.util.Base64;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.ChattingUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes7.dex */
public class si extends a0 implements tz4.a {
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.dnk);
        ui uiVar = new ui();
        uiVar.a(ziVar);
        ziVar.setTag(uiVar);
        return ziVar;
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
        gt gtVar = (gt) view.getTag();
        if (gtVar == null) {
            return false;
        }
        g4Var.c(gtVar.c(), 100, 0, view.getContext().getString(R.string.b3p), R.raw.icons_filled_delete);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    public final String Z(Map map) {
        try {
            String str = (String) map.get(".msg.brandecsmsg.version");
            String str2 = (String) map.get(".msg.brandecsmsg.digest");
            if (str != null) {
                if (str.equals("1")) {
                    if (str2 != null) {
                        try {
                            byte[] bArrDecode = Base64.decode(str2, 2);
                            kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
                            str2 = new String(bArrDecode, wk5.c.f393260a);
                        } catch (Exception unused) {
                        }
                    } else {
                        str2 = "";
                    }
                }
            }
            return str2 != null ? str2 : "";
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingItemBrandEcsPrivateNoticeMsg", e16, "getFinalDigest failed", new Object[0]);
            return "";
        }
    }

    @Override // tz4.a
    public boolean b() {
        return false;
    }

    @Override // tz4.a
    public py4.c c(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return new ti(cVar, i8Var);
    }

    @Override // tz4.a
    public void d(final nx4.c cVar, final com.tencent.mm.storage.i8 i8Var, String str, tz4.w0 w0Var) {
        final Map mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.j(), "msg", null);
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.si$$a
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                final Map map = mapC;
                final nx4.c cVar2 = cVar;
                final ui uiVar = (ui) g0Var;
                final si siVar = this.f192404a;
                siVar.getClass();
                rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
                ImageView imageView = uiVar.f192803c;
                final com.tencent.mm.storage.i8 i8Var2 = i8Var;
                ((com.tencent.mm.feature.avatar.w) zVar).ga(imageView, i8Var2.V0());
                gt gtVar = new gt();
                gtVar.f191146d = uiVar;
                gtVar.f180291a = i8Var2;
                gtVar.f191144b = i8Var2.V0();
                uiVar.f192804d.setTag(gtVar);
                uiVar.f192804d.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.chatting.viewitems.si$$c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        si siVar2 = siVar;
                        siVar2.getClass();
                        ArrayList arrayList = new ArrayList();
                        ui uiVar2 = uiVar;
                        arrayList.add(uiVar2);
                        com.tencent.mm.storage.i8 i8Var3 = i8Var2;
                        arrayList.add(i8Var3);
                        Map map2 = map;
                        arrayList.add(map2);
                        nx4.c cVar3 = cVar2;
                        arrayList.add(cVar3);
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemBrandEcsPrivateNoticeMsg", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", siVar2, array);
                        if (map2 != null) {
                            try {
                                com.tencent.wechat.aff.brand_service.a aVar = com.tencent.wechat.aff.brand_service.a.f202667b;
                                com.tencent.wechat.mm.brand_service.w wVar = new com.tencent.wechat.mm.brand_service.w();
                                com.tencent.wechat.mm.brand_service.v vVar = new com.tencent.wechat.mm.brand_service.v();
                                vVar.f204037g = com.tencent.wechat.mm.brand_service.u.Click;
                                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                                vVar.f204036f = System.currentTimeMillis();
                                String strV0 = i8Var3.V0();
                                String str2 = "";
                                if (strV0 == null) {
                                    strV0 = "";
                                }
                                vVar.f204035e = strV0;
                                vVar.f204034d = aVar.b();
                                vVar.f204038h = "102_1";
                                vVar.f204039i = "private_message";
                                String str3 = (String) map2.get(".msg.brandecsmsg.orginmsgsvrid");
                                if (str3 != null) {
                                    str2 = str3;
                                }
                                vVar.f204040m = str2;
                                vVar.f204042o = String.valueOf(uiVar2.getAdapterPosition() + 1);
                                lf0.g gVarH = new lf0.g().h("content", siVar2.Z(map2));
                                gVarH.p("send_timestamp", i8Var3.getCreateTime() / 1000);
                                gVarH.p("msg_svr_id", i8Var3.P0());
                                vVar.f204044q = gVarH.toString();
                                wVar.f204076d = vVar;
                                aVar.e(wVar);
                            } catch (lf0.f e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemBrandEcsPrivateNoticeMsg", "json error: %s" + e16, null);
                            }
                        }
                        if (nt0.b2.H(i8Var3.V0())) {
                            Intent intent = new Intent();
                            intent.putExtra("Chat_User", i8Var3.V0());
                            intent.putExtra("finish_direct", true);
                            intent.putExtra("from_global_search", true);
                            Map mapC2 = com.tencent.mm.sdk.platformtools.da.c(i8Var3.j(), "msg", null);
                            if (mapC2 != null) {
                                long jU = com.tencent.mm.sdk.platformtools.x8.U((String) mapC2.get(".msg.brandecsmsg.orginmsgid"), -1L);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBrandEcsPrivateNoticeMsg", "goChattingUI msgId:%d", Long.valueOf(jU));
                                intent.putExtra("msg_local_id", jU);
                            }
                            intent.setClass(cVar3.g(), ChattingUI.class);
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(intent);
                            Collections.reverse(arrayList2);
                            ie0.a.d(cVar3, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemBrandEcsPrivateNoticeMsg", "goChattingUI", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            cVar3.W((Intent) arrayList2.get(0));
                            ie0.a.f(cVar3, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBrandEcsPrivateNoticeMsg", "goChattingUI", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        } else {
                            Activity activityG = cVar3.g();
                            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activityG);
                            b4Var.f198353c = cVar3.g().getString(R.string.mds);
                            b4Var.c();
                        }
                        ie0.a.h(siVar2, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBrandEcsPrivateNoticeMsg", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                uiVar.f192804d.setOnLongClickListener(siVar.q(cVar2));
                uiVar.f192804d.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar2.f315255c.a(hx4.w.class))).f186784s1);
                if (map == null) {
                    return;
                }
                com.tencent.mm.ui.chatting.component.j0 j0Var = (com.tencent.mm.ui.chatting.component.j0) ((hx4.h) cVar2.f315255c.a(hx4.h.class));
                if (j0Var.f187560e.contains(Long.valueOf(i8Var2.getMsgId()))) {
                    return;
                }
                j0Var.f187560e.add(Long.valueOf(i8Var2.getMsgId()));
                try {
                    com.tencent.wechat.aff.brand_service.a aVar = com.tencent.wechat.aff.brand_service.a.f202667b;
                    com.tencent.wechat.mm.brand_service.w wVar = new com.tencent.wechat.mm.brand_service.w();
                    com.tencent.wechat.mm.brand_service.v vVar = new com.tencent.wechat.mm.brand_service.v();
                    vVar.f204037g = com.tencent.wechat.mm.brand_service.u.Expose;
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    vVar.f204036f = System.currentTimeMillis();
                    String strV0 = i8Var2.V0();
                    String str2 = "";
                    if (strV0 == null) {
                        strV0 = "";
                    }
                    vVar.f204035e = strV0;
                    vVar.f204034d = aVar.b();
                    vVar.f204038h = "102_1";
                    vVar.f204039i = "private_message";
                    String str3 = (String) map.get(".msg.brandecsmsg.orginmsgsvrid");
                    if (str3 != null) {
                        str2 = str3;
                    }
                    vVar.f204040m = str2;
                    vVar.f204042o = String.valueOf(uiVar.getAdapterPosition() + 1);
                    lf0.g gVarH = new lf0.g().h("content", siVar.Z(map));
                    gVarH.p("send_timestamp", i8Var2.getCreateTime() / 1000);
                    gVarH.p("msg_svr_id", i8Var2.P0());
                    vVar.f204044q = gVarH.toString();
                    wVar.f204076d = vVar;
                    aVar.e(wVar);
                } catch (lf0.f e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemBrandEcsPrivateNoticeMsg", "json error: %s" + e16, null);
                }
            }
        });
        if (mapC != null) {
            String strZ = Z(mapC);
            Activity activityG = cVar.g();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            final String string = activityG.getString(R.string.mdk, nt0.x1.f(i8Var.V0()), strZ);
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.si$$b
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    ui uiVar = (ui) g0Var;
                    TextView textView = uiVar.f192802b;
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    Activity activityG2 = cVar.g();
                    float textSize = uiVar.f192802b.getTextSize();
                    ((w90.e) xVar).getClass();
                    textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activityG2, string, textSize));
                }
            });
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        d(cVar, i8Var, str, tz4.w0.a((ui) g0Var));
    }
}

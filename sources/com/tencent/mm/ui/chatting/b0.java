package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public class b0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f186846d;

    public b0(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        this.f186846d = appAttachNewDownloadUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws PackageManager.NameNotFoundException {
        com.tencent.mm.pluginsdk.model.j2 j2Var;
        lw.h0 h0Var = (lw.h0) bv4.n0.c(lw.h0.class);
        String string = Integer.toString(hashCode());
        final AppAttachNewDownloadUI appAttachNewDownloadUI = this.f186846d;
        ((kw.m) h0Var).aa(string, appAttachNewDownloadUI.F, com.tencent.mm.sdk.platformtools.z2.a(appAttachNewDownloadUI.D), 301L, appAttachNewDownloadUI.X6(), appAttachNewDownloadUI.b5());
        if (appAttachNewDownloadUI.N) {
            com.tencent.mm.pluginsdk.ui.tools.p3 p3Var = appAttachNewDownloadUI.f186491v1;
            boolean z16 = appAttachNewDownloadUI.E1;
            if (p3Var == null) {
                b93.v vVar = appAttachNewDownloadUI.f186483r1;
                vx4.c cVar = appAttachNewDownloadUI.f186485s1;
                AbsHandOffFile absHandOffFile = appAttachNewDownloadUI.f186481q1;
                String str = appAttachNewDownloadUI.F;
                String str2 = appAttachNewDownloadUI.C;
                String str3 = appAttachNewDownloadUI.D;
                String strE = rj.k.e(str2);
                bs.v vVar2 = (bs.v) bv4.n0.c(bs.v.class);
                String str4 = appAttachNewDownloadUI.F;
                ((as.a) vVar2).getClass();
                com.tencent.mm.pluginsdk.ui.tools.o3 o3Var = new com.tencent.mm.pluginsdk.ui.tools.o3(vVar, cVar, absHandOffFile, str, str2, str3, strE, com.tencent.mm.pluginsdk.ui.tools.f.g(str4), 0, false, appAttachNewDownloadUI.f186488u, appAttachNewDownloadUI.f186490v, true, "");
                o3Var.f181367p = z16;
                ((kw.m) ((lw.d0) bv4.n0.c(lw.d0.class))).getClass();
                appAttachNewDownloadUI.f186491v1 = new com.tencent.mm.pluginsdk.ui.tools.w5(appAttachNewDownloadUI, o3Var, appAttachNewDownloadUI);
            }
            com.tencent.mm.pluginsdk.ui.tools.p3 p3Var2 = appAttachNewDownloadUI.f186491v1;
            di5.a aVar = new di5.a() { // from class: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI$$a
                @Override // di5.a
                public final Object invoke() {
                    int i16 = AppAttachNewDownloadUI.S1;
                    appAttachNewDownloadUI.R6();
                    return oh5.f0.f319900a;
                }
            };
            com.tencent.mm.pluginsdk.ui.tools.w5 w5Var = (com.tencent.mm.pluginsdk.ui.tools.w5) p3Var2;
            w5Var.getClass();
            w5Var.f181487d = aVar;
            if (appAttachNewDownloadUI.getIntent().getBooleanExtra("show_jump_chat", false)) {
                com.tencent.mm.pluginsdk.ui.tools.p3 p3Var3 = appAttachNewDownloadUI.f186491v1;
                di5.a aVar2 = new di5.a() { // from class: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI$$b
                    @Override // di5.a
                    public final Object invoke() {
                        int i16 = AppAttachNewDownloadUI.S1;
                        AppAttachNewDownloadUI appAttachNewDownloadUI2 = appAttachNewDownloadUI;
                        appAttachNewDownloadUI2.getClass();
                        Intent intentPutExtra = new Intent(appAttachNewDownloadUI2, (Class<?>) ChattingUI.class).putExtra("msg_local_id", appAttachNewDownloadUI2.f186488u).putExtra("finish_direct", true).putExtra("show_search_chat_content_result", true).putExtra("need_hight_item", true).putExtra("Chat_User", appAttachNewDownloadUI2.f186492w.V0());
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intentPutExtra);
                        Collections.reverse(arrayList);
                        ie0.a.d(appAttachNewDownloadUI2, arrayList.toArray(), "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI", "doGotoChatting", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        appAttachNewDownloadUI2.startActivity((Intent) arrayList.get(0));
                        ie0.a.f(appAttachNewDownloadUI2, "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI", "doGotoChatting", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        return oh5.f0.f319900a;
                    }
                };
                com.tencent.mm.pluginsdk.ui.tools.w5 w5Var2 = (com.tencent.mm.pluginsdk.ui.tools.w5) p3Var3;
                w5Var2.getClass();
                w5Var2.f181488e = aVar2;
            }
            ((com.tencent.mm.pluginsdk.ui.tools.w5) appAttachNewDownloadUI.f186491v1).b();
            if (z16) {
                if (appAttachNewDownloadUI.f186493w1 == null) {
                    appAttachNewDownloadUI.b7();
                }
                if (!yy0.t1.b(appAttachNewDownloadUI.C) && (j2Var = appAttachNewDownloadUI.f186493w1) != null) {
                    ((com.tencent.mm.pluginsdk.ui.otherway.t) j2Var).d(((com.tencent.mm.pluginsdk.ui.tools.w5) appAttachNewDownloadUI.f186491v1).f181489f);
                }
            } else {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = ((com.tencent.mm.pluginsdk.ui.tools.w5) appAttachNewDownloadUI.f186491v1).f181489f;
                if (appAttachNewDownloadUI.H1 != null) {
                    com.tencent.mm.plugin.appbrand.service.m4 m4Var = (com.tencent.mm.plugin.appbrand.service.m4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m4.class);
                    if (m4Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppAttachNewDownloadUI", "enhanceBottomSheet, openMaterialService is null", null);
                    } else {
                        ta1.g gVar = ta1.g.ATTACH;
                        ra1.p pVar = (ra1.p) m4Var;
                        if (!pVar.Ba(gVar)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "tryEnhanceBottomSheet, openMaterialService is not enabled", null);
                        } else if (pVar.Ca(i1Var, appAttachNewDownloadUI.H1)) {
                            ra1.z0 z0Var = appAttachNewDownloadUI.J1;
                            if (z0Var != null) {
                                z0Var.dead();
                            }
                            appAttachNewDownloadUI.J1 = pVar.da(gVar, appAttachNewDownloadUI, i1Var, appAttachNewDownloadUI.H1, null, null);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "tryEnhanceBottomSheet, not need enhance", null);
                        }
                    }
                }
                com.tencent.mm.pluginsdk.model.d2 d2Var = new com.tencent.mm.pluginsdk.model.d2("", appAttachNewDownloadUI.C);
                d2Var.f178981d = appAttachNewDownloadUI.f186488u;
                d2Var.f178982e = appAttachNewDownloadUI.f186490v;
                d2Var.f178980c = appAttachNewDownloadUI.F;
                d2Var.f178984g = 3;
                ((x60.g) ((bs.x) bv4.n0.c(bs.x.class))).ga(d2Var);
            }
            com.tencent.mm.pluginsdk.ui.tools.p3 p3Var4 = appAttachNewDownloadUI.f186491v1;
            final ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            appAttachNewDownloadUI.M6(arrayList, arrayList2);
            if (!arrayList.isEmpty() && !arrayList2.isEmpty()) {
                di5.p pVar2 = new di5.p() { // from class: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI$$h
                    @Override // di5.p
                    public final Object invoke(Object obj, Object obj2) {
                        tw4.g4 g4Var = (tw4.g4) obj2;
                        int i16 = AppAttachNewDownloadUI.S1;
                        int i17 = 0;
                        while (true) {
                            List list = arrayList;
                            if (i17 >= list.size()) {
                                break;
                            }
                            List list2 = arrayList2;
                            if (i17 >= list2.size()) {
                                break;
                            }
                            g4Var.g(((Integer) list2.get(i17)).intValue(), (CharSequence) list.get(i17), R.raw.icons_filled_open);
                            i17++;
                        }
                        return oh5.f0.f319900a;
                    }
                };
                com.tencent.mm.pluginsdk.ui.tools.w5 w5Var3 = (com.tencent.mm.pluginsdk.ui.tools.w5) p3Var4;
                w5Var3.getClass();
                w5Var3.f181491h = pVar2;
                w5Var3.f181492i = new di5.l() { // from class: com.tencent.mm.ui.chatting.AppAttachNewDownloadUI$$i
                    @Override // di5.l
                    public final Object invoke(Object obj) throws Throwable {
                        int i16 = AppAttachNewDownloadUI.S1;
                        AppAttachNewDownloadUI appAttachNewDownloadUI2 = appAttachNewDownloadUI;
                        appAttachNewDownloadUI2.getClass();
                        appAttachNewDownloadUI2.h7(((MenuItem) obj).getItemId());
                        return oh5.f0.f319900a;
                    }
                };
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = ((com.tencent.mm.pluginsdk.ui.tools.w5) appAttachNewDownloadUI.f186491v1).f181489f;
            if (i1Var2 != null) {
                i1Var2.u();
            }
            ((com.tencent.mm.pluginsdk.ui.tools.w5) appAttachNewDownloadUI.f186491v1).f181489f.f198489z = new c0(appAttachNewDownloadUI);
        } else {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            oq4.l.g("favorite");
            arrayList3.add(appAttachNewDownloadUI.getString(R.string.hjg));
            arrayList4.add(22);
            appAttachNewDownloadUI.M6(arrayList3, arrayList4);
            d0 d0Var = new d0(appAttachNewDownloadUI);
            if (arrayList3.size() != 0 || !com.tencent.mm.sdk.platformtools.x8.K0(null)) {
                com.tencent.mm.ui.widget.dialog.i1 i1Var3 = new com.tencent.mm.ui.widget.dialog.i1((Context) appAttachNewDownloadUI, 1, false);
                i1Var3.f198461i = new e0(appAttachNewDownloadUI, null, arrayList3, arrayList4, null);
                i1Var3.f198469q = new f0(appAttachNewDownloadUI, d0Var);
                i1Var3.f198453d = new g0(appAttachNewDownloadUI);
                appAttachNewDownloadUI.K1 = i1Var3;
                i1Var3.u();
            }
        }
        return false;
    }
}

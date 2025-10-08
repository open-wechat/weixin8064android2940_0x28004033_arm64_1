package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.webkit.ValueCallback;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.handoff.model.HandOffFile;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class q4 implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ MiniQBReaderUI f181397a;

    public q4(MiniQBReaderUI miniQBReaderUI) {
        this.f181397a = miniQBReaderUI;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        final q4 q4Var;
        String str = (String) obj;
        MiniQBReaderUI miniQBReaderUI = this.f181397a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "openReadFile, receiveValue = %s %s", str, miniQBReaderUI.toString());
        if ("query for feature_wx_float_window successfully".equals(str)) {
            miniQBReaderUI.f180964u = true;
            xn0.c.d(miniQBReaderUI.f180961r.s(), miniQBReaderUI.f180961r.a(), true, false, miniQBReaderUI, miniQBReaderUI.f180954h, miniQBReaderUI.f180958o, miniQBReaderUI.f180955i, miniQBReaderUI.f180959p, miniQBReaderUI.f180957n, miniQBReaderUI.I, MiniQBReaderUI.M6(miniQBReaderUI, true), miniQBReaderUI.f180957n, miniQBReaderUI.f180967x);
        } else if ("xwebFileReaderReachEnd".equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "xweb file reader reach end", null);
            ly4.b bVar = miniQBReaderUI.f180961r;
            if (bVar != null) {
                bVar.f301419y = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilesFloatBall.FilesPageMultiTaskHelper", "setEnded ended:%b", Boolean.TRUE);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MiniQBReaderUI", "mFloatBallHelper null", null);
            }
        } else if ("xwebFileReaderUserOperated".equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "xweb file reader user operated", null);
            ly4.b bVar2 = miniQBReaderUI.f180961r;
            if (bVar2 != null) {
                s83.c cVar = bVar2.f13431d;
                bVar2.m(bVar2.h(cVar != null ? cVar.getBitmap() : null));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilesFloatBall.FilesPageMultiTaskHelper", "setStart", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MiniQBReaderUI", "mFloatBallHelper null", null);
            }
        } else if ("xwebFileReaderMenuEditClick".equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "xweb file reader menu edit click", null);
            new com.tencent.mm.pluginsdk.ui.u2(miniQBReaderUI, miniQBReaderUI.f180954h, miniQBReaderUI.f180958o, miniQBReaderUI.f180955i, miniQBReaderUI.f180959p, miniQBReaderUI.f180956m).f181562g.A();
            String str2 = miniQBReaderUI.f180956m;
            String str3 = miniQBReaderUI.f180955i;
            ((as.s) ((bs.a0) bv4.n0.c(bs.a0.class))).getClass();
            int i16 = com.tencent.mm.pluginsdk.model.g3.p(miniQBReaderUI) ? 1 : 2;
            String str4 = miniQBReaderUI.f180959p;
            if (str4 == null || str4.isEmpty() || str2 == null || str2.isEmpty() || str3 == null || str3.isEmpty()) {
                gg5.w3.c("WXWebReporter", "reportXFilesAction failed, invalid param");
            } else {
                String str5 = str4 + "," + str2 + "," + str3 + ",6," + i16;
                gg5.w3.f("WXWebReporter", "reportXFilesAction key = 25696, value = " + str5);
                gg5.t0.t(25696, str5);
            }
        } else if ("fileReaderClosed".equals(str)) {
            ly4.b bVar3 = miniQBReaderUI.f180961r;
            if (bVar3 != null && !bVar3.U(1, bVar3.f301419y)) {
                boolean z16 = miniQBReaderUI.f180963t;
                if (z16) {
                    miniQBReaderUI.finish();
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "opCallback isFinishCurPage:%s", Boolean.valueOf(z16));
                    miniQBReaderUI.f180963t = true;
                }
            }
        } else if ("fileReaderMenuClicked".equals(str)) {
            if (miniQBReaderUI.C == null) {
                String strG = f.g(miniQBReaderUI.f180955i);
                ly4.b bVar4 = miniQBReaderUI.f180961r;
                vx4.b bVar5 = miniQBReaderUI.f180960q;
                HandOffFile handOffFile = miniQBReaderUI.f180966w;
                String str6 = miniQBReaderUI.f180955i;
                o3 o3Var = new o3(bVar4, bVar5, handOffFile, str6, miniQBReaderUI.f180954h, miniQBReaderUI.f180958o, miniQBReaderUI.f180956m, f.g(str6), 0, true, miniQBReaderUI.f180951e, miniQBReaderUI.f180952f, true, "");
                o3Var.f181368q = miniQBReaderUI.f180953g;
                bs.a0 a0Var = (bs.a0) bv4.n0.c(bs.a0.class);
                String strG2 = f.g(miniQBReaderUI.f180955i);
                ((as.s) a0Var).getClass();
                String[] strArr = com.tencent.mm.pluginsdk.model.g3.f179013a;
                o3Var.f181366o = com.tencent.mm.sdk.platformtools.x8.K0(strG2) ? false : com.tencent.mm.pluginsdk.model.g3.f179014b.contains(strG2);
                bs.a0 a0Var2 = (bs.a0) bv4.n0.c(bs.a0.class);
                AppCompatActivity context = miniQBReaderUI.getContext();
                ((as.s) a0Var2).getClass();
                com.tencent.mm.pluginsdk.model.g3.p(context);
                miniQBReaderUI.C = new w5(miniQBReaderUI, o3Var, miniQBReaderUI);
                com.tencent.mm.pluginsdk.model.d2 d2Var = new com.tencent.mm.pluginsdk.model.d2(strG, miniQBReaderUI.f180954h);
                miniQBReaderUI.E = d2Var;
                d2Var.f178980c = miniQBReaderUI.f180955i;
                d2Var.f178981d = miniQBReaderUI.f180951e;
                d2Var.f178982e = miniQBReaderUI.f180952f;
                d2Var.f178984g = 4;
                if (((x60.g) ((bs.x) bv4.n0.c(bs.x.class))).da(4)) {
                    miniQBReaderUI.D = ((x60.g) ((bs.x) bv4.n0.c(bs.x.class))).aa(miniQBReaderUI.getContext(), miniQBReaderUI.E);
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(miniQBReaderUI.f180952f) || miniQBReaderUI.f180951e <= 0) {
                    q4Var = this;
                } else {
                    w5 w5Var = miniQBReaderUI.C;
                    q4Var = this;
                    di5.a aVar = new di5.a() { // from class: com.tencent.mm.pluginsdk.ui.tools.q4$$a
                        @Override // di5.a
                        public final Object invoke() {
                            MiniQBReaderUI miniQBReaderUI2;
                            q4 q4Var2 = this.f181398d;
                            q4Var2.getClass();
                            lw.f0 f0Var = (lw.f0) bv4.n0.c(lw.f0.class);
                            lw.k0 k0Var = lw.k0.f301139r;
                            lw.m0 m0Var = lw.m0.f301148f;
                            MiniQBReaderUI miniQBReaderUI3 = q4Var2.f181397a;
                            String str7 = miniQBReaderUI3.f180952f;
                            l73.q qVar = (l73.q) f0Var;
                            qVar.getClass();
                            if (str7 == null || str7.length() == 0) {
                                miniQBReaderUI2 = miniQBReaderUI3;
                            } else {
                                miniQBReaderUI2 = miniQBReaderUI3;
                                qVar.fa(k0Var, m0Var, null, null, 0, 0L, 0L, 0L, str7);
                            }
                            Intent className = new Intent().putExtra("msg_local_id", miniQBReaderUI2.f180951e).putExtra("Chat_User", miniQBReaderUI2.f180952f).putExtra("from_global_search", true).putExtra("need_hight_item", true).setClassName(miniQBReaderUI2, "com.tencent.mm.ui.chatting.ChattingUI");
                            MiniQBReaderUI miniQBReaderUI4 = q4Var2.f181397a;
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(className);
                            Collections.reverse(arrayList);
                            ie0.a.d(miniQBReaderUI4, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/MiniQBReaderUI$6", "lambda$onReceiveValue$0", "()Lkotlin/Unit;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            miniQBReaderUI4.startActivity((Intent) arrayList.get(0));
                            ie0.a.f(miniQBReaderUI4, "com/tencent/mm/pluginsdk/ui/tools/MiniQBReaderUI$6", "lambda$onReceiveValue$0", "()Lkotlin/Unit;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            return oh5.f0.f319900a;
                        }
                    };
                    w5Var.getClass();
                    w5Var.f181488e = aVar;
                }
            } else {
                q4Var = this;
            }
            miniQBReaderUI.C.b();
            com.tencent.mm.pluginsdk.model.j2 j2Var = miniQBReaderUI.D;
            if (j2Var != null) {
                ((com.tencent.mm.pluginsdk.ui.otherway.t) j2Var).d(miniQBReaderUI.C.f181489f);
            } else {
                miniQBReaderUI.N6(new t4(miniQBReaderUI.C.f181489f));
                ((x60.g) ((bs.x) bv4.n0.c(bs.x.class))).ga(miniQBReaderUI.E);
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var = miniQBReaderUI.C.f181489f;
            if (i1Var != null) {
                i1Var.u();
            }
            miniQBReaderUI.C.f181489f.f198489z = new r4(q4Var);
        }
    }
}

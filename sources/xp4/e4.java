package xp4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.ting.widget.MusicView;
import com.tencent.mm.vfs.w6;
import wq4.th4;

/* loaded from: classes7.dex */
public abstract class e4 {
    public static final th4 a(String str, bn4.b bVar) {
        String string;
        String string2;
        jn4.b bVar2;
        String strP;
        jn4.c cVar;
        qn4.d dVar;
        qn4.e eVarK;
        jn4.b bVar3;
        jn4.b bVar4;
        ((ta0.w) ((qa0.q) bv4.n0.c(qa0.q.class))).getClass();
        th4 th4Var = new th4();
        if (bVar == null || (string = bVar.getString(bVar.f437858d + 2)) == null) {
            string = "";
        }
        th4Var.f410757d = string;
        String string3 = null;
        String strA = (bVar == null || (bVar4 = (jn4.b) bVar.getCustom(bVar.f17155e + 48)) == null) ? null : bVar4.A();
        if (strA == null || strA.length() == 0) {
            if (bVar != null) {
                string3 = bVar.getString(bVar.f437858d + 3);
            }
        } else if (bVar == null || (bVar3 = (jn4.b) bVar.getCustom(bVar.f17155e + 48)) == null || (string3 = bVar3.A()) == null) {
            string3 = "";
        }
        th4Var.f410758e = string3;
        th4Var.f410762i = (bVar == null || (dVar = (qn4.d) bVar.getCustom(bVar.f17155e + 30)) == null || (eVarK = dVar.k()) == null || eVarK.m() != 1) ? false : true;
        th4Var.f410763m = true;
        th4Var.f410764n = false;
        th4Var.f410766p = x74.l.g((bVar == null || (cVar = (jn4.c) bVar.getCustom(bVar.f17155e + 47)) == null) ? 0 : cVar.getType());
        if (bVar == null || (string2 = bVar.getString(bVar.f17155e + 45)) == null) {
            string2 = "";
        }
        if (string2.length() == 0) {
            string2 = (bVar == null || (bVar2 = (jn4.b) bVar.getCustom(bVar.f17155e + 48)) == null || (strP = bVar2.p()) == null) ? "" : strP;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingShareViewHelper", "initMusicPieceDialog imagePath: " + str + ", exist: " + w6.k(str) + ", coverUrl: %s", string2);
        th4Var.f410759f = string2;
        if (str == null) {
            str = "";
        }
        th4Var.f410760g = str;
        return th4Var;
    }

    public static final View b(Context context, String str, rn0.q content, com.tencent.mm.pluginsdk.ui.tools.i0 musicPiece) throws Exception {
        String strK;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(musicPiece, "musicPiece");
        MusicView musicView = new MusicView(context);
        ((ta0.w) ((qa0.q) bv4.n0.c(qa0.q.class))).getClass();
        th4 th4Var = new th4();
        th4Var.f410757d = content.m();
        String str2 = musicPiece.f181234h;
        if (str2 == null || str2.length() == 0) {
            strK = content.k();
        } else {
            strK = musicPiece.f181234h;
            if (strK == null) {
                strK = "";
            }
        }
        th4Var.f410758e = strK;
        rn0.p pVar = content.f347407b;
        th4Var.f410762i = pVar != null && pVar.f347394b == 1;
        th4Var.f410763m = false;
        th4Var.f410764n = false;
        th4Var.f410766p = x74.l.g(musicPiece.f181244r);
        String str3 = musicPiece.f181228b;
        if (str3 == null) {
            str3 = "";
        }
        if ((str3.length() == 0) && (str3 = musicPiece.f181232f) == null) {
            str3 = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingShareViewHelper", "initMusicPieceDialog imagePath: " + str + ", exist: " + w6.k(str) + ", coverUrl: %s", str3);
        th4Var.f410759f = str3;
        if (str == null) {
            str = "";
        }
        th4Var.f410760g = str;
        musicView.c(th4Var);
        return musicView;
    }
}

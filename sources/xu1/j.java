package xu1;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sticker.loader.StickerLoadInfo;
import com.tencent.mm.ui.widget.dialog.r1;

/* loaded from: classes10.dex */
public final class j implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ l f427648a;

    public j(l lVar) {
        this.f427648a = lVar;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, pj0.u status) {
        pu4.o task = (pu4.o) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        StickerLoadInfo stickerLoadInfo = task.f330818f;
        String str = stickerLoadInfo.f183210i;
        l lVar = this.f427648a;
        if (kotlin.jvm.internal.o.b(str, lVar.f427651b)) {
            m2.j(lVar.f427653d, "onLoaderFin: " + status + ' ' + lVar.f427654e, null);
            if (lVar.f427654e) {
                return;
            }
            pj0.u uVar = pj0.u.f327774f;
            Context context = lVar.f427650a;
            if (status == uVar) {
                lVar.f427652c.a(false);
                lVar.f427655f.dismiss();
                su1.i.a(context);
                pu4.i.f330806a.f(lVar.f427656g);
                return;
            }
            r1 r1Var = new r1(context);
            int i16 = stickerLoadInfo.f183211m;
            if (i16 == 1 || i16 == 2) {
                r1Var.g(context.getResources().getString(R.string.jk4));
                r1Var.m(R.string.y3);
                r1Var.j(context.getString(R.string.sg));
                r1Var.l(new f(lVar));
                r1Var.i(new g(lVar));
            } else if (i16 == 4) {
                r1Var.g(context.getResources().getString(R.string.jk6));
                r1Var.m(R.string.x1);
                r1Var.l(new h(lVar));
            } else if (i16 == 5) {
                r1Var.g(context.getResources().getString(R.string.jk5));
                r1Var.m(R.string.x1);
                r1Var.l(new i(lVar));
            }
            r1Var.o();
        }
    }
}

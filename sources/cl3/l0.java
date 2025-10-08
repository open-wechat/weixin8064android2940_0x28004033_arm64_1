package cl3;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final /* synthetic */ class l0 extends kotlin.jvm.internal.m implements di5.l {
    public l0(Object obj) {
        super(1, obj, RepairerFileListUI.class, "observeState", "observeState(Lcom/tencent/mm/plugin/repairer/ui/uic/RepairerFileState;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pl3.v1 p06 = (pl3.v1) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        RepairerFileListUI repairerFileListUI = (RepairerFileListUI) this.receiver;
        int i16 = RepairerFileListUI.g;
        repairerFileListUI.getClass();
        ft4.d dVar = p06.f233567d;
        if (dVar != null && (dVar instanceof pl3.h1)) {
            repairerFileListUI.setMMTitle(p06.f328321e);
            hl.u1 u1VarM6 = repairerFileListUI.M6();
            if (u1VarM6.f262986b == null) {
                u1VarM6.f262986b = (TextView) u1VarM6.f262985a.findViewById(R.id.f41576rq4);
            }
            u1VarM6.f262986b.setText("\u6587\u4ef6\u5939\u8def\u5f84\uff1a" + p06.f328322f);
        }
        ft4.d dVar2 = p06.f233567d;
        if (dVar2 != null && (dVar2 instanceof pl3.j1)) {
            pl3.j1 j1Var = (pl3.j1) dVar2;
            com.tencent.mm.vfs.x1 x1Var = j1Var.f328241b.f328229d;
            if (x1Var.f199922f) {
                r6 r6Var = new r6(p06.f328322f, x1Var.f199918b);
                Intent intent = new Intent((Context) repairerFileListUI, (Class<?>) RepairerFileListUI.class);
                intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, j1Var.f328241b.f328229d.f199918b);
                intent.putExtra("dirPath", r6Var.o());
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(repairerFileListUI, arrayList.toArray(), "com/tencent/mm/plugin/repairer/ui/RepairerFileListUI", "observeState", "(Lcom/tencent/mm/plugin/repairer/ui/uic/RepairerFileState;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                repairerFileListUI.startActivity((Intent) arrayList.get(0));
                ie0.a.f(repairerFileListUI, "com/tencent/mm/plugin/repairer/ui/RepairerFileListUI", "observeState", "(Lcom/tencent/mm/plugin/repairer/ui/uic/RepairerFileState;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
        ft4.d dVar3 = p06.f233567d;
        if (dVar3 != null && (dVar3 instanceof pl3.l1)) {
            pl3.l1 l1Var = (pl3.l1) dVar3;
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) repairerFileListUI.getContext(), 0, false);
            r6 r6Var2 = new r6(p06.f328322f, l1Var.f328251b.f328229d.f199918b);
            i1Var.f198461i = new h0(repairerFileListUI, r6Var2);
            i1Var.f198469q = new i0(repairerFileListUI, r6Var2, l1Var, p06);
            i1Var.u();
        }
        return oh5.f0.f319900a;
    }
}

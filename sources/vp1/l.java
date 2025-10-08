package vp1;

import com.tencent.mm.plugin.component.editor.EditorUI;
import com.tencent.mm.plugin.component.editor.m1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import rg0.j1;

/* loaded from: classes10.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f385326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f385327e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f385328f;

    public l(n nVar, int i16, String str) {
        this.f385328f = nVar;
        this.f385326d = i16;
        this.f385327e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f385328f;
        boolean z16 = nVar.f385344q;
        int i16 = this.f385326d;
        if (z16 || i16 == -50006) {
            o oVar = nVar.f385339i;
            qp1.i iVar = nVar.f385340m;
            m1 m1Var = (m1) oVar;
            m1Var.getClass();
            qp1.m mVar = (qp1.m) iVar;
            m2.j("MicroMsg.EditorActivityUI", "compressNoteVideo onImportFinish", null);
            String str = this.f385327e;
            if (!x8.K0(str) && w6.k(str) && mVar != null) {
                mVar.f338732s = str;
                d dVarQ = d.q();
                EditorUI editorUI = m1Var.f91174a;
                dVarQ.r(mVar, editorUI.f91082n.c(), true, true, false, true, false);
                editorUI.c7(true, 100L);
                editorUI.b7(1, 0L);
            }
        } else {
            o oVar2 = nVar.f385339i;
            qp1.i iVar2 = nVar.f385340m;
            EditorUI editorUI2 = ((m1) oVar2).f91174a;
            if (i16 == -50002 || i16 == -50008) {
                editorUI2.X6();
            }
        }
        if (nVar.f385344q || i16 != -50006) {
            j1.e().k(new k(this), 80L);
        }
    }
}

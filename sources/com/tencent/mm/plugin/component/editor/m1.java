package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes10.dex */
public class m1 implements vp1.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91174a;

    public m1(EditorUI editorUI) {
        this.f91174a = editorUI;
    }

    public void a(String str, qp1.i iVar) {
        x1 x1VarM;
        qp1.m mVar = (qp1.m) iVar;
        m2.j("MicroMsg.EditorActivityUI", "compressNoteVideo onExportFinish", null);
        if (x8.K0(str) || !w6.k(str) || mVar == null) {
            m2.j("MicroMsg.EditorActivityUI", "file not exist or user canceled", null);
        } else {
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            mVar.f338715r = str;
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            long j16 = 0;
            if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                j16 = x1VarM.f199919c;
            }
            mVar.f338712o = j16;
        }
        EditorUI editorUI = this.f91174a;
        editorUI.B.remove(mVar.f338697a);
        Runnable runnable = editorUI.F;
        if (runnable != null) {
            runnable.run();
            editorUI.F = null;
        }
    }
}

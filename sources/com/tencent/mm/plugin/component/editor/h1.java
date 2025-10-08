package com.tencent.mm.plugin.component.editor;

import android.app.ProgressDialog;
import java.io.IOException;
import wq4.zk0;

/* loaded from: classes13.dex */
public class h1 implements e {

    /* renamed from: a */
    public final /* synthetic */ EditorUI f91145a;

    public h1(EditorUI editorUI) {
        this.f91145a = editorUI;
    }

    @Override // com.tencent.mm.plugin.component.editor.e
    public void a(c cVar, b bVar) throws IOException {
        zk0 zk0Var;
        String str;
        b bVar2 = b.SUCC;
        EditorUI editorUI = this.f91145a;
        if (bVar == bVar2) {
            editorUI.f91086r.post(new f1(this, cVar));
        }
        if (cVar != null && (zk0Var = cVar.f91112a) != null && (str = zk0Var.G1) != null && str.equals("WeNoteHtmlFile")) {
            int i16 = EditorUI.K;
            editorUI.R6();
        }
        if (bVar == b.ERR) {
            editorUI.L6();
            ProgressDialog progressDialog = editorUI.f91094z;
            if (progressDialog != null) {
                progressDialog.dismiss();
                editorUI.f91094z = null;
            }
            if (cVar.f91121j) {
                editorUI.f91086r.post(new g1(this));
            }
        }
    }
}

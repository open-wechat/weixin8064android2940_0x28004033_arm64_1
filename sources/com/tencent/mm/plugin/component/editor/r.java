package com.tencent.mm.plugin.component.editor;

/* loaded from: classes7.dex */
public class r implements e {

    /* renamed from: a */
    public final /* synthetic */ EditorFileUI f91206a;

    public r(EditorFileUI editorFileUI) {
        this.f91206a = editorFileUI;
    }

    @Override // com.tencent.mm.plugin.component.editor.e
    public void a(c cVar, b bVar) {
        EditorFileUI editorFileUI = this.f91206a;
        if (editorFileUI.f91049t.T.equals(cVar.f91113b)) {
            if (bVar == b.SUCC) {
                editorFileUI.f91048s.post(new o(this));
                return;
            }
            if (bVar == b.OUT_OF_DATE) {
                editorFileUI.f91048s.post(new p(this));
                return;
            }
            if (bVar == b.ERR) {
                editorFileUI.f91048s.post(new q(this));
                return;
            }
            editorFileUI.getClass();
            editorFileUI.f91048s.post(new i(editorFileUI, (int) ((cVar.f91118g / Math.max(1L, cVar.f91117f)) * 100.0f), cVar.f91118g, cVar.f91117f));
        }
    }
}

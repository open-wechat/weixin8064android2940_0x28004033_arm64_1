package tl4;

import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.plugin.wenote.ui.nativenote.q0;

/* loaded from: classes13.dex */
public class h implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f365649d;

    public h(d dVar) {
        this.f365649d = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar = this.f365649d;
        sl4.a aVar = dVar.f365598b;
        if (aVar == null) {
            return null;
        }
        ((NoteEditorUI) aVar).h7();
        NoteEditorUI noteEditorUI = (NoteEditorUI) dVar.f365598b;
        noteEditorUI.K.post(new q0(noteEditorUI));
        return null;
    }
}

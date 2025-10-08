package hk3;

import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import di5.l;
import e80.i1;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.e16;
import wq4.qe0;

/* loaded from: classes13.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StickerEditorContainer f262434d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f262435e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e16 f262436f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(StickerEditorContainer stickerEditorContainer, i1 i1Var, e16 e16Var) {
        super(0);
        this.f262434d = stickerEditorContainer;
        this.f262435e = i1Var;
        this.f262436f = e16Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = StickerEditorContainer.f147120h;
        this.f262434d.l(false);
        l lVar = this.f262435e.f219672a;
        if (lVar != null) {
            qe0 editorItemRestoreData = this.f262436f.f397844h;
            o.f(editorItemRestoreData, "editorItemRestoreData");
            lVar.invoke(editorItemRestoreData);
        }
        return f0.f319900a;
    }
}

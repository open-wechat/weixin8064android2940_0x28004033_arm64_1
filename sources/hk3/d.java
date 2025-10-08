package hk3;

import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import di5.l;
import e80.i1;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StickerEditorContainer f262437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f262438e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(StickerEditorContainer stickerEditorContainer, i1 i1Var) {
        super(1);
        this.f262437d = stickerEditorContainer;
        this.f262438e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f262437d.f(this.f262438e);
        return f0.f319900a;
    }
}

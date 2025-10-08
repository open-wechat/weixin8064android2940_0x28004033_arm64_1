package ev1;

import com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView;

/* loaded from: classes7.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorStickerView f224173d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(EditorStickerView editorStickerView) {
        super(0);
        this.f224173d = editorStickerView;
    }

    @Override // di5.a
    public Object invoke() {
        o9.i iVar = this.f224173d.f93135r;
        if (iVar != null) {
            iVar.dismiss();
        }
        return oh5.f0.f319900a;
    }
}

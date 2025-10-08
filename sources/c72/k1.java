package c72;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import wq4.qe0;

/* loaded from: classes13.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f20087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ us4.n f20088e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(p1 p1Var, us4.n nVar) {
        super(3);
        this.f20087d = p1Var;
        this.f20088e = nVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        Bitmap bitmap = (Bitmap) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        qe0 restoreData = (qe0) obj3;
        kotlin.jvm.internal.o.g(restoreData, "restoreData");
        p1 p1Var = this.f20087d;
        p1Var.f20129a.e4("dropBitmap", bitmap, zBooleanValue, restoreData, true);
        e80.a1 a1Var = p1Var.f20132d;
        if (a1Var != null) {
            ((StickerEditorContainer) a1Var).d();
        }
        p1Var.f20132d = null;
        this.f20088e.a(Boolean.TRUE);
        return oh5.f0.f319900a;
    }
}

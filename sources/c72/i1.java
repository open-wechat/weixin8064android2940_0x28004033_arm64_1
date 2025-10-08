package c72;

import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import wq4.qe0;

/* loaded from: classes13.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f20077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ us4.n f20078e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(p1 p1Var, us4.n nVar) {
        super(1);
        this.f20077d = p1Var;
        this.f20078e = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qe0 restoreData = (qe0) obj;
        kotlin.jvm.internal.o.g(restoreData, "restoreData");
        p1 p1Var = this.f20077d;
        com.tencent.mm.sdk.platformtools.m2.e(p1Var.f20130b, "dropBitmap operation cancel", null);
        e80.a1 a1Var = p1Var.f20132d;
        if (a1Var != null) {
            ((StickerEditorContainer) a1Var).d();
        }
        p1Var.f20132d = null;
        this.f20078e.a(Boolean.FALSE);
        return oh5.f0.f319900a;
    }
}

package c72;

import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import wq4.qe0;

/* loaded from: classes13.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f20083d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ us4.n f20084e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(p1 p1Var, us4.n nVar) {
        super(2);
        this.f20083d = p1Var;
        this.f20084e = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        qe0 restoreData = (qe0) obj2;
        kotlin.jvm.internal.o.g(restoreData, "restoreData");
        p1 p1Var = this.f20083d;
        com.tencent.mm.sdk.platformtools.m2.e(p1Var.f20130b, "dropBitmap onError: " + ((Exception) obj) + ",restoreData:" + restoreData.hashCode(), null);
        e80.a1 a1Var = p1Var.f20132d;
        if (a1Var != null) {
            ((StickerEditorContainer) a1Var).d();
        }
        p1Var.f20132d = null;
        this.f20084e.a(Boolean.FALSE);
        return oh5.f0.f319900a;
    }
}

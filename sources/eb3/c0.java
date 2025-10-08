package eb3;

import com.tencent.mm.plugin.mv.ui.free.MusicMvFreeMakerPreviewUI;
import com.tencent.mm.ui.widget.dialog.r3;
import oh5.f0;

/* loaded from: classes9.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f220074d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMvFreeMakerPreviewUI f220075e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(r3 r3Var, MusicMvFreeMakerPreviewUI musicMvFreeMakerPreviewUI) {
        super(1);
        this.f220074d = r3Var;
        this.f220075e = musicMvFreeMakerPreviewUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        ah0.v.V(new b0(this.f220074d, this.f220075e));
        return f0.f319900a;
    }
}

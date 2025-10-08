package fl3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerImageLoaderDemoUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerImageLoaderDemoUI f231427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f231428e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(RepairerImageLoaderDemoUI repairerImageLoaderDemoUI, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f231427d = repairerImageLoaderDemoUI;
        this.f231428e = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m2(this.f231427d, this.f231428e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m2 m2Var = (m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        hl.y1 y1Var = (hl.y1) ((oh5.n) this.f231427d.f).getValue();
        if (y1Var.f263061b == null) {
            y1Var.f263061b = (ImageView) y1Var.f263060a.findViewById(R.id.rvt);
        }
        y1Var.f263061b.setImageBitmap(this.f231428e);
        return oh5.f0.f319900a;
    }
}

package gt1;

import android.content.Context;
import android.view.GestureDetector;
import android.view.View;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import oh5.f0;

/* loaded from: classes7.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f255732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f255733e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, s sVar) {
        super(1);
        this.f255732d = str;
        this.f255733e = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        if (view instanceof MagicSclViewContainer) {
            MagicSclViewContainer magicSclViewContainer = (MagicSclViewContainer) view;
            Context context = magicSclViewContainer.getContext();
            s sVar = this.f255733e;
            String str = this.f255732d;
            magicSclViewContainer.getOnTouchListeners().put(str, new p(new GestureDetector(context, new q(sVar, str))));
        }
        return f0.f319900a;
    }
}

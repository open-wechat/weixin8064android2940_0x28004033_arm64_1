package nk0;

import android.view.ViewGroup;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import org.json.JSONException;
import pk0.f0;

/* loaded from: classes8.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f312489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f312490e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f312491f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, int i16, int i17) {
        super(0);
        this.f312489d = xVar;
        this.f312490e = i16;
        this.f312491f = i17;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        x xVar = this.f312489d;
        MagicSclViewContainer magicSclViewContainer = xVar.f312505l;
        ViewGroup.LayoutParams layoutParams = magicSclViewContainer != null ? magicSclViewContainer.getLayoutParams() : null;
        int i16 = xVar.f312499f;
        int i17 = this.f312491f;
        int i18 = this.f312490e;
        boolean z16 = ((i18 == i16 || i18 == 0) && (i17 == xVar.f312500g || i17 == 0)) ? false : true;
        if (i18 > 0 && i18 != i16) {
            xVar.f312499f = i18;
            if (layoutParams != null) {
                layoutParams.width = dk0.b.b(Integer.valueOf(i18));
            }
        }
        if (i17 > 0 && i17 != xVar.f312500g) {
            xVar.f312500g = i17;
            if (layoutParams != null) {
                layoutParams.height = dk0.b.b(Integer.valueOf(i17));
            }
        }
        if (z16) {
            f0 f0Var = xVar.f312496c;
            if (f0Var != null) {
                f0Var.h(xVar);
            }
            di5.a aVar = xVar.f312502i;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        MagicSclViewContainer magicSclViewContainer2 = xVar.f312505l;
        if (magicSclViewContainer2 != null) {
            magicSclViewContainer2.setLayoutParams(layoutParams);
        }
        return oh5.f0.f319900a;
    }
}

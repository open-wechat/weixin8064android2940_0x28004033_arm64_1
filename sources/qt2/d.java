package qt2;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class d implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f339778d;

    public d(a aVar, Context context) {
        this.f339778d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        e75.e eVar = (e75.e) obj;
        Context context = this.f339778d;
        eVar.f219579g = context.getResources().getDimensionPixelSize(R.dimen.f36475bv);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36488c7);
        eVar.f219580h = -dimensionPixelSize;
        eVar.f219581i = dimensionPixelSize;
        context.getResources().getDimensionPixelSize(R.dimen.f36489c8);
        return null;
    }
}

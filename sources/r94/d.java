package r94;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.topstory.ui.home.y1;
import com.tencent.mm.ui.component.UIComponent;
import d05.z;
import java.util.List;
import kotlin.jvm.internal.o;
import o94.y;
import oh5.g;
import oh5.h;

/* loaded from: classes9.dex */
public final class d extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public a f343653d;

    /* renamed from: e, reason: collision with root package name */
    public final g f343654e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f343654e = h.a(new c(this));
    }

    public final a B3(boolean z16) {
        a aVar = new a(null, 1, null);
        AppCompatActivity activity = getActivity();
        o.g(activity, "activity");
        List<y> list = ((com.tencent.mm.plugin.topstory.ui.home.d) z.f207384a.a(activity).a(com.tencent.mm.plugin.topstory.ui.home.d.class)).f164968e;
        if (list != null) {
            for (y yVar : list) {
                b bVar = new b();
                bVar.f343646a = yVar.f317461b;
                Activity context = getContext();
                o.g(context, "context");
                z zVar = z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                y1 y1Var = (y1) zVar.a((AppCompatActivity) context).a(y1.class);
                int i16 = yVar.f317461b;
                int i17 = y1Var.f165134f;
                bVar.f343651f = i17 != -1 && i17 == i16;
                bVar.f343650e = yVar.f317466g;
                bVar.f343649d = yVar.f317470k;
                if (z16) {
                    Activity context2 = getContext();
                    o.g(context2, "context");
                    if (!(context2 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    c1 c1VarA = zVar.a((AppCompatActivity) context2).a(y1.class);
                    o.f(c1VarA, "get(...)");
                    y1 y1Var2 = (y1) c1VarA;
                    Integer num = y1Var2.f165137i;
                    int i18 = yVar.f317461b;
                    if (num != null && num.intValue() == i18) {
                        bVar.f343647b = y1Var2.f165135g;
                        bVar.f343648c = y1Var2.f165136h;
                    }
                } else {
                    bVar.f343647b = yVar.f317468i;
                    bVar.f343648c = yVar.f317469j;
                }
                aVar.f343645a.add(bVar);
            }
        }
        return aVar;
    }
}

package to2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.component.UIComponent;
import java.util.concurrent.ConcurrentHashMap;
import pp2.k8;
import pp2.k9;

/* loaded from: classes2.dex */
public final class z0 extends UIComponent implements k8 {

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f366424d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f366425e;

    /* renamed from: f, reason: collision with root package name */
    public final h42.d f366426f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f366424d = new ConcurrentHashMap();
        this.f366425e = new ConcurrentHashMap();
        x0 x0Var = new x0(this);
        this.f366426f = x0Var;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Object objA = zVar.a((AppCompatActivity) context).a(jz.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        h42.c cVarO0 = k9.O0((k9) objA, 0, 1, null);
        if (cVarO0 != null) {
            cVarO0.a(x0Var);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        h42.d dVar = this.f366426f;
        if (dVar != null) {
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            Object objA = zVar.a((AppCompatActivity) context).a(jz.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            h42.c cVarO0 = k9.O0((k9) objA, 0, 1, null);
            if (cVarO0 != null) {
                cVarO0.d(dVar);
            }
        }
    }
}

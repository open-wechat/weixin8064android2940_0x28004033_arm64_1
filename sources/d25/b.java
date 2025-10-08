package d25;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import d05.a0;
import java.util.ArrayList;
import java.util.List;
import jo1.l;
import k43.i;
import k43.j;
import k43.u;
import k43.y;
import k43.z;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import l43.g;
import l43.m;
import q43.e;

/* loaded from: classes3.dex */
public final class b extends j {

    /* renamed from: f, reason: collision with root package name */
    public static List f207644f;

    /* renamed from: g, reason: collision with root package name */
    public static l f207645g;

    static {
        new a(null);
        f207644f = new ArrayList();
        f207645g = new l();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // k43.j
    public void M3() {
        m2.j("LegoBaseUI", "Importing implementation: " + u.class.getSimpleName() + " for interface: " + i.class.getSimpleName(), null);
        if (!i.class.isAssignableFrom(u.class)) {
            throw new IllegalArgumentException((u.class.getSimpleName() + " does not implement " + i.class.getSimpleName()).toString());
        }
        J3(R.id.f40735ss1, u.class);
        a0.b(u.class, i.class);
        N3(this, R.id.l3x, i0.a(y.class));
        L3(this, i0.a(z.class));
        m2.j("LegoBaseUI", "Importing implementation: " + c.class.getSimpleName() + " for interface: " + o43.b.class.getSimpleName(), null);
        if (!o43.b.class.isAssignableFrom(c.class)) {
            throw new IllegalArgumentException((c.class.getSimpleName() + " does not implement " + o43.b.class.getSimpleName()).toString());
        }
        K3(c.class);
        a0.b(c.class, o43.b.class);
        m2.j("LegoBaseUI", "Importing implementation: " + g.class.getSimpleName() + " for interface: " + m.class.getSimpleName(), null);
        if (!m.class.isAssignableFrom(g.class)) {
            throw new IllegalArgumentException((g.class.getSimpleName() + " does not implement " + m.class.getSimpleName()).toString());
        }
        K3(g.class);
        a0.b(g.class, m.class);
        m2.j("LegoBaseUI", "Importing implementation: " + x15.m.class.getSimpleName() + " for interface: " + e.class.getSimpleName(), null);
        if (!e.class.isAssignableFrom(x15.m.class)) {
            throw new IllegalArgumentException((x15.m.class.getSimpleName() + " does not implement " + e.class.getSimpleName()).toString());
        }
        K3(x15.m.class);
        a0.b(x15.m.class, e.class);
        m2.j("LegoBaseUI", "Importing implementation: " + x15.i.class.getSimpleName() + " for interface: " + q43.d.class.getSimpleName(), null);
        if (!q43.d.class.isAssignableFrom(x15.i.class)) {
            throw new IllegalArgumentException((x15.i.class.getSimpleName() + " does not implement " + q43.d.class.getSimpleName()).toString());
        }
        K3(x15.i.class);
        a0.b(x15.i.class, q43.d.class);
        m2.j("LegoBaseUI", "Importing implementation: " + y15.b.class.getSimpleName() + " for interface: " + d53.b.class.getSimpleName(), null);
        if (d53.b.class.isAssignableFrom(y15.b.class)) {
            K3(y15.b.class);
            a0.b(y15.b.class, d53.b.class);
        } else {
            throw new IllegalArgumentException((y15.b.class.getSimpleName() + " does not implement " + d53.b.class.getSimpleName()).toString());
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.e__;
    }
}

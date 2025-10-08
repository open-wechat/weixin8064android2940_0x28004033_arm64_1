package bd2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedList;
import v52.r2;

/* loaded from: classes3.dex */
public final class v extends UIComponent {

    /* renamed from: d */
    public final String f14520d;

    /* renamed from: e */
    public boolean f14521e;

    /* renamed from: f */
    public q f14522f;

    /* renamed from: g */
    public r2 f14523g;

    /* renamed from: h */
    public final LinkedList f14524h;

    /* renamed from: i */
    public u f14525i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f14520d = "Finder.FinderLiveSideBarUIC";
        this.f14524h = new LinkedList();
        this.f14525i = new u(this, 0);
    }

    public final void B3(boolean z16) {
        m2.j(this.f14520d, "set inSideBarStatus:" + z16, null);
        this.f14521e = z16;
    }
}

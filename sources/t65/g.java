package t65;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.d1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.item.FloatLayerItem;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes3.dex */
public final class g extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f361852d;

    /* renamed from: e, reason: collision with root package name */
    public q2 f361853e;

    /* renamed from: f, reason: collision with root package name */
    public q2 f361854f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f361855g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f361852d = oh5.h.a(new a(activity));
        this.f361855g = oh5.h.a(new b(activity));
    }

    public final FloatLayerItem B3() {
        Object value = ((oh5.n) this.f361852d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FloatLayerItem) value;
    }

    public final void C3(String imagePath, String keyword) {
        kotlin.jvm.internal.o.g(imagePath, "imagePath");
        kotlin.jvm.internal.o.g(keyword, "keyword");
        m2.j("MicroMsg.ImageGalleryFloatLayerUIC", "showFloatLayer >> imagePath: " + imagePath + ", keyword: " + keyword, null);
        if (keyword.length() > 0) {
            q2 q2Var = this.f361853e;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            q2 q2Var2 = this.f361854f;
            if (q2Var2 != null) {
                o2.a(q2Var2, null, 1, null);
            }
            if (B3().getVisibility() == 0) {
                B3().setVisibility(8);
            }
            this.f361854f = kotlinx.coroutines.l.d(d1.a(this), null, null, new f(this, imagePath, keyword, null), 3, null);
        }
    }
}

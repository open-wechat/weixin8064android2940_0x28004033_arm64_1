package u45;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public boolean f369899d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f369899d = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f369899d) {
            m2.j("MicroMsg.NotifyFirstOnResumeUIC", "first onResume() called send broadcast", null);
            getActivity().sendBroadcast(new Intent("com.tencent.mm.Intent.ACTION_ACT_ON_RESUME"));
        }
        this.f369899d = false;
    }
}

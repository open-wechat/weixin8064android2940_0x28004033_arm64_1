package rt2;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.xa;

/* loaded from: classes10.dex */
public final class g extends c implements b1 {

    /* renamed from: f, reason: collision with root package name */
    public final String f349436f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f349437g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f349438h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f349436f = "MicroMsg.AlbumConfirmButtonUIC";
        this.f349438h = oh5.h.a(new f(activity));
    }

    @Override // rt2.b1
    public TextView P1() {
        TextView textView = (TextView) ((oh5.n) this.f349438h).getValue();
        kotlin.jvm.internal.o.f(textView, "<get-btnConfirm>(...)");
        return textView;
    }

    @Override // rt2.b1
    public void n(String btnString, di5.a aVar, xa style) {
        kotlin.jvm.internal.o.g(btnString, "btnString");
        kotlin.jvm.internal.o.g(style, "style");
        super.n(btnString, aVar, style);
        this.f349437g = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.makeActionBarOperationAreaToCenter();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
    }
}

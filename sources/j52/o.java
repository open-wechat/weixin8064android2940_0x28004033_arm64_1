package j52;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class o extends UIComponent {

    /* renamed from: d */
    public MMSwitchBtn f277134d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        View viewFindViewById = contentView.findViewById(R.id.g9b);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) viewFindViewById;
        this.f277134d = mMSwitchBtn;
        mMSwitchBtn.setCheck(md2.k4.f304092a.R0());
        MMSwitchBtn mMSwitchBtn2 = this.f277134d;
        if (mMSwitchBtn2 != null) {
            mMSwitchBtn2.setSwitchListener(n.f277119a);
        } else {
            kotlin.jvm.internal.o.o("switchBtn");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}

package fn;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.sj;

/* loaded from: classes.dex */
public final class d extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f231903d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f231903d = oh5.h.a(new c(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.f44538dz4;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.hideActionbarLine();
            mMActivity.setActionbarColor(getColor(R.color.f35332c));
            mMActivity.setBackBtn(new a(this));
            mMActivity.setMMTitle("");
        }
        oh5.g gVar = this.f231903d;
        hl.i iVar = (hl.i) ((oh5.n) gVar).getValue();
        if (iVar.f262666b == null) {
            iVar.f262666b = (Button) iVar.f262665a.findViewById(R.id.khs);
        }
        Button button = iVar.f262666b;
        kotlin.jvm.internal.o.f(button, "getOkBtn(...)");
        sj.b(button);
        hl.i iVar2 = (hl.i) ((oh5.n) gVar).getValue();
        if (iVar2.f262667c == null) {
            iVar2.f262667c = (TextView) iVar2.f262665a.findViewById(R.id.odi);
        }
        TextView textView = iVar2.f262667c;
        kotlin.jvm.internal.o.f(textView, "getTitleView(...)");
        sj.b(textView);
        hl.i iVar3 = (hl.i) ((oh5.n) gVar).getValue();
        if (iVar3.f262666b == null) {
            iVar3.f262666b = (Button) iVar3.f262665a.findViewById(R.id.khs);
        }
        iVar3.f262666b.setOnClickListener(new b(this));
    }
}

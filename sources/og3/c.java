package og3;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.profile.ui.widget.SayHiItemView;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import r53.i3;
import rg0.j1;

/* loaded from: classes13.dex */
public final class c extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final g f319480d;

    /* renamed from: e, reason: collision with root package name */
    public final g f319481e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f319480d = h.a(new a(this));
        this.f319481e = h.a(new b(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        SayHiItemView sayHiItemView;
        int size;
        super.onActivityResult(i16, i17, intent);
        if (i16 != 104 || (sayHiItemView = (SayHiItemView) ((n) this.f319480d).getValue()) == null) {
            return;
        }
        g gVar = this.f319481e;
        if (((String) ((n) gVar).getValue()) == null) {
            return;
        }
        AppCompatActivity activity = getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity == null) {
            return;
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n((String) ((n) gVar).getValue(), true);
        com.tencent.mm.plugin.profile.j1 j1Var = com.tencent.mm.plugin.profile.j1.f144791a;
        int i18 = 0;
        if (d3VarN != null && (size = j1Var.d(d3VarN.h1()).size()) > 0) {
            i18 = size;
        }
        if (i18 <= 0) {
            sayHiItemView.setContent(null);
            return;
        }
        String string = mMActivity.getString(R.string.o2s, Integer.valueOf(i18));
        o.f(string, "getString(...)");
        sayHiItemView.setContent(string);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SayHiItemView sayHiItemView;
        g gVar = this.f319480d;
        if (((SayHiItemView) ((n) gVar).getValue()) == null || (sayHiItemView = (SayHiItemView) ((n) gVar).getValue()) == null) {
            return;
        }
        sayHiItemView.setVisibility(8);
    }
}

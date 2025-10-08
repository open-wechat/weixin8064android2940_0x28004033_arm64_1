package ob3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f317661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Preference f317662e;

    public c(AppCompatActivity appCompatActivity, Preference preference) {
        this.f317661d = appCompatActivity;
        this.f317662e = preference;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mvvmbase/uic/FloatPreferenceUIC$makeSureFloatViewExist$2$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppCompatActivity appCompatActivity = this.f317661d;
        MMPreference mMPreference = appCompatActivity instanceof MMPreference ? (MMPreference) appCompatActivity : null;
        r preferenceScreen = mMPreference != null ? mMPreference.getPreferenceScreen() : null;
        h0 h0Var = preferenceScreen instanceof h0 ? (h0) preferenceScreen : null;
        MMPreference mMPreference2 = appCompatActivity instanceof MMPreference ? (MMPreference) appCompatActivity : null;
        if (mMPreference2 != null) {
            mMPreference2.dispatchClick(h0Var, this.f317662e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mvvmbase/uic/FloatPreferenceUIC$makeSureFloatViewExist$2$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

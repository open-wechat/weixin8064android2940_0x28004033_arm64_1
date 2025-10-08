package ob3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.base.preference.ButtonPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.q;

/* loaded from: classes9.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f317665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity appCompatActivity) {
        super(0);
        this.f317665d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = new ArrayList();
        AppCompatActivity appCompatActivity = this.f317665d;
        MMPreference mMPreference = appCompatActivity instanceof MMPreference ? (MMPreference) appCompatActivity : null;
        r preferenceScreen = mMPreference != null ? mMPreference.getPreferenceScreen() : null;
        if (preferenceScreen != null) {
            Iterator it = ((ArrayList) ((h0) preferenceScreen).j()).iterator();
            while (it.hasNext()) {
                Preference preference = (Preference) it.next();
                if (preference instanceof ButtonPreference) {
                    arrayList.add(new WeakReference(preference));
                }
            }
        }
        return arrayList;
    }
}

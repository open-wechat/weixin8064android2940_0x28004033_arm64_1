package ob3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f317668d;

    public h(j jVar) {
        this.f317668d = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f317668d;
        ArrayList arrayList = jVar.f317678n;
        arrayList.clear();
        AppCompatActivity activity = jVar.getActivity();
        MMPreference mMPreference = activity instanceof MMPreference ? (MMPreference) activity : null;
        r preferenceScreen = mMPreference != null ? mMPreference.getPreferenceScreen() : null;
        if (preferenceScreen != null) {
            Iterator it = ((List) ((oh5.n) jVar.f317677m).getValue()).iterator();
            while (it.hasNext()) {
                Preference preference = (Preference) ((WeakReference) it.next()).get();
                if (preference != null) {
                    if (((h0) preferenceScreen).q(preference.f186190q)) {
                        arrayList.add(new WeakReference(preference));
                    }
                }
            }
        }
        jVar.J3();
    }
}

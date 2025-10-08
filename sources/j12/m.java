package j12;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.MMPreference;
import d05.u;
import d05.z;
import m00.g0;
import pp2.k9;

/* loaded from: classes9.dex */
public final class m implements d05.a {

    /* renamed from: a */
    public final /* synthetic */ t f276013a;

    public m(t tVar) {
        this.f276013a = tVar;
    }

    @Override // d05.a
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // d05.a
    public void onActivityPostDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if ((activity instanceof MMFinderUI) || (activity instanceof MMPreference)) {
            String str = (String) this.f276013a.f276034n.remove(Integer.valueOf(activity.hashCode()));
            if (str == null) {
                str = "";
            }
            m2.j("Finder.AccountManager", "onActivityPostDestroyed, activity=" + activity + ", selfFinderUsername=" + str, null);
        }
    }

    @Override // d05.a
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if ((activity instanceof MMFinderUI) || (activity instanceof MMPreference)) {
            String stringExtra = activity.getIntent().getStringExtra("KEY_FINDER_USERNAME_SELF");
            if (stringExtra == null) {
                stringExtra = "";
            }
            boolean booleanExtra = activity.getIntent().getBooleanExtra("KEY_CAN_USE_SELF_CLUB_USERNAME", false);
            int i16 = 1;
            if (!(stringExtra.length() > 0)) {
                if (booleanExtra) {
                    stringExtra = ((t) u.f207372a.e(g0.class).a(t.class)).A3();
                    i16 = 2;
                } else {
                    stringExtra = k12.b.f285577e.m0();
                    i16 = 3;
                }
            }
            z zVar = z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            jz jzVar = (jz) ((k9) zVar.a((AppCompatActivity) activity).c(k9.class));
            kotlin.jvm.internal.o.g(stringExtra, "<set-?>");
            jzVar.D = stringExtra;
            this.f276013a.f276034n.put(Integer.valueOf(activity.hashCode()), stringExtra);
            m2.j("Finder.AccountManager", "onActivityPreCreated, case=" + i16 + ", activity=" + activity + ", selfFinderUsername=" + stringExtra, null);
        }
    }

    @Override // d05.a
    public void onActivityPreDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
    }
}

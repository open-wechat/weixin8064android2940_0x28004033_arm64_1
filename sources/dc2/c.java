package dc2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import cc2.p8;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.w2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import kotlin.jvm.internal.o;
import org.json.JSONException;

/* loaded from: classes.dex */
public abstract class c extends e {

    /* renamed from: g */
    public final String f209951g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p8 helper, int i16) {
        super(helper, i16);
        o.g(helper, "helper");
        this.f209951g = "MoreActionCustomItem";
    }

    public static /* synthetic */ void p(c cVar, w2 w2Var, Integer num, int i16, Object obj) throws JSONException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addButton");
        }
        if ((i16 & 2) != 0) {
            num = null;
        }
        cVar.o(w2Var, num);
    }

    @Override // dc2.e
    public boolean l() {
        return k();
    }

    public final void o(w2 bottomSheet, Integer num) throws JSONException {
        o.g(bottomSheet, "bottomSheet");
        if (!l()) {
            String str = "add item " + getClass().getName() + " failed as it is not enabled";
            int i16 = uk.b.f373543a;
            m2.j(this.f209951g, str, null);
            return;
        }
        q(this.f209953a, bottomSheet, num);
        xc2.e eVar = xc2.e.f422337a;
        eVar.j(g(), false);
        Integer numR = r();
        if (numR != null) {
            int iIntValue = numR.intValue();
            Context context = bottomSheet.f125216f.getContext();
            AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
            if (appCompatActivity == null) {
                return;
            }
            xc2.e.l(eVar, appCompatActivity, g(), bottomSheet.f125216f.findViewById(iIntValue), null, null, 24, null);
        }
    }

    public abstract void q(p8 p8Var, w2 w2Var, Integer num);

    public Integer r() {
        return null;
    }

    public final void s(String itemName, View root, MMSwitchBtn mMSwitchBtn) {
        o.g(itemName, "itemName");
        o.g(root, "root");
        o.g(mMSwitchBtn, "switch");
        mMSwitchBtn.setContentDescription(mMSwitchBtn.f197967x ? a3.f181960a.getString(R.string.efy, itemName) : a3.f181960a.getString(R.string.efx, itemName));
    }
}

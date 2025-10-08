package sz2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class t2 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f359979d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f359980e;

    /* renamed from: f, reason: collision with root package name */
    public final String f359981f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f359982g;

    /* renamed from: h, reason: collision with root package name */
    public int f359983h;

    /* renamed from: i, reason: collision with root package name */
    public int f359984i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f359985m;

    /* renamed from: n, reason: collision with root package name */
    public c4 f359986n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f359979d = oh5.h.a(new s2(this));
        this.f359980e = new ArrayList();
        this.f359981f = tf1.a.a() + '_' + kc.c();
    }

    public final String I3() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bottom_panel_omit_cnt", this.f359983h);
        jSONObject.put("if_extend_panel", this.f359982g ? 1 : 0);
        jSONObject.put("half_panel_omit_cnt", this.f359984i);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new p2(this));
    }
}

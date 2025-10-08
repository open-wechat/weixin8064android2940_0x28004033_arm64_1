package ob3;

import android.database.DataSetObserver;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.g0;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public class j extends a {

    /* renamed from: d, reason: collision with root package name */
    public final Rect f317671d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f317672e;

    /* renamed from: f, reason: collision with root package name */
    public final g0 f317673f;

    /* renamed from: g, reason: collision with root package name */
    public final DataSetObserver f317674g;

    /* renamed from: h, reason: collision with root package name */
    public final AbsListView.OnScrollListener f317675h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f317676i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f317677m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f317678n;

    /* renamed from: o, reason: collision with root package name */
    public final WeakHashMap f317679o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f317671d = new Rect();
        this.f317672e = oh5.h.a(new i(this, activity));
        this.f317673f = new f(this);
        this.f317674g = new b(this);
        this.f317675h = new g(this);
        this.f317676i = oh5.h.a(new d(this, activity));
        this.f317677m = oh5.h.a(new e(activity));
        this.f317678n = new ArrayList();
        this.f317679o = new WeakHashMap();
    }

    public final ViewGroup I3() {
        Object value = ((oh5.n) this.f317672e).getValue();
        o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J3() {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ob3.j.J3():void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        MMPreference mMPreference = activity instanceof MMPreference ? (MMPreference) activity : null;
        if (mMPreference != null) {
            mMPreference.addOnScrollListener(this.f317675h);
            r preferenceScreen = mMPreference.getPreferenceScreen();
            h0 h0Var = preferenceScreen instanceof h0 ? (h0) preferenceScreen : null;
            if (h0Var != null) {
                h0Var.a(this.f317673f);
                h0Var.registerDataSetObserver(this.f317674g);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        I3().post(new h(this));
    }
}

package w22;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.topic.fragment.FinderTopicTabFragment;
import com.tencent.mm.plugin.finder.activity.topic.fragment.FinderTopicTabParentFragment;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.ui.MMActivity;
import d05.z;
import kotlin.jvm.internal.o;
import wq4.vr2;
import y22.n;
import z12.g;

/* loaded from: classes2.dex */
public final class b extends g {

    /* renamed from: f, reason: collision with root package name */
    public final vr2 f388637f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(vr2 vr2Var, AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f388637f = vr2Var;
    }

    @Override // z12.g
    public void f() {
        c52.b bVar = c52.b.f19625a;
        AppCompatActivity appCompatActivity = this.f441035d;
        vr2 vr2Var = this.f388637f;
        c52.b.d(bVar, appCompatActivity, 0L, 0L, 10013, vr2Var != null ? vr2Var.getLong(1) : 0L, false, null, 100, null);
    }

    @Override // z12.g
    public boolean m() {
        vr2 vr2Var = this.f388637f;
        String string = vr2Var != null ? vr2Var.getString(0) : null;
        if (!(string == null || string.length() == 0)) {
            if (!(w().length() == 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // z12.g
    public void p() {
        r7 r7Var = r7.f97042a;
        AppCompatActivity appCompatActivity = this.f441035d;
        o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) appCompatActivity;
        vr2 vr2Var = this.f388637f;
        r7.K(r7Var, mMActivity, vr2Var != null ? vr2Var.getString(0) : null, 1, vr2Var != null ? vr2Var.getInteger(2) : 0L, w(), x(), null, 9, "", null, null, null, 3584, null);
    }

    @Override // z12.g
    public void r() {
        r7 r7Var = r7.f97042a;
        AppCompatActivity appCompatActivity = this.f441035d;
        o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) appCompatActivity;
        vr2 vr2Var = this.f388637f;
        r7.L(r7Var, mMActivity, vr2Var != null ? vr2Var.getString(0) : null, 1, vr2Var != null ? vr2Var.getInteger(2) : 0L, w(), x(), null, 9, "", null, null, null, 3584, null);
    }

    @Override // z12.g
    public boolean t() {
        return true;
    }

    public final String w() {
        String string;
        FinderTopicTabFragment finderTopicTabFragment;
        vr2 vr2Var = this.f388637f;
        String string2 = vr2Var != null ? vr2Var.getString(18) : null;
        if (string2 == null || string2.length() == 0) {
            AppCompatActivity activity = this.f441035d;
            o.g(activity, "activity");
            Fragment fragment = ((n) z.f207384a.a(activity).a(n.class)).f96341z;
            if (fragment instanceof FinderTopicTabFragment) {
                string = ((FinderTopicTabFragment) fragment).e0();
            } else if (!(fragment instanceof FinderTopicTabParentFragment) || (finderTopicTabFragment = ((FinderTopicTabParentFragment) fragment).C) == null || (string = finderTopicTabFragment.e0()) == null) {
                return "";
            }
        } else if (vr2Var == null || (string = vr2Var.getString(18)) == null) {
            return "";
        }
        return string;
    }

    public final String x() throws Resources.NotFoundException {
        Resources resources = this.f441035d.getResources();
        Object[] objArr = new Object[1];
        objArr[0] = w2.h(this.f388637f != null ? r3.getInteger(2) : 0);
        String string = resources.getString(R.string.f8n, objArr);
        o.f(string, "getString(...)");
        return string;
    }
}

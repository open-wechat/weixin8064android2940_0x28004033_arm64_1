package p22;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.activity.poi.fragment.FinderPoiTabFragment;
import com.tencent.mm.plugin.finder.activity.poi.fragment.FinderPoiTabParentFragment;
import com.tencent.mm.plugin.finder.activity.poi.uic.m1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import d05.z;
import kotlin.jvm.internal.o;
import wq4.kw5;
import wq4.zg2;

/* loaded from: classes2.dex */
public final class h extends z12.g {

    /* renamed from: f, reason: collision with root package name */
    public final zg2 f323766f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(zg2 zg2Var, AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f323766f = zg2Var;
    }

    @Override // z12.g
    public void s() {
        kw5 kw5Var = new kw5();
        AppCompatActivity appCompatActivity = this.f441035d;
        Intent intent = appCompatActivity.getIntent();
        byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("key_location") : null;
        if (byteArrayExtra == null) {
            kw5Var = null;
        } else {
            try {
                kw5Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (this.f441036e == null) {
            i1 i1Var = new i1((Context) appCompatActivity, 1, false);
            this.f441036e = i1Var;
            i1Var.f198461i = new d(this, kw5Var);
            i1Var.f198469q = new e(this, kw5Var);
            i1Var.p(new f(this));
            i1 i1Var2 = this.f441036e;
            if (i1Var2 != null) {
                i1Var2.f198455e = new g(this);
            }
        }
        i1 i1Var3 = this.f441036e;
        if (i1Var3 != null) {
            i1Var3.u();
        }
    }

    public final String w() {
        FinderPoiTabFragment finderPoiTabFragment;
        String strE0;
        AppCompatActivity activity = this.f441035d;
        o.g(activity, "activity");
        Fragment fragment = ((m1) z.f207384a.a(activity).a(m1.class)).M;
        return fragment instanceof FinderPoiTabFragment ? ((FinderPoiTabFragment) fragment).e0() : (!(fragment instanceof FinderPoiTabParentFragment) || (finderPoiTabFragment = ((FinderPoiTabParentFragment) fragment).E) == null || (strE0 = finderPoiTabFragment.e0()) == null) ? "" : strE0;
    }
}

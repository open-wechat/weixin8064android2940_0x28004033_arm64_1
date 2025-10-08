package k35;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.chatting.t3;
import d35.d1;
import d90.v0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import us4.i;

/* loaded from: classes.dex */
public final class f extends d1 {

    /* renamed from: p, reason: collision with root package name */
    public int f286084p;

    /* renamed from: q, reason: collision with root package name */
    public int f286085q;

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f286086r;

    /* renamed from: s, reason: collision with root package name */
    public long f286087s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f286087s = -1L;
    }

    @Override // d35.d1
    public void J3(boolean z16) {
        super.J3(z16);
        LifecycleScope lifecycleScopeB3 = B3();
        if (lifecycleScopeB3 != null) {
            i.d(lifecycleScopeB3, null, new d(this, null), 1, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (intent == null || i16 != 1000001001) {
            return;
        }
        boolean z16 = false;
        int intExtra = intent.getIntExtra("select_record_msg_num", 0);
        this.f286084p = intExtra;
        this.f286085q = intExtra;
        this.f286086r = intent.getStringArrayListExtra("key_selected_record_msg_list");
        if (this.f286084p == 0) {
            zs4.b.g(new e(this));
            return;
        }
        this.f286087s = intent.getLongExtra("select_record_min_msg_id", -1L);
        v0 v0Var = (v0) n0.c(v0.class);
        int i18 = this.f286084p;
        ((a15.e) v0Var).getClass();
        int iG = t3.g();
        if (1 <= iG && iG < i18) {
            z16 = true;
        }
        if (z16) {
            this.f286085q = t3.g();
        }
        zs4.b.g(new e(this));
    }

    @Override // d35.d1, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        super.onCreate(bundle);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new b(this));
    }

    @Override // d35.d1, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        super.onDestroy();
        if (((v0) n0.c(v0.class)) != null) {
            t3.a();
        }
    }
}

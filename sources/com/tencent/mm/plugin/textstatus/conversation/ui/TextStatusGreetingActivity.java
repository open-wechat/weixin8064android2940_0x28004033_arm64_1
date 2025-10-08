package com.tencent.mm.plugin.textstatus.conversation.ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.i2;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import d54.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/conversation/ui/TextStatusGreetingActivity;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class TextStatusGreetingActivity extends MMActivity {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f163306f = 0;

    /* renamed from: e, reason: collision with root package name */
    public Fragment f163307e;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45551cz1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.f49112jw0);
        setBackBtn(new b(this));
        if (this.f163307e == null) {
            this.f163307e = new TextStatusGreetingFragment();
        }
        Fragment fragment = this.f163307e;
        if (fragment != null) {
            i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            o.f(i2VarBeginTransaction, "beginTransaction(...)");
            i2VarBeginTransaction.k(R.id.gd9, fragment, null);
            i2VarBeginTransaction.f();
        }
    }
}

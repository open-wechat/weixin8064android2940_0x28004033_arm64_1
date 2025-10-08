package com.tencent.mm.plugin.emoji.ui;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public abstract class EmojiBaseActivity extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public r f92316e;

    /* renamed from: f, reason: collision with root package name */
    public s f92317f;

    public abstract void K6(Message message);

    public abstract void L6(Message message);

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f92316e = new r(this, ee5.b.a("EmojiBaseActivity_handlerThread"));
        this.f92317f = new s(this, getMainLooper());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        r rVar = this.f92316e;
        if (rVar != null && rVar.getLooper() != null) {
            this.f92316e.getSerial().f220771b.g();
        }
        this.f92316e = null;
        this.f92317f = null;
    }
}

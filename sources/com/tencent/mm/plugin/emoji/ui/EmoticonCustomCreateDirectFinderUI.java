package com.tencent.mm.plugin.emoji.ui;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMBaseActivity;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/EmoticonCustomCreateDirectFinderUI;", "Lcom/tencent/mm/ui/MMBaseActivity;", "<init>", "()V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmoticonCustomCreateDirectFinderUI extends MMBaseActivity {

    /* renamed from: f */
    public long f92456f;

    /* renamed from: g */
    public String f92457g = "";

    /* renamed from: h */
    public final kotlinx.coroutines.x0 f92458h = kotlinx.coroutines.y0.b();

    /* renamed from: i */
    public com.tencent.mm.ui.widget.dialog.c4 f92459i;

    /* renamed from: m */
    public Context f92460m;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f92456f = getIntent().getLongExtra("feedId", 0L);
        String stringExtra = getIntent().getStringExtra("nonceId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f92457g = stringExtra;
        this.f92460m = this;
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(this);
        b4Var.f198357g = 2;
        b4Var.f198353c = getString(R.string.ldg);
        com.tencent.mm.ui.widget.dialog.c4 c4VarC = b4Var.c();
        kotlin.jvm.internal.o.f(c4VarC, "show(...)");
        this.f92459i = c4VarC;
        kotlinx.coroutines.l.d(this.f92458h, null, null, new i3(this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        kotlinx.coroutines.y0.e(this.f92458h, null, 1, null);
    }
}

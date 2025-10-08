package com.tencent.mm.ui.component;

import android.os.Bundle;
import d05.a0;
import d05.h;
import d05.i;
import d05.j;
import d05.k;
import d05.l;
import d05.m;
import java.util.Set;
import kotlin.Metadata;
import ph5.z;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/ui/component/Sample$SampleActivity", "Lcom/tencent/mm/ui/component/UIComponentActivity;", "<init>", "()V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class Sample$SampleActivity extends UIComponentActivity {
    @Override // com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        a0.b(j.class, h.class);
        return z.y0(new Class[]{j.class, k.class, m.class, l.class});
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        a0.b(k.class, i.class);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onResume();
    }
}

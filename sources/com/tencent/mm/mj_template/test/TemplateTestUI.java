package com.tencent.mm.mj_template.test;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import bt0.a;
import bt0.c;
import bt0.f;
import bt0.i;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.l;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/mj_template/test/TemplateTestUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class TemplateTestUI extends MMActivity {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f66249f = 0;

    /* renamed from: e, reason: collision with root package name */
    public final g f66250e = h.a(new a(this));

    public final TextView K6() {
        Object value = ((n) this.f66250e).getValue();
        o.f(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dhm;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (intent == null) {
            return;
        }
        h2 h2Var = h2.f293122d;
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("CropImage_OutputPath_List");
            if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
                return;
            }
            K6().append("select local image from gallery\n\n");
            for (String str : stringArrayListExtra) {
                K6().append(str + '\n');
            }
            l.d(h2Var, null, null, new f(new yr0.f(stringArrayListExtra), this, null), 3, null);
            return;
        }
        ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("CropImage_OutputPath_List");
        if (stringArrayListExtra2 == null || stringArrayListExtra2.isEmpty()) {
            return;
        }
        K6().append("select local image from gallery\n\n");
        for (String str2 : stringArrayListExtra2) {
            K6().append(str2 + '\n');
        }
        Object objV = n0.V(stringArrayListExtra2);
        o.f(objV, "first(...)");
        l.d(h2Var, null, null, new c(new xr0.h((String) objV, null, xr0.f.f427209e), this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        findViewById(R.id.r0s).setOnClickListener(bt0.g.f17763d);
        findViewById(R.id.q4r).setOnClickListener(new bt0.h(this));
        findViewById(R.id.r0x).setOnClickListener(new i(this));
    }
}

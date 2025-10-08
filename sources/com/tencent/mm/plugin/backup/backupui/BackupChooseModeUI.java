package com.tencent.mm.plugin.backup.backupui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.widget.dialog.o3;
import jg1.i;
import jg1.j;
import jg1.k;
import jg1.l;
import jg1.m;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/backup/backupui/BackupChooseModeUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "jg1/i", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class BackupChooseModeUI extends BaseMvvmActivity {

    /* renamed from: e, reason: collision with root package name */
    public static final i f87057e = new i(null);

    public final void L6(String str, String str2) {
        if (str != null) {
            o3 o3Var = new o3(getContext(), 2, 0);
            o3Var.w(getResources().getString(R.string.f46425vi));
            o3Var.F = new m(o3Var);
            boolean z16 = true;
            o3Var.v(1);
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.a4d, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.oqf)).setText(str);
            TextView textView = (TextView) viewInflate.findViewById(R.id.oqd);
            if (str2 != null && str2.length() != 0) {
                z16 = false;
            }
            if (z16) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(str2);
            }
            o3Var.j(viewInflate);
            o3Var.A();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44263j5;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        setBackBtn(new j(this));
        ((LinearLayout) findViewById(R.id.abb)).setOnClickListener(new k(this));
        ((LinearLayout) findViewById(R.id.aba)).setOnClickListener(new l(this));
        if (j1.b().m()) {
            return;
        }
        finish();
    }
}

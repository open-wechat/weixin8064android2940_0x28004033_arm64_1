package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import ko1.b0;
import ko1.l;
import ko1.t;
import ko1.x;
import ko1.y;
import kotlin.Metadata;
import p55.d;
import rg0.a2;
import tw4.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
@a2
@a(1)
@d(0)
/* loaded from: classes.dex */
public final class CleanAllMessagesUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public CancellationSignal f90265e;

    /* renamed from: f, reason: collision with root package name */
    public i1 f90266f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44723yp;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new l(this));
        setMMTitle("");
        setActionbarColor(getColor(R.color.aaw));
        hideActionbarLine();
        View viewFindViewById = findViewById(R.id.r0z);
        View viewFindViewById2 = findViewById(R.id.qzg);
        View viewFindViewById3 = findViewById(R.id.l68);
        TextView textView = (TextView) findViewById(R.id.qze);
        TextView textView2 = (TextView) findViewById(R.id.qzf);
        TextView textView3 = (TextView) findViewById(R.id.mbo);
        TextView textView4 = (TextView) findViewById(R.id.d2_);
        TextView textView5 = (TextView) findViewById(R.id.dsg);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oj.p0(((TextView) findViewById(R.id.o3c)).getPaint());
        oj.p0(textView.getPaint());
        oj.p0(textView3.getPaint());
        b0 b0Var = new b0(this, textView2, viewFindViewById, viewFindViewById2, viewFindViewById3, textView3, textView5);
        View viewFindViewById4 = findViewById(R.id.b5i);
        ((TextView) findViewById(R.id.jbv)).setOnClickListener(new t(this, viewFindViewById, viewFindViewById2, viewFindViewById3, textView2, viewFindViewById4, b0Var));
        viewFindViewById4.setOnClickListener(new x(this, textView, textView2, viewFindViewById4));
        textView4.setOnClickListener(new y(this));
    }
}

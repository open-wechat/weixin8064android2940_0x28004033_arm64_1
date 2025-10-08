package jk4;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class r0 extends q0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // jk4.q0
    public int I3() {
        return R.layout.bjb;
    }

    @Override // jk4.q0, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        String stringExtra = getIntent().getStringExtra("ftsQuery");
        if (stringExtra == null || wk5.n0.K(stringExtra)) {
            return;
        }
        TextView textView = (TextView) findViewById(R.id.gzd);
        if (textView != null) {
            textView.setText(stringExtra);
            oj.p0(textView.getPaint());
        }
        View viewFindViewById = findViewById(R.id.gyn);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/uic/HalfScreenFTSActionBarUICForMore", "onCreateAfter", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/HalfScreenFTSActionBarUICForMore", "onCreateAfter", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}

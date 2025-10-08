package jk4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public class q0 extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public int I3() {
        return R.layout.bja;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.owo);
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            View viewInflate = LayoutInflater.from(getActivity()).inflate(I3(), (ViewGroup) null);
            frameLayout.addView(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R.id.gya);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new p0(this));
            }
            TextView textView = (TextView) viewInflate.findViewById(R.id.gzd);
            if (textView != null) {
                textView.setText(getString(R.string.hku));
                oj.p0(textView.getPaint());
            }
        }
    }
}

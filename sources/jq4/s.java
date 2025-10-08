package jq4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.button.WeButton;

/* loaded from: classes.dex */
public final class s extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("*/*");
        intent.addCategory("android.intent.category.OPENABLE");
        try {
            m2.j("MicroMsg.SystemFileSelectorUIC", "openFileManager", null);
            getActivity().startActivityForResult(intent, 14);
        } catch (Exception e16) {
            m2.n("MicroMsg.SystemFileSelectorUIC", e16, "goToSystemFileSelector", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        TextView textView = (TextView) getActivity().findViewById(R.id.qxm);
        if (textView != null) {
            oj.p0(textView.getPaint());
        }
        WeButton weButton = (WeButton) getActivity().findViewById(R.id.hr0);
        if (weButton != null) {
            weButton.setOnClickListener(new r(this));
        }
    }
}

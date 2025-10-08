package wf5;

import android.view.View;
import android.widget.Toast;
import com.tencent.xweb.debug.FragmentInfo;
import gg5.b1;

/* loaded from: classes6.dex */
public class g implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ FragmentInfo f391793d;

    public g(FragmentInfo fragmentInfo) {
        this.f391793d = fragmentInfo;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        FragmentInfo fragmentInfo = this.f391793d;
        b1.b(fragmentInfo.getContext(), "xweb_debug_info", fragmentInfo.f204237e.getText().toString());
        Toast.makeText(fragmentInfo.getContext(), "\u5df2\u590d\u5236\u5230\u526a\u8d34\u677f", 0).show();
        return true;
    }
}

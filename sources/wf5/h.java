package wf5;

import android.view.View;
import android.widget.Toast;
import com.tencent.xweb.debug.FragmentLog;
import gg5.b1;

/* loaded from: classes6.dex */
public class h implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ FragmentLog f391795d;

    public h(FragmentLog fragmentLog) {
        this.f391795d = fragmentLog;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        FragmentLog fragmentLog = this.f391795d;
        b1.b(fragmentLog.getContext(), "xweb_debug_info", fragmentLog.f204238d.getText().toString());
        Toast.makeText(fragmentLog.getContext(), "\u5df2\u590d\u5236\u5230\u526a\u8d34\u677f", 0).show();
        return true;
    }
}

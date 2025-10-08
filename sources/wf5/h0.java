package wf5;

import android.view.View;
import android.widget.Toast;
import gg5.b1;

/* loaded from: classes6.dex */
public class h0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f391796d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f391797e;

    public h0(y yVar, String str) {
        this.f391797e = yVar;
        this.f391796d = str;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        y yVar = this.f391797e;
        b1.b(yVar.getContext(), "xweb_debug_info", this.f391796d);
        Toast.makeText(yVar.getContext(), "\u5df2\u590d\u5236\u5230\u526a\u8d34\u677f", 0).show();
        return true;
    }
}

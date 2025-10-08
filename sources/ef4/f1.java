package ef4;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class f1 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f220968d;

    public f1(View.OnClickListener onClickListener) {
        this.f220968d = onClickListener;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinEncashView", "click enter", null);
            this.f220968d.onClick(null);
        }
        return true;
    }
}

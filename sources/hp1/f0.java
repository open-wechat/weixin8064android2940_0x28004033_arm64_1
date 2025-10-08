package hp1;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.collect.ui.CollectCreateQRCodeNewUI;

/* loaded from: classes7.dex */
public class f0 implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ View.OnClickListener f263918d;

    /* renamed from: e */
    public final /* synthetic */ CollectCreateQRCodeNewUI f263919e;

    public f0(CollectCreateQRCodeNewUI collectCreateQRCodeNewUI, View.OnClickListener onClickListener) {
        this.f263919e = collectCreateQRCodeNewUI;
        this.f263918d = onClickListener;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66 && this.f263919e.f90964i.isShown()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollectCreateQRCodeNewUI", "click enter", null);
            this.f263918d.onClick(null);
        }
        return true;
    }
}

package y45;

import android.widget.PopupWindow;
import com.tencent.mm.ui.widget.BasePopupWindow;

/* loaded from: classes3.dex */
public final class j implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BasePopupWindow f429860d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f429861e;

    public j(BasePopupWindow basePopupWindow, di5.a aVar) {
        this.f429860d = basePopupWindow;
        this.f429861e = aVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f429860d.f197857a, "onDismissCallback", null);
        this.f429861e.invoke();
    }
}

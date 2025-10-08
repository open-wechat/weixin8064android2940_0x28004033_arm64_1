package tw4;

import android.content.Context;
import android.widget.ListView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class y3 extends ListView {

    /* renamed from: d, reason: collision with root package name */
    public boolean f367877d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f367878e;

    public y3(Context context, boolean z16, w3 w3Var) {
        super(context, null, R.attr.f35073e8);
        this.f367878e = z16;
        setCacheColorHint(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f367878e || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f367878e || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f367878e || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f367878e && this.f367877d) || super.isInTouchMode();
    }
}

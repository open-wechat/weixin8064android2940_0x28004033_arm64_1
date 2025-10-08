package vj;

import android.content.Context;
import android.widget.FrameLayout;

/* loaded from: classes13.dex */
public abstract class s extends FrameLayout {

    /* renamed from: d */
    public b8 f383296d;

    public s(Context context) {
        super(context);
        this.f383296d = new r(this);
    }

    public b8 getSelectedFeatureListener() {
        return this.f383296d;
    }

    public abstract void setActionBarCallback(m6 m6Var);

    public abstract void setActionBarVisible(boolean z16);

    public abstract void setAutoShowFooterAndBar(boolean z16);

    public abstract void setFooterVisible(boolean z16);

    public void setSelectedFeatureListener(b8 b8Var) {
        this.f383296d = b8Var;
    }
}

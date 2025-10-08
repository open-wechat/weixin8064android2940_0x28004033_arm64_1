package a94;

import android.content.Context;
import com.tencent.mm.plugin.ting.ui.TingPostLiteAppTransparentUI;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class a extends f03.d {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f1798a;

    public a(TingPostLiteAppTransparentUI tingPostLiteAppTransparentUI, WeakReference weakReference) {
        this.f1798a = weakReference;
    }

    @Override // f03.d
    public Context a() {
        return (Context) this.f1798a.get();
    }
}

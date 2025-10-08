package hp1;

import android.widget.LinearLayout;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import wq4.c60;
import wq4.v35;

/* loaded from: classes10.dex */
public class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinearLayout f264132d;

    /* renamed from: e */
    public final /* synthetic */ boolean f264133e;

    /* renamed from: f */
    public final /* synthetic */ v35 f264134f;

    /* renamed from: g */
    public final /* synthetic */ c60 f264135g;

    /* renamed from: h */
    public final /* synthetic */ int f264136h;

    /* renamed from: i */
    public final /* synthetic */ CollectMainUI f264137i;

    public y0(CollectMainUI collectMainUI, LinearLayout linearLayout, boolean z16, v35 v35Var, c60 c60Var, int i16) {
        this.f264137i = collectMainUI;
        this.f264132d = linearLayout;
        this.f264133e = z16;
        this.f264134f = v35Var;
        this.f264135g = c60Var;
        this.f264136h = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.x3.i(new x0(this), this.f264136h);
    }
}

package kk4;

import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f291057d;

    /* renamed from: e */
    public final /* synthetic */ int f291058e;

    /* renamed from: f */
    public final /* synthetic */ int f291059f;

    /* renamed from: g */
    public final /* synthetic */ n f291060g;

    public j(n nVar, String str, int i16, int i17) {
        this.f291060g = nVar;
        this.f291057d = str;
        this.f291058e = i16;
        this.f291059f = i17;
    }

    @Override // java.lang.Runnable
    public void run() throws NumberFormatException {
        GameWebViewUI gameWebViewUI = this.f291060g.f291074e.f291080b;
        String str = this.f291057d;
        int i16 = this.f291058e;
        int i17 = this.f291059f;
        gameWebViewUI.getClass();
        gameWebViewUI.M8(null, str, i16, i17, new HashMap());
    }
}

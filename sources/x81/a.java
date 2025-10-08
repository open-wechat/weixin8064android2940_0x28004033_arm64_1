package x81;

import android.widget.LinearLayout;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f421447d;

    public a(b bVar) {
        this.f421447d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.AppBrandKeyBoardComponentView", "clear all views runnable", null);
        b bVar = this.f421447d;
        ba baVar = bVar.f421452g;
        if (baVar != null) {
            baVar.h();
        }
        LinearLayout linearLayout = bVar.f421450e;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
    }
}

package ps2;

import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class f implements at4.a {

    /* renamed from: d */
    public final /* synthetic */ m f330535d;

    public f(m mVar) {
        this.f330535d = mVar;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        os2.a state = (os2.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        os2.b bVar = (os2.b) state.a(os2.b.class);
        m mVar = this.f330535d;
        if (bVar != null) {
            mVar.K3().addJavascriptInterface(mVar.I3(), "ftsJSApi");
            ((FrameLayout) ((oh5.n) mVar.f330550i).getValue()).addView(mVar.K3(), new FrameLayout.LayoutParams(-1, -1));
            AppCompatActivity context = mVar.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            c1 c1VarA = d05.z.f207384a.a(context).a(ns2.g.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            mVar.K3().setBackgroundColor(mVar.getResources().getColor(((ns2.g) c1VarA).O3() ? R.color.aii : R.color.rh));
            mVar.K3().loadUrl(state.f322119e);
            m2.j("MicroMsg.FTS.FTSHotSearchUIC", "load url " + state.f322119e, null);
            mVar.K3().setVisibility(4);
            mVar.K3().O0(new e(mVar));
        }
        os2.e eVar = (os2.e) state.a(os2.e.class);
        if (eVar != null) {
            if (eVar.f322122b) {
                ((FrameLayout) ((oh5.n) mVar.f330550i).getValue()).setVisibility(0);
            } else {
                ((FrameLayout) ((oh5.n) mVar.f330550i).getValue()).setVisibility(8);
            }
        }
    }
}

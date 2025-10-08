package cz4;

import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class t2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ v2 f207243d;

    public t2(v2 v2Var) {
        this.f207243d = v2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        z65.o0 o0Var = (z65.o0) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiTabViewUIC", "queryState: " + o0Var, null);
        if (o0Var == z65.o0.f442206f) {
            v2 v2Var = this.f207243d;
            ProgressBar progressBar = v2Var.f207261m;
            if (progressBar != null && progressBar.getVisibility() == 0) {
                ProgressBar progressBar2 = v2Var.f207261m;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(8);
                }
                AppCompatActivity activity = v2Var.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                int iE3 = ((z) d05.z.f207384a.a(activity).a(z.class)).E3();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiTabViewUIC", "observeQueryState >> " + iE3 + ", " + v2Var.f207268t, null);
                int i16 = iE3 - v2Var.f207268t;
                if (v2Var.f207264p == 1 || i16 <= 0) {
                    WeImageView weImageView = v2Var.f207263o;
                    if (weImageView != null) {
                        weImageView.setVisibility(0);
                    }
                    TextView textView = v2Var.f207262n;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    v2 v2Var2 = this.f207243d;
                    v2Var2.f207267s = d05.e.launch$default(v2Var2, null, null, new q2(v2Var2, null), 3, null);
                    return;
                }
                TextView textView2 = v2Var.f207262n;
                if (textView2 != null) {
                    textView2.setText("+" + i16);
                }
                TextView textView3 = v2Var.f207262n;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
                WeImageView weImageView2 = v2Var.f207263o;
                if (weImageView2 != null) {
                    weImageView2.setVisibility(8);
                }
                v2 v2Var3 = this.f207243d;
                v2Var3.f207269u = d05.e.launch$default(v2Var3, null, null, new s2(v2Var3, null), 3, null);
            }
        }
    }
}

package a22;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.poi.uic.u0;
import d05.z;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import ph5.c1;
import po2.k;

/* loaded from: classes2.dex */
public class a extends k {

    /* renamed from: k, reason: collision with root package name */
    public boolean f796k;

    /* renamed from: l, reason: collision with root package name */
    public final int f797l;

    /* renamed from: m, reason: collision with root package name */
    public final int f798m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i16, String title, boolean z16, int i17, int i18) {
        super(title, i16);
        o.g(title, "title");
        this.f796k = z16;
        this.f797l = i17;
        this.f798m = i18;
    }

    @Override // po2.k, po2.i
    public int a() {
        return R.layout.b9w;
    }

    @Override // po2.i
    public int[] b() {
        return new int[]{0, 24};
    }

    @Override // po2.k, po2.i
    public void d(boolean z16, ViewGroup tabView) {
        String str;
        o.g(tabView, "tabView");
        if (z16 && ((this.f329209d || this.f329203a != 0) && this.f798m == 2)) {
            Context context = tabView.getContext();
            o.f(context, "getContext(...)");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            u0 u0Var = (u0) zVar.a((AppCompatActivity) context).e(u0.class);
            if (u0Var != null && u0Var.f96293u) {
                int i16 = this.f797l;
                if (i16 != 1) {
                    str = i16 == 2 ? "latest_feeds_button_in_poi_half_page" : "all_feeds_button_in_poi_half_page";
                }
                ((kq1.a) ((v) n0.c(v.class))).hc("view_clk", tabView, c1.j(new l("is_half_page_expanded", Integer.valueOf(u0Var.R)), new l("view_id", str)), 27051);
            }
        }
        super.d(z16, tabView);
    }

    @Override // po2.k
    public void k(boolean z16) {
        TextView textView = this.f329215j;
        if (textView != null) {
            if (this.f796k) {
                if (z16) {
                    textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_9));
                    return;
                } else {
                    textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
                    return;
                }
            }
            if (z16) {
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.FG_0));
            } else {
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.FG_1));
            }
        }
    }

    public /* synthetic */ a(int i16, String str, boolean z16, int i17, int i18, int i19, i iVar) {
        this(i16, (i19 & 2) != 0 ? "" : str, z16, (i19 & 8) != 0 ? -1 : i17, (i19 & 16) != 0 ? -1 : i18);
    }
}

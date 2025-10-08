package dk4;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.browser.view.BrowserSettingDialogView;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Arrays;
import ph5.n0;
import zj4.w;
import zj4.x;

/* loaded from: classes6.dex */
public final class m extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f212197d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f212198e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BrowserSettingDialogView f212199f;

    public m(BrowserSettingDialogView browserSettingDialogView, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f212199f = browserSettingDialogView;
        this.f212197d = context;
        this.f212198e = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f212198e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        x xVar = (x) n0.Y(this.f212198e, i16);
        if (xVar != null) {
            return xVar.f445354a;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) throws Resources.NotFoundException {
        String str;
        n viewHolder = (n) h3Var;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        x xVar = (x) n0.Y(this.f212198e, i16);
        if (xVar == null) {
            return;
        }
        BrowserSettingDialogView browserSettingDialogView = this.f212199f;
        k kVar = new k(browserSettingDialogView, viewHolder, this);
        RelativeLayout relativeLayout = viewHolder.f212200d;
        relativeLayout.setOnClickListener(kVar);
        viewHolder.f212203g.setVisibility(browserSettingDialogView.f173971o == i16 ? 0 : 8);
        int itemViewType = getItemViewType(i16);
        ImageView imageView = viewHolder.f212201e;
        TextView textView = viewHolder.f212204h;
        TextView textView2 = viewHolder.f212202f;
        if (itemViewType != 1) {
            if (itemViewType != 2) {
                return;
            }
            textView.setVisibility(0);
            imageView.setVisibility(8);
            textView2.setVisibility(8);
            String string = browserSettingDialogView.getResources().getString(R.string.l5h);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{browserSettingDialogView.getResources().getString(R.string.l5i)}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            relativeLayout.setContentDescription(str2);
            return;
        }
        textView.setVisibility(8);
        if (xVar.f445356c == null) {
            new w(this.f212197d, xVar.f445357d, new l(xVar, this, i16)).execute(xVar.f445355b);
        }
        imageView.setImageDrawable(xVar.f445356c);
        textView2.setText(xVar.f445357d);
        textView2.setContentDescription(xVar.f445357d);
        if (browserSettingDialogView.f173971o == i16) {
            String string2 = browserSettingDialogView.getResources().getString(R.string.l5h);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            str = String.format(string2, Arrays.copyOf(new Object[]{xVar.f445357d}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
        } else {
            str = xVar.f445357d;
        }
        relativeLayout.setContentDescription(str);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(this.f212197d).inflate(R.layout.bnw, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new n(viewInflate);
    }
}

package dk4;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.browser.view.BrowserChooseDialogView;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import ph5.n0;
import zj4.w;
import zj4.x;

/* loaded from: classes6.dex */
public final class e extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f212174d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f212175e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BrowserChooseDialogView f212176f;

    public e(BrowserChooseDialogView browserChooseDialogView, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f212176f = browserChooseDialogView;
        this.f212174d = context;
        this.f212175e = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f212175e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        g viewHolder = (g) h3Var;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        x xVar = (x) n0.Y(this.f212175e, i16);
        if (xVar == null) {
            return;
        }
        if (xVar.f445356c == null) {
            new w(this.f212174d, xVar.f445357d, new c(xVar, this, i16)).execute(xVar.f445355b);
        }
        Drawable drawable = xVar.f445356c;
        ImageView imageView = viewHolder.f212181e;
        imageView.setImageDrawable(drawable);
        imageView.setOnClickListener(new d(xVar, this.f212176f, i16));
        viewHolder.f212182f.setText(xVar.f445357d);
        viewHolder.f212180d.setContentDescription(xVar.f445357d);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(this.f212174d).inflate(R.layout.bnu, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new g(viewInflate);
    }
}

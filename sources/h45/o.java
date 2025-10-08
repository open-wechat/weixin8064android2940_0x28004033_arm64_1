package h45;

import android.R;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.ui.widget.dialog.h2;
import com.tencent.xweb.WebView;

/* loaded from: classes11.dex */
public class o extends h2 {

    /* renamed from: m, reason: collision with root package name */
    public static final FrameLayout.LayoutParams f259093m = new FrameLayout.LayoutParams(-1, -1);

    /* renamed from: d, reason: collision with root package name */
    public final String f259094d;

    /* renamed from: e, reason: collision with root package name */
    public final l f259095e;

    /* renamed from: f, reason: collision with root package name */
    public ProgressDialog f259096f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f259097g;

    /* renamed from: h, reason: collision with root package name */
    public WebView f259098h;

    /* renamed from: i, reason: collision with root package name */
    public FrameLayout f259099i;

    public o(Context context, String str, l lVar) {
        super(context, R.style.Theme.Translucent.NoTitleBar);
        this.f259094d = str;
        this.f259095e = lVar;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.f259096f = progressDialog;
        progressDialog.requestWindowFeature(1);
        this.f259096f.setMessage(getContext().getString(com.tencent.mm.R.string.f49148k23));
        requestWindowFeature(1);
        this.f259099i = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        this.f259097g = imageView;
        imageView.setOnClickListener(new k(this));
        this.f259097g.setImageDrawable(getContext().getResources().getDrawable(com.tencent.mm.R.drawable.bhj));
        this.f259097g.setVisibility(4);
        int intrinsicWidth = this.f259097g.getDrawable().getIntrinsicWidth() / 2;
        LinearLayout linearLayout = new LinearLayout(getContext());
        WebView webView = new WebView(getContext(), null);
        this.f259098h = webView;
        webView.setVerticalScrollBarEnabled(false);
        this.f259098h.setHorizontalScrollBarEnabled(false);
        this.f259098h.setWebViewClient(new n(this, null));
        this.f259098h.getSettings().E(true);
        this.f259098h.loadUrl(this.f259094d);
        this.f259098h.setLayoutParams(f259093m);
        this.f259098h.setVisibility(4);
        linearLayout.setPadding(intrinsicWidth, intrinsicWidth, intrinsicWidth, intrinsicWidth);
        linearLayout.addView(this.f259098h);
        this.f259099i.addView(linearLayout);
        this.f259099i.addView(this.f259097g, new ViewGroup.LayoutParams(-2, -2));
        addContentView(this.f259099i, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        ((j) this.f259095e).c();
        dismiss();
        return true;
    }
}

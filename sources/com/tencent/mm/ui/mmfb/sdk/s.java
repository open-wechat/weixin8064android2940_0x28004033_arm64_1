package com.tencent.mm.ui.mmfb.sdk;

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
public class s extends h2 {

    /* renamed from: m, reason: collision with root package name */
    public static final FrameLayout.LayoutParams f196084m = new FrameLayout.LayoutParams(-1, -1);

    /* renamed from: d, reason: collision with root package name */
    public final String f196085d;

    /* renamed from: e, reason: collision with root package name */
    public final k f196086e;

    /* renamed from: f, reason: collision with root package name */
    public ProgressDialog f196087f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f196088g;

    /* renamed from: h, reason: collision with root package name */
    public WebView f196089h;

    /* renamed from: i, reason: collision with root package name */
    public FrameLayout f196090i;

    public s(Context context, String str, k kVar) {
        super(context, R.style.Theme.Translucent.NoTitleBar);
        this.f196085d = str;
        this.f196086e = kVar;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.f196087f = progressDialog;
        progressDialog.requestWindowFeature(1);
        this.f196087f.setMessage(getContext().getString(com.tencent.mm.R.string.c8o));
        requestWindowFeature(1);
        this.f196090i = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        this.f196088g = imageView;
        imageView.setOnClickListener(new p(this));
        this.f196088g.setImageDrawable(getContext().getResources().getDrawable(com.tencent.mm.R.drawable.bhj));
        this.f196088g.setVisibility(4);
        int intrinsicWidth = this.f196088g.getDrawable().getIntrinsicWidth() / 2;
        LinearLayout linearLayout = new LinearLayout(getContext());
        WebView webView = new WebView(getContext(), null);
        this.f196089h = webView;
        webView.setVerticalScrollBarEnabled(false);
        this.f196089h.setHorizontalScrollBarEnabled(false);
        this.f196089h.setWebViewClient(new r(this, null));
        this.f196089h.getSettings().E(true);
        this.f196089h.loadUrl(this.f196085d);
        this.f196089h.setLayoutParams(f196084m);
        this.f196089h.setVisibility(4);
        linearLayout.setPadding(intrinsicWidth, intrinsicWidth, intrinsicWidth, intrinsicWidth);
        linearLayout.addView(this.f196089h);
        this.f196090i.addView(linearLayout);
        this.f196090i.addView(this.f196088g, new ViewGroup.LayoutParams(-2, -2));
        addContentView(this.f196090i, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        this.f196086e.onCancel();
        dismiss();
        return true;
    }
}

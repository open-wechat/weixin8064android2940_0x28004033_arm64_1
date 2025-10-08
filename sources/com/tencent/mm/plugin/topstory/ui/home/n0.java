package com.tencent.mm.plugin.topstory.ui.home;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.webview.WebSearchWebView;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f165070d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f165071e;

    public n0(o0 o0Var, Bitmap bitmap) {
        this.f165071e = o0Var;
        this.f165070d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        o0 o0Var = this.f165071e;
        Bitmap bitmap = this.f165070d;
        if (bitmap != null) {
            o0Var.f165077d.f164962c.setImageBitmap(bitmap);
        } else {
            o0Var.f165077d.f164962c.setImageDrawable(o0Var.f165082i.f165004d.getResources().getDrawable(R.color.f35330a));
            o0Var.f165077d.f164963d = 0;
        }
        o0Var.f165077d.f164962c.setVisibility(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "layout %s,%s, fakeIv %s,%s", Integer.valueOf(o0Var.f165077d.f164961b.getWidth()), Integer.valueOf(o0Var.f165077d.f164961b.getHeight()), Integer.valueOf(o0Var.f165077d.f164962c.getWidth()), Integer.valueOf(o0Var.f165077d.f164962c.getHeight()));
        WebSearchWebView webSearchWebView = o0Var.f165082i.f165009i;
        if (webSearchWebView != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "topStoryWebView %s,%s", Integer.valueOf(webSearchWebView.getWidth()), Integer.valueOf(o0Var.f165082i.f165009i.getHeight()));
        }
        o0Var.f165082i.j(o0Var.f165078e, o0Var.f165079f, o0Var.f165080g, o0Var.f165081h, true);
    }
}

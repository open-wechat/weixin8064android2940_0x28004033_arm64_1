package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;

/* loaded from: classes7.dex */
public class b0 implements o55.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nx4.c f190623a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f190624b;

    public b0(a0 a0Var, nx4.c cVar, String str) {
        this.f190623a = cVar;
        this.f190624b = str;
    }

    @Override // o55.n
    public View a(Context context, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId != 137 && itemId != 4) {
            return null;
        }
        View viewInflate = View.inflate(context, R.layout.c_4, null);
        ((TextView) viewInflate.findViewById(R.id.obc)).setText(this.f190623a.q().getString(R.string.f46845b44));
        TextView textView = (TextView) viewInflate.findViewById(R.id.h1v);
        String strMa = ((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).ma(this.f190624b);
        if (TextUtils.isEmpty(strMa)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(strMa);
        }
        MMAnimateView mMAnimateView = (MMAnimateView) viewInflate.findViewById(R.id.h5n);
        mMAnimateView.u(com.tencent.mm.vfs.w6.O(com.tencent.mm.ui.oj.C() ? "assets:///fireWork_dark.gif" : "assets:///fireWork_light.gif", 0, -1), "");
        com.tencent.mm.plugin.gif.k kVar = (com.tencent.mm.plugin.gif.k) mMAnimateView.getDrawable();
        if (kVar != null) {
            kVar.D = 2;
        }
        return viewInflate;
    }
}

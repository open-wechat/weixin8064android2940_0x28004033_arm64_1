package pz4;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public class e0 implements o55.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Resources f331962a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f331963b;

    public e0(Resources resources, String str) {
        this.f331962a = resources;
        this.f331963b = str;
    }

    @Override // o55.n
    public View a(Context context, MenuItem menuItem) {
        if (menuItem.getItemId() != 101) {
            return null;
        }
        View viewInflate = View.inflate(context, R.layout.c_4, null);
        ((TextView) viewInflate.findViewById(R.id.obc)).setText(this.f331962a.getString(R.string.f46845b44));
        TextView textView = (TextView) viewInflate.findViewById(R.id.h1v);
        String strMa = ((kj1.y) ((kj1.x) bv4.n0.c(kj1.x.class))).ma(this.f331963b);
        if (TextUtils.isEmpty(strMa)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(strMa);
        }
        MMAnimateView mMAnimateView = (MMAnimateView) viewInflate.findViewById(R.id.h5n);
        mMAnimateView.u(w6.O(oj.C() ? "assets:///fireWork_dark.gif" : "assets:///fireWork_light.gif", 0, -1), "");
        com.tencent.mm.plugin.gif.k kVar = (com.tencent.mm.plugin.gif.k) mMAnimateView.getDrawable();
        if (kVar != null) {
            kVar.D = 2;
        }
        return viewInflate;
    }
}

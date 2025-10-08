package dt;

import android.content.Context;
import android.text.SpannableString;
import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import org.json.JSONException;
import tw4.t4;
import vr.s1;

/* loaded from: classes7.dex */
public final class w0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f215919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f215920e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SpannableString f215921f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a1 f215922g;

    public w0(TextView textView, Context context, SpannableString spannableString, a1 a1Var) {
        this.f215919d = textView;
        this.f215920e = context;
        this.f215921f = spannableString;
        this.f215922g = a1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            com.tencent.mm.sdk.platformtools.b0.e(this.f215919d.getText());
            Context context = this.f215920e;
            tw4.e1.V(context, context.getString(R.string.f46332st));
        } else {
            if (itemId != 101) {
                return;
            }
            int i17 = s1.f385572d1;
            bv4.m mVarC = bv4.n0.c(s1.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context2 = this.f215920e;
            SpannableString spannableString = this.f215921f;
            a1 a1Var = this.f215922g;
            String strT = a1Var.f215885e.t();
            String strR = a1Var.f215885e.r();
            Long lS = a1Var.f215885e.s();
            pz4.g0.b(context2, spannableString, strT, strR, lS != null ? lS.longValue() : 0L, 2, true);
        }
    }
}

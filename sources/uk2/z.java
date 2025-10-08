package uk2;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingListTipsPage;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373899d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(h1 h1Var) {
        super(1);
        this.f373899d = h1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        qd2.k0 item = (qd2.k0) obj;
        kotlin.jvm.internal.o.g(item, "item");
        h1 h1Var = this.f373899d;
        h1Var.getClass();
        if (item.f335598v.getInteger(33) == 1) {
            ViewGroup viewGroup = h1Var.f373696d;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            FinderLiveShoppingListTipsPage finderLiveShoppingListTipsPage = new FinderLiveShoppingListTipsPage(context, null, 0, 6, null);
            String string = viewGroup.getContext().getResources().getString(R.string.nij);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            finderLiveShoppingListTipsPage.setTitle(string);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(viewGroup.getContext().getResources().getString(R.string.nih));
            SpannableString spannableString = new SpannableString(viewGroup.getContext().getResources().getString(R.string.nii));
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            new jd2.e("https://store.weixin.qq.com/chengzhang/webdoc/wiki/8034/cc8df522d9c2c8d7/service_account_doc", context2);
            ji5.k kVar = new ji5.k(0, spannableString.length());
            Context context3 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            spannableString.setSpan(new jd2.e("https://store.weixin.qq.com/chengzhang/webdoc/wiki/8034/cc8df522d9c2c8d7/service_account_doc", context3), kVar.h().intValue(), kVar.g().intValue(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            finderLiveShoppingListTipsPage.setContent(spannableStringBuilder);
            finderLiveShoppingListTipsPage.setDismissAction(new k(h1Var, finderLiveShoppingListTipsPage));
            ((ArrayList) h1Var.f373706p0).add(finderLiveShoppingListTipsPage);
            if (finderLiveShoppingListTipsPage.getParent() == null) {
                ViewGroup viewGroup2 = (RelativeLayout) h1Var.h().findViewById(R.id.t4z);
                ViewGroup viewGroupH = viewGroup2;
                if (viewGroup2 == null) {
                    viewGroupH = h1Var.h();
                }
                viewGroupH.addView(finderLiveShoppingListTipsPage, new RelativeLayout.LayoutParams(-1, -1));
            }
            finderLiveShoppingListTipsPage.setTranslationX(h1Var.p().getWidth());
            finderLiveShoppingListTipsPage.animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationX(0.0f).start();
        }
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class up extends com.tencent.mm.plugin.finder.feed.z8 {

    /* renamed from: x */
    public final /* synthetic */ FinderImmersiveVideoUIC f128033x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up(FinderImmersiveVideoUIC finderImmersiveVideoUIC, AppCompatActivity appCompatActivity) {
        super(2, (MMActivity) appCompatActivity, false, false, false, 28, null);
        this.f128033x = finderImmersiveVideoUIC;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
    }

    @Override // com.tencent.mm.plugin.finder.feed.z8, com.tencent.mm.plugin.finder.feed.l0
    public void L() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.z8, com.tencent.mm.plugin.finder.feed.l0
    public c75.s f() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveVideoUIC$presenter$1$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                kotlin.jvm.internal.o.d(null);
                throw new oh5.d();
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.feed.z8, com.tencent.mm.plugin.finder.feed.l0
    public void k(BaseFinderFeed feed, tw4.g4 menu, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (feed.C0() && !md2.j4.f304079a.C(feed)) {
            menu.b(108, R.string.t0, R.raw.icons_outlined_delete);
            MMActivity context = this.f101370d;
            kotlin.jvm.internal.o.g(context, "context");
            if (feed.getFeedObject().isCommentClose() || !com.tencent.mm.plugin.finder.assist.v4.f97129a.a0(context)) {
                menu.g(107, context.getString(R.string.cwf), R.raw.icons_outlined_comment);
            } else {
                menu.g(106, context.getString(R.string.cv4), R.raw.icons_outlined_comment_close);
            }
        }
        super.k(feed, menu, sheet, holder);
        menu.removeItem(305);
    }

    @Override // com.tencent.mm.plugin.finder.feed.z8, com.tencent.mm.plugin.finder.feed.l0
    public void k0() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public boolean w5() {
        return this.f128033x.getIntent().getBooleanExtra("intent_hide_real_name_like", false);
    }
}

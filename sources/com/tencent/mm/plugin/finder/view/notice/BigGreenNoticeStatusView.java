package com.tencent.mm.plugin.finder.view.notice;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.rv1;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/notice/BigGreenNoticeStatusView;", "Lcom/tencent/mm/plugin/finder/view/notice/NoticeStatusView;", "", "getPayText", "", "getLayoutId", "getBgRes", "getNormalTextColorRes", "getGreyTextColorRes", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class BigGreenNoticeStatusView extends NoticeStatusView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigGreenNoticeStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        ViewGroup.LayoutParams layoutParams = getTvPrice().getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = a.b(context, 1);
        getTvPrice().setLayoutParams(marginLayoutParams);
    }

    @Override // com.tencent.mm.plugin.finder.view.notice.NoticeStatusView
    public void f(String str, boolean z16, di5.a getNoticeInfo) throws Resources.NotFoundException {
        o.g(getNoticeInfo, "getNoticeInfo");
        super.f(str, z16, getNoticeInfo);
        if (((rv1) getNoticeInfo.invoke()).getInteger(1) == 0) {
            getBgView().setBackground(getResources().getDrawable(R.drawable.a96));
            getIvTicket().setIconColor(getResources().getColor(getGreyTextColorRes()));
            getTvBigText().setTextColor(getResources().getColor(getGreyTextColorRes()));
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.notice.NoticeStatusView
    public int getBgRes() {
        return R.drawable.a0u;
    }

    @Override // com.tencent.mm.plugin.finder.view.notice.NoticeStatusView
    public int getGreyTextColorRes() {
        return R.color.BW_0_Alpha_0_7;
    }

    @Override // com.tencent.mm.plugin.finder.view.notice.NoticeStatusView
    public int getLayoutId() {
        return R.layout.aol;
    }

    @Override // com.tencent.mm.plugin.finder.view.notice.NoticeStatusView
    public int getNormalTextColorRes() {
        return R.color.f36366ab0;
    }

    @Override // com.tencent.mm.plugin.finder.view.notice.NoticeStatusView
    public String getPayText() throws Resources.NotFoundException {
        String string = a3.f181960a.getResources().getString(R.string.eyo);
        o.f(string, "getString(...)");
        return string;
    }
}

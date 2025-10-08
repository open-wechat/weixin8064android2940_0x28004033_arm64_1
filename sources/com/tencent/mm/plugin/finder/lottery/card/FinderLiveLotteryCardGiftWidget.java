package com.tencent.mm.plugin.finder.lottery.card;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import se2.q;
import wq4.y24;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB!\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\r\u0010\u0011R!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/lottery/card/FinderLiveLotteryCardGiftWidget;", "Landroid/widget/FrameLayout;", "Ljava/util/LinkedList;", "Lwq4/y24;", "h", "Loh5/g;", "getDataList", "()Ljava/util/LinkedList;", "dataList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attribute", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "se2/o", "se2/p", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveLotteryCardGiftWidget extends FrameLayout {

    /* renamed from: i */
    public static final /* synthetic */ int f113912i = 0;

    /* renamed from: d */
    public final String f113913d;

    /* renamed from: e */
    public View f113914e;

    /* renamed from: f */
    public View f113915f;

    /* renamed from: g */
    public View f113916g;

    /* renamed from: h, reason: from kotlin metadata */
    public final g dataList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveLotteryCardGiftWidget(Context context, AttributeSet attribute) {
        super(context, attribute);
        o.g(context, "context");
        o.g(attribute, "attribute");
        this.f113913d = "FinderLiveLotteryCardGiftWidget";
        this.dataList = h.a(q.f355090d);
        a();
    }

    private final LinkedList<y24> getDataList() {
        return (LinkedList) this.dataList.getValue();
    }

    public final void a() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.den, this);
        o.f(viewInflate, "inflate(...)");
        this.f113914e = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.q68);
        o.f(viewFindViewById, "findViewById(...)");
        this.f113915f = viewFindViewById;
        View view = this.f113914e;
        if (view == null) {
            o.o("root");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.q6x);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f113916g = viewFindViewById2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0809  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(wq4.xr1 r30, java.util.List r31) {
        /*
            Method dump skipped, instructions count: 2170
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.lottery.card.FinderLiveLotteryCardGiftWidget.b(wq4.xr1, java.util.List):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveLotteryCardGiftWidget(Context context, AttributeSet attribute, int i16) {
        super(context, attribute, i16);
        o.g(context, "context");
        o.g(attribute, "attribute");
        this.f113913d = "FinderLiveLotteryCardGiftWidget";
        this.dataList = h.a(q.f355090d);
        a();
    }
}

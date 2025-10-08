package com.tencent.mm.plugin.kidswatch.ui.login;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.model.KidsWatchAcctInfo;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.RoundCornerImageView;
import fz2.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import q5.b;
import wu0.f;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\f\u0010\u000eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/kidswatch/ui/login/KidsWatchCardLayout;", "Landroid/widget/LinearLayout;", "Lcom/tencent/mm/plugin/kidswatch/model/KidsWatchAcctInfo;", "kidsAcctInfo", "Loh5/f0;", "setData", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-kidswatch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class KidsWatchCardLayout extends LinearLayout {

    /* renamed from: d */
    public boolean f134627d;

    /* renamed from: e */
    public final f f134628e;

    /* renamed from: f */
    public final a f134629f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KidsWatchCardLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        int iA = lk.a(context, 16);
        f fVar = new f();
        this.f134628e = fVar;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bmt, (ViewGroup) this, false);
        addView(viewInflate);
        int i17 = R.id.a9n;
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) b.a(viewInflate, R.id.a9n);
        if (roundCornerImageView != null) {
            i17 = R.id.b73;
            LinearLayout linearLayout = (LinearLayout) b.a(viewInflate, R.id.b73);
            if (linearLayout != null) {
                i17 = R.id.cwt;
                TextView textView = (TextView) b.a(viewInflate, R.id.cwt);
                if (textView != null) {
                    i17 = R.id.io_;
                    TextView textView2 = (TextView) b.a(viewInflate, R.id.io_);
                    if (textView2 != null) {
                        i17 = R.id.ioa;
                        TextView textView3 = (TextView) b.a(viewInflate, R.id.ioa);
                        if (textView3 != null) {
                            i17 = R.id.kbg;
                            TextView textView4 = (TextView) b.a(viewInflate, R.id.kbg);
                            if (textView4 != null) {
                                this.f134629f = new a((LinearLayout) viewInflate, roundCornerImageView, linearLayout, textView, textView2, textView3, textView4);
                                setNestedScrollingEnabled(true);
                                roundCornerImageView.f198010f = iA;
                                roundCornerImageView.f198011g = iA;
                                fVar.f417294o = R.drawable.bhm;
                                fVar.f417300u = iA;
                                fVar.f417299t = true;
                                a();
                                jz2.a aVar = jz2.a.f284892a;
                                Context context2 = getContext();
                                o.f(context2, "getContext(...)");
                                aVar.c(context2, linearLayout, null);
                                return;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i17)));
    }

    public final void a() {
        boolean z16 = this.f134627d;
        a aVar = this.f134629f;
        if (z16) {
            aVar.f234300e.setBackground(is4.a.i(getContext(), R.drawable.aid));
            aVar.f234301f.setText(getContext().getString(R.string.g81));
        } else {
            aVar.f234300e.setBackground(is4.a.i(getContext(), R.drawable.ai9));
            aVar.f234301f.setText(getContext().getString(R.string.g7j));
        }
    }

    public final void setData(KidsWatchAcctInfo kidsAcctInfo) {
        o.g(kidsAcctInfo, "kidsAcctInfo");
        vu0.a aVarB = vu0.a.b();
        a aVar = this.f134629f;
        aVarB.h(kidsAcctInfo.f134624f, aVar.f234297b, this.f134628e.a());
        aVar.f234302g.setText(kidsAcctInfo.f134623e);
        this.f134627d = kidsAcctInfo.f134622d == 1;
        aVar.f234299d.setText(kidsAcctInfo.f134626h);
        a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KidsWatchCardLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }
}

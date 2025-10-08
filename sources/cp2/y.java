package cp2;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes3.dex */
public final class y extends g62.a implements b {

    /* renamed from: g */
    public final boolean f205201g;

    /* renamed from: h */
    public final MMActivity f205202h;

    /* renamed from: i */
    public final a f205203i;

    /* renamed from: m */
    public boolean f205204m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(boolean z16, View root, FrameBubbleContentLayout frameBubbleContentLayout, MMActivity activity, a aVar) {
        super(root, frameBubbleContentLayout);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f205201g = z16;
        this.f205202h = activity;
        this.f205203i = aVar;
        q().setTag(Float.valueOf(1.0f));
    }

    public final void A() {
        float f16 = this.f205204m ? 0.8f : 1.0f;
        View viewQ = q();
        if (kotlin.jvm.internal.o.b(viewQ.getTag(), Float.valueOf(f16))) {
            m2.j("FinderLiveVoteBubbleViewCallback", "updateRootViewSize fail, scale:" + f16 + ",width:" + viewQ.getLayoutParams().width, null);
            return;
        }
        viewQ.setTag(Float.valueOf(f16));
        m2.j("FinderLiveVoteBubbleViewCallback", "updateRootViewSize scale:" + f16, null);
        viewQ.post(new x(viewQ, f16));
    }

    public void B(di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("FinderLiveVoteBubbleViewCallback", "showBubbleFinish", null);
        TextView textViewX = x();
        if (textViewX != null) {
            textViewX.setText(q().getContext().getResources().getString(R.string.ej0));
        }
        callback.invoke();
    }

    public void C(di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("FinderLiveVoteBubbleViewCallback", "showPrepareVote", null);
        m2.j("FinderLiveVoteBubbleViewCallback", "reset", null);
        A();
        TextView textViewX = x();
        if (textViewX != null) {
            textViewX.setText(q().getContext().getResources().getString(R.string.ej1));
        }
        callback.invoke();
    }

    @Override // g62.h
    public Bundle a() {
        return z();
    }

    @Override // g62.h
    public void f() {
    }

    @Override // g62.h
    public void g(Bundle bundle) {
        w(bundle);
        TextView textViewX = x();
        if (textViewX != null) {
            textViewX.setBackgroundResource(R.drawable.a53);
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f205202h;
    }

    @Override // g62.h
    public Bundle j() {
        return z();
    }

    @Override // g62.h
    public void o(Bundle bundle) {
        w(bundle);
    }

    @Override // g62.a
    public String r() {
        return "FinderLiveVoteBubbleViewCallback";
    }

    public final void w(Bundle bundle) {
        String string;
        TextView textViewX = x();
        if (textViewX != null) {
            if (bundle == null || (string = bundle.getString("currentCountDownText")) == null) {
                string = "";
            }
            textViewX.setText(string);
        }
        View viewP = p(R.id.fqf);
        if (viewP != null) {
            viewP.setOnClickListener(new v(this));
        }
    }

    public final TextView x() {
        View viewP = p(R.id.cjn);
        if (viewP instanceof TextView) {
            return (TextView) viewP;
        }
        return null;
    }

    public void y(boolean z16) {
        if (z16 != this.f205204m) {
            m2.j("FinderLiveVoteBubbleViewCallback", "needResize :" + z16, null);
        }
        this.f205204m = z16;
        View viewP = p(R.id.p8g);
        ImageView imageView = viewP instanceof ImageView ? (ImageView) viewP : null;
        boolean z17 = false;
        if (imageView != null && imageView.getVisibility() == 0) {
            z17 = true;
        }
        if (z17) {
            A();
        }
    }

    public final Bundle z() {
        Bundle bundle = new Bundle();
        TextView textViewX = x();
        bundle.putString("currentCountDownText", String.valueOf(textViewX != null ? textViewX.getText() : null));
        return bundle;
    }
}

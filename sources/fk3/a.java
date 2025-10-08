package fk3;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.ui.nk;
import di5.l;
import kotlin.jvm.internal.o;
import mq.d;
import mq.e;

/* loaded from: classes7.dex */
public final class a extends e {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f230718d;

    /* renamed from: e, reason: collision with root package name */
    public l f230719e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, ViewGroup parent, boolean z16) {
        super(context, parent, z16);
        o.g(context, "context");
        o.g(parent, "parent");
        this.f230718d = z16;
        this.f306169c.setBackgroundColor(is4.a.d(context, R.color.f35747ko));
    }

    @Override // mq.e
    public void a() {
        this.f306169c.animate().translationY(r0.getLayoutParams().height).withEndAction(new d(this));
        l lVar = this.f230719e;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
    }

    public void b(boolean z16) {
        if (!z16) {
            a();
            return;
        }
        SmileyPanel smileyPanel = this.f306169c;
        smileyPanel.setPadding(0, 0, 0, nk.c(this.f306167a));
        this.f306168b.setVisibility(0);
        smileyPanel.setVisibility(0);
        smileyPanel.animate().translationY(0.0f).start();
        l lVar = this.f230719e;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }
}

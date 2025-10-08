package br0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import br0.e;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import kotlin.jvm.internal.o;
import tw4.d5;

/* loaded from: classes6.dex */
public final class e extends d5 {

    /* renamed from: c, reason: collision with root package name */
    public final Context f17485c;

    /* renamed from: d, reason: collision with root package name */
    public final View f17486d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f17487e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.a f17488f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, b bVar) {
        super(context);
        o.g(context, "context");
        this.f17485c = context;
        setContentView(LayoutInflater.from(context).inflate(R.layout.die, (ViewGroup) null));
        View viewFindViewById = getContentView().findViewById(R.id.oqc);
        o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = getContentView().findViewById(R.id.hk9);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f17486d = viewFindViewById2;
        setOutsideTouchable(true);
        getContentView().setOnClickListener(new a(this));
        if (context instanceof MMActivity) {
            ((MMActivity) context).getLifecycle().a(new x() { // from class: com.tencent.mm.mj_publisher.finder.shoot_composing.guide.StartShootingGuideBubble$2
                @l0(m.ON_DESTROY)
                public final void onDestroy() {
                    e eVar = this.f65569d;
                    eVar.dismiss();
                    ((MMActivity) eVar.f17485c).getLifecycle().c(this);
                }
            });
        }
        this.f17488f = new c(this);
    }

    @Override // tw4.d5, android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
        View contentView = getContentView();
        if (contentView != null) {
            contentView.removeCallbacks(new d(this.f17488f));
        }
    }
}

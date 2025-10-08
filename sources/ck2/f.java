package ck2;

import android.content.Context;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.ui.MMActivity;
import xj2.o;

/* loaded from: classes3.dex */
public abstract class f extends k0 {

    /* renamed from: d */
    public final String f24590d;

    /* renamed from: e */
    public o f24591e;

    /* renamed from: f */
    public c f24592f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, Fragment fragment, AttributeSet attributeSet) {
        super(context, fragment, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f24590d = "FinderLiveShoppingReplayRouter";
        MMActivity mMActivity = (MMActivity) context;
        this.f24591e = new o(mMActivity, e.f24589d);
        this.f24592f = new c(mMActivity);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public abstract /* synthetic */ int getLiveRole();

    public final o getShoppingReplayBaseUIC() {
        return this.f24591e;
    }

    public final c getShoppingReplayDecorateUIC() {
        return this.f24592f;
    }

    public final String getTAG() {
        return this.f24590d;
    }

    public final void setShoppingReplayBaseUIC(o oVar) {
        kotlin.jvm.internal.o.g(oVar, "<set-?>");
        this.f24591e = oVar;
    }

    public final void setShoppingReplayDecorateUIC(c cVar) {
        kotlin.jvm.internal.o.g(cVar, "<set-?>");
        this.f24592f = cVar;
    }
}

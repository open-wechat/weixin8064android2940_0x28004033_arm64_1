package gq;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.emoji.panel.SmileyPanelView;
import com.tencent.mm.emoji.panel.layout.SmileyLayoutManager;

/* loaded from: classes10.dex */
public final class v extends t {

    /* renamed from: p, reason: collision with root package name */
    public final SmileyPanelView f255271p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ w f255272q;

    /* JADX WARN: Illegal instructions before constructor call */
    public v(w wVar, View itemView) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f255272q = wVar;
        n0 n0Var = wVar.f255277f;
        Context context = itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        super(wVar, itemView, n0Var, new SmileyLayoutManager(context, wVar.f255277f.f255235b));
        View viewFindViewById = itemView.findViewById(R.id.dcx);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        SmileyPanelView smileyPanelView = (SmileyPanelView) viewFindViewById;
        this.f255271p = smileyPanelView;
        smileyPanelView.setTextOperationListener(wVar.f255284p);
    }

    @Override // gq.t
    public void i(dq.t0 groupModel) {
        kotlin.jvm.internal.o.g(groupModel, "groupModel");
        super.i(groupModel);
        dq.h config = this.f255272q.f255275d;
        SmileyPanelView smileyPanelView = this.f255271p;
        smileyPanelView.getClass();
        kotlin.jvm.internal.o.g(config, "config");
        dq.h hVar = smileyPanelView.config;
        di5.a listener = smileyPanelView.A;
        if (hVar != null) {
            kotlin.jvm.internal.o.g(listener, "listener");
            hVar.f215356t.remove(listener);
        }
        smileyPanelView.config = config;
        kotlin.jvm.internal.o.g(listener, "listener");
        config.f215356t.add(listener);
        ((fq.f) listener).invoke();
    }

    @Override // gq.t
    public void j() {
        super.j();
        SmileyPanelView smileyPanelView = this.f255271p;
        dq.h hVar = smileyPanelView.config;
        if (hVar != null) {
            di5.a listener = smileyPanelView.A;
            kotlin.jvm.internal.o.g(listener, "listener");
            hVar.f215356t.remove(listener);
        }
    }
}

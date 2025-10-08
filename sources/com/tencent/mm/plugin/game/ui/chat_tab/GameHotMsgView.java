package com.tencent.mm.plugin.game.ui.chat_tab;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.autogen.events.GameMessageStorageNotifyEvent;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import com.tencent.mm.pluginsdk.event.IListenerMStorage;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class GameHotMsgView extends MRecyclerView {

    /* renamed from: e2, reason: collision with root package name */
    public static final /* synthetic */ int f132685e2 = 0;
    public Context Y1;
    public long Z1;

    /* renamed from: a2, reason: collision with root package name */
    public long f132686a2;

    /* renamed from: b2, reason: collision with root package name */
    public z f132687b2;

    /* renamed from: c2, reason: collision with root package name */
    public final ht4.o0 f132688c2;

    /* renamed from: d2, reason: collision with root package name */
    public final IListenerMStorage f132689d2;

    public GameHotMsgView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132688c2 = new u(this);
        this.f132689d2 = new IListenerMStorage() { // from class: com.tencent.mm.plugin.game.ui.chat_tab.GameHotMsgView.2
            @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
            public void d(IEvent iEvent) {
                if (iEvent instanceof GameMessageStorageNotifyEvent) {
                    int i16 = GameHotMsgView.f132685e2;
                    GameHotMsgView.this.j1();
                }
            }
        };
        g1();
    }

    public final void g1() {
        Context context = getContext();
        this.Y1 = context;
        this.Z1 = ((Activity) context).getIntent().getLongExtra("game_report_sourceid", 0L);
        this.f132686a2 = ((Activity) this.Y1).getIntent().getLongExtra("game_report_ssid", 0L);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.Y1);
        linearLayoutManager.Q(0);
        setLayoutManager(linearLayoutManager);
        z zVar = new z(this);
        this.f132687b2 = zVar;
        setAdapter(zVar);
        j1();
    }

    public final void j1() {
        dw2.a0 a0Var = (dw2.a0) bv4.n0.c(dw2.a0.class);
        w wVar = new w(this);
        ((iw2.q) a0Var).getClass();
        iw2.o.f274810a.c(0, 15, new iw2.p(wVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).aa(this.f132688c2);
        IListenerMStorage.e(GameMessageStorageNotifyEvent.class.getName(), this.f132689d2);
        m2.j("MicroMsg.GameHotMsgView", "onAttachedToWindow", null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).Ba(this.f132688c2);
        IListenerMStorage.f(GameMessageStorageNotifyEvent.class.getName(), this.f132689d2);
        m2.j("MicroMsg.GameHotMsgView", "onDetachedFromWindow", null);
    }

    public GameHotMsgView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f132688c2 = new u(this);
        this.f132689d2 = new IListenerMStorage() { // from class: com.tencent.mm.plugin.game.ui.chat_tab.GameHotMsgView.2
            @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
            public void d(IEvent iEvent) {
                if (iEvent instanceof GameMessageStorageNotifyEvent) {
                    int i162 = GameHotMsgView.f132685e2;
                    GameHotMsgView.this.j1();
                }
            }
        };
        g1();
    }
}

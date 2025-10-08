package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class wm extends com.tencent.mm.ui.widget.dialog.d2 {

    /* renamed from: e, reason: collision with root package name */
    public final pm f125280e;

    /* renamed from: f, reason: collision with root package name */
    public View f125281f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f125282g;

    /* renamed from: h, reason: collision with root package name */
    public WxRecyclerAdapter f125283h;

    public wm(pm callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f125280e = callback;
        this.f125282g = new ArrayList();
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44916ak0, (ViewGroup) null, false);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) viewInflate.findViewById(R.id.mzi);
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.view.GameTeamSelectCoinBottomPage$getView$1$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                wm wmVar = this.this$0;
                return new rm(wmVar, new sm(wmVar));
            }
        }, this.f125282g, false);
        this.f125283h = wxRecyclerAdapter;
        wxRecyclerView.setAdapter(wxRecyclerAdapter);
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f125283h;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.f20416o = new tm(this);
        }
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        ((WeImageView) viewInflate.findViewById(R.id.enx)).setOnClickListener(new um(this));
        ((WeImageView) viewInflate.findViewById(R.id.f4n)).setOnClickListener(new vm(this));
        this.f125281f = viewInflate;
        return viewInflate;
    }
}

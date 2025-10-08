package com.tencent.mm.voipmp.support.history;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import c75.r;
import c75.s;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d05.z;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes3.dex */
public final class j extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f200422d;

    /* renamed from: e, reason: collision with root package name */
    public final WxLinearLayoutManager f200423e;

    /* renamed from: f, reason: collision with root package name */
    public WxRecyclerAdapter f200424f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f200422d = oh5.h.a(new i(this));
        this.f200423e = new WxLinearLayoutManager(activity, 1, false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        oh5.g gVar = this.f200422d;
        Object value = ((n) gVar).getValue();
        o.f(value, "getValue(...)");
        ((WxRecyclerView) value).setLayoutManager(this.f200423e);
        Object value2 = ((n) gVar).getValue();
        o.f(value2, "getValue(...)");
        ((WxRecyclerView) value2).N(new h(getActivity()));
        WxRecyclerAdapter wxRecyclerAdapter = this.f200424f;
        if (wxRecyclerAdapter != null) {
            List data = wxRecyclerAdapter.getData();
            if (data != null) {
                data.clear();
            }
            WxRecyclerAdapter wxRecyclerAdapter2 = this.f200424f;
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.notifyDataSetChanged();
                return;
            }
            return;
        }
        AppCompatActivity activity = getActivity();
        o.g(activity, "activity");
        final g gVar2 = (g) z.f207384a.a(activity).a(g.class);
        gVar2.getClass();
        WxRecyclerAdapter wxRecyclerAdapter3 = new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.voipmp.support.history.VoIPHistoryData$initVoIPTalkerInfoListAdapter$1
            @Override // c75.s
            public r getItemConvert(int type) {
                m2.j("MicroMsg.VoIPHistoryData", "getItemConvert, type:" + type, null);
                return new c(new d(gVar2));
            }
        }, gVar2.f200415d, true);
        gVar2.f200416e = wxRecyclerAdapter3;
        wxRecyclerAdapter3.setHasStableIds(true);
        WxRecyclerAdapter wxRecyclerAdapter4 = gVar2.f200416e;
        if (wxRecyclerAdapter4 != null) {
            wxRecyclerAdapter4.f20416o = new e(gVar2);
        }
        Object value3 = ((n) gVar).getValue();
        o.f(value3, "getValue(...)");
        ((WxRecyclerView) value3).setAdapter(wxRecyclerAdapter4);
        this.f200424f = wxRecyclerAdapter4;
    }
}

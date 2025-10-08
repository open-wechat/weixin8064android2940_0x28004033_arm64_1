package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class tj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kk f188160d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj(kk kkVar) {
        super(0);
        this.f188160d = kkVar;
    }

    @Override // di5.a
    public Object invoke() {
        final kk kkVar = this.f188160d;
        kkVar.getClass();
        Activity activityG = kkVar.f186947d.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        WxRecyclerView wxRecyclerView = new WxRecyclerView(activityG);
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(kkVar.f186947d.g()));
        wxRecyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        wxRecyclerView.setOverScrollMode(2);
        wxRecyclerView.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.ui.chatting.component.TranslateWhileWriteComponent$createChooseLanRecyclerView$1$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new wj(kkVar);
            }
        }, (ArrayList) ((oh5.n) kkVar.f187683q).getValue(), false));
        return wxRecyclerView;
    }
}

package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.cb;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes10.dex */
public final class e0 extends c75.r {

    /* renamed from: e */
    public final x0 f163369e = y0.b();

    /* renamed from: f */
    public q2 f163370f;

    @Override // c75.r
    public int e() {
        return R.layout.dhc;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        c64.f item = (c64.f) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        m2.j("MicroMsg.TextStatus.TopicSelfItemConvert", "onBindViewHolder " + i16, null);
        RecyclerView recyclerView = (RecyclerView) holder.n(R.id.qdp);
        c2 adapter = recyclerView.getAdapter();
        ArrayList arrayList = item.f19819d;
        if (adapter != null && (adapter instanceof i64.e)) {
            StringBuilder sb6 = new StringBuilder("onBindViewHolder ");
            i64.e eVar = (i64.e) adapter;
            sb6.append(eVar.f267391e);
            sb6.append(' ');
            sb6.append(eVar.f267393g);
            sb6.append(' ');
            sb6.append(eVar.f267392f);
            sb6.append(' ');
            sb6.append(arrayList.size());
            m2.j("MicroMsg.TextStatus.TopicSelfItemConvert", sb6.toString(), null);
            eVar.f267390d = arrayList;
            if (eVar.f267391e) {
                if (eVar.f267392f) {
                    eVar.notifyItemRemoved(arrayList.size());
                    eVar.f267392f = false;
                }
                eVar.notifyItemInserted(1);
                eVar.f267391e = false;
                return;
            }
            if (eVar.f267393g) {
                eVar.notifyItemRemoved(1);
                eVar.notifyItemInserted(1);
                eVar.f267393g = false;
                return;
            }
        }
        Context context = holder.f20431e;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.Q(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        m2.j("MicroMsg.TextStatus.TopicSelfItemConvert", "onBindViewHolder >> all to notify", null);
        i64.e eVar2 = new i64.e(arrayList);
        eVar2.f267394h = new d0(this, holder, eVar2);
        recyclerView.setAdapter(eVar2);
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((cb) zVar.a((AppCompatActivity) context).a(cb.class)).f163856i = eVar2;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        m2.j("MicroMsg.TextStatus.TopicSelfItemConvert", "onCreateViewHolder", null);
    }

    @Override // c75.r
    public void j(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
        m2.j("MicroMsg.TextStatus.TopicSelfItemConvert", "onDetachedFromRecyclerView", null);
        q2 q2Var = this.f163370f;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
    }
}

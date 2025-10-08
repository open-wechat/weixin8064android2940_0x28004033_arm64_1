package com.tencent.mm.plugin.emoji.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.storage.emotion.EmojiIPSetInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.MMFragment;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/EmojiMineListFragment;", "Lcom/tencent/mm/ui/MMFragment;", "Lht4/o0;", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiMineListFragment extends MMFragment implements ht4.o0 {

    /* renamed from: d */
    public final com.tencent.mm.plugin.emoji.model.p0 f92394d;

    /* renamed from: e */
    public final String f92395e;

    /* renamed from: f */
    public final oh5.g f92396f;

    /* renamed from: g */
    public final oh5.g f92397g;

    /* renamed from: h */
    public final EmojiIPSetInfo f92398h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiMineListFragment(com.tencent.mm.plugin.emoji.model.p0 dataSource, String str) {
        super(true);
        kotlin.jvm.internal.o.g(dataSource, "dataSource");
        this.f92394d = dataSource;
        this.f92395e = str;
        this.f92396f = oh5.h.a(new e2(this));
        this.f92397g = oh5.h.a(new b2(this));
        this.f92398h = r4.f().f183752q.x0(str);
    }

    public final qu1.f O() {
        return (qu1.f) ((oh5.n) this.f92397g).getValue();
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return R.layout.a6t;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().add(this);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().remove(this);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (kotlin.jvm.internal.o.b(str, "event_update_group")) {
            com.tencent.mm.plugin.emoji.model.p0 p0Var = this.f92394d;
            p0Var.reset();
            O().f340200e.clear();
            O().f340200e.addAll(p0Var.b());
            O().notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
        O().f340200e.addAll(this.f92394d.b());
        oh5.g gVar = this.f92396f;
        ((RecyclerView) ((oh5.n) gVar).getValue()).setAdapter(O());
        ((RecyclerView) ((oh5.n) gVar).getValue()).setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView = (RecyclerView) ((oh5.n) gVar).getValue();
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.o.f(contextRequireContext, "requireContext(...)");
        recyclerView.N(new qu1.h(contextRequireContext, 0));
        EmojiIPSetInfo emojiIPSetInfo = this.f92398h;
        setMMTitle(emojiIPSetInfo != null ? emojiIPSetInfo.field_title : null);
        setBackBtn(new c2(this));
        addTextOptionMenu(0, getString(R.string.by1), new d2(this));
    }
}

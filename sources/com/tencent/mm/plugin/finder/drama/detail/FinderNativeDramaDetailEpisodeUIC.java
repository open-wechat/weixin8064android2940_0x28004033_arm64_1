package com.tencent.mm.plugin.finder.drama.detail;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderNativeDramaUnlockEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import dl.nc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import ph5.d0;
import wq4.rb2;
import wq4.sb2;
import wq4.xe2;

/* loaded from: classes2.dex */
public final class FinderNativeDramaDetailEpisodeUIC extends UIComponent {

    /* renamed from: d */
    public RecyclerView f99440d;

    /* renamed from: e */
    public final ArrayList f99441e;

    /* renamed from: f */
    public int f99442f;

    /* renamed from: g */
    public long f99443g;

    /* renamed from: h */
    public int f99444h;

    /* renamed from: i */
    public long f99445i;

    /* renamed from: m */
    public int f99446m;

    /* renamed from: n */
    public final FinderNativeDramaDetailEpisodeUIC$unlockEvent$1 f99447n;

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/finder/drama/detail/FinderNativeDramaDetailEpisodeUIC$onCreate$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailEpisodeUIC$onCreate$1 */
    public final class AnonymousClass1 implements c75.s {
        public AnonymousClass1() {
        }

        @Override // c75.s
        public c75.r getItemConvert(int type) {
            return new a(FinderNativeDramaDetailEpisodeUIC.this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailEpisodeUIC$unlockEvent$1] */
    public FinderNativeDramaDetailEpisodeUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f99441e = new ArrayList();
        this.f99446m = -1;
        final AppCompatActivity activity = getActivity();
        this.f99447n = new IListener<FinderNativeDramaUnlockEvent>(activity) { // from class: com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailEpisodeUIC$unlockEvent$1
            {
                this.__eventId = -1031392004;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                c2 adapter;
                FinderNativeDramaUnlockEvent event = (FinderNativeDramaUnlockEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                FinderNativeDramaDetailEpisodeUIC finderNativeDramaDetailEpisodeUIC = this.f99448d;
                long j16 = finderNativeDramaDetailEpisodeUIC.f99443g;
                nc ncVar = event.f51654g;
                if (j16 == ncVar.f213660b) {
                    Iterator it = finderNativeDramaDetailEpisodeUIC.f99441e.iterator();
                    while (it.hasNext()) {
                        c42.b bVar = (c42.b) it.next();
                        if (bVar.f19515d.getLong(0) == ncVar.f213659a) {
                            xe2 xe2Var = (xe2) bVar.f19515d.getCustom(1);
                            if (xe2Var != null) {
                                xe2Var.set(1, 1);
                            }
                            RecyclerView recyclerView = finderNativeDramaDetailEpisodeUIC.f99440d;
                            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
                                adapter.notifyDataSetChanged();
                            }
                        }
                    }
                }
                return false;
            }
        };
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.e6b;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        sb2 sb2Var;
        c2 adapter;
        Bundle arguments;
        Bundle arguments2;
        Bundle arguments3;
        Bundle arguments4;
        Bundle arguments5;
        byte[] byteArray;
        Bundle arguments6;
        Fragment fragment = getFragment();
        long j16 = 0;
        this.f99443g = (fragment == null || (arguments6 = fragment.getArguments()) == null) ? 0L : arguments6.getLong("native_drama_id");
        Fragment fragment2 = getFragment();
        if (fragment2 == null || (arguments5 = fragment2.getArguments()) == null || (byteArray = arguments5.getByteArray("native_drama_range")) == null) {
            sb2Var = null;
        } else {
            com.tencent.mm.protobuf.f from = new sb2().parseFrom(byteArray);
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderNativeDramaEpisodeRange");
            sb2Var = (sb2) from;
        }
        Fragment fragment3 = getFragment();
        this.f99444h = (fragment3 == null || (arguments4 = fragment3.getArguments()) == null) ? 0 : arguments4.getInt("native_drama_consumer_mode");
        Fragment fragment4 = getFragment();
        this.f99442f = (fragment4 == null || (arguments3 = fragment4.getArguments()) == null) ? 0 : arguments3.getInt("native_drama_init_position");
        Fragment fragment5 = getFragment();
        if (fragment5 != null && (arguments2 = fragment5.getArguments()) != null) {
            j16 = arguments2.getLong("native_drama_enter_object_id", 0L);
        }
        this.f99445i = j16;
        Fragment fragment6 = getFragment();
        int i16 = -1;
        if (fragment6 != null && (arguments = fragment6.getArguments()) != null) {
            i16 = arguments.getInt("native_drama_enter_promotion_comment_scene", -1);
        }
        this.f99446m = i16;
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.stu);
        this.f99440d = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 6));
        }
        RecyclerView recyclerView2 = this.f99440d;
        ArrayList arrayList = this.f99441e;
        if (recyclerView2 != null) {
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.drama.detail.FinderNativeDramaDetailEpisodeUIC.onCreate.1
                public AnonymousClass1() {
                }

                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return new a(FinderNativeDramaDetailEpisodeUIC.this);
                }
            }, arrayList, false);
            wxRecyclerAdapter.f20416o = new b(this);
            recyclerView2.setAdapter(wxRecyclerAdapter);
        }
        arrayList.clear();
        if (sb2Var != null) {
            LinkedList<rb2> list = sb2Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getFeed_list(...)");
            ArrayList arrayList2 = new ArrayList(d0.q(list, 10));
            for (rb2 rb2Var : list) {
                kotlin.jvm.internal.o.d(rb2Var);
                arrayList2.add(new c42.b(rb2Var));
            }
            arrayList.addAll(arrayList2);
        }
        RecyclerView recyclerView3 = this.f99440d;
        if (recyclerView3 != null && (adapter = recyclerView3.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        arrayList.isEmpty();
        alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        dead();
    }
}

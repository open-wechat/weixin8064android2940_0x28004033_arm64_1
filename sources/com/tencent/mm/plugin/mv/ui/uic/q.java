package com.tencent.mm.plugin.mv.ui.uic;

import android.os.Bundle;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.thumbplayer.view.recycler.MMRecyclerVideoLayout;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import wq4.h05;
import wq4.i05;
import wq4.j05;

/* loaded from: classes4.dex */
public final class q extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f142546d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f142547e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f142548f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f142549g;

    /* renamed from: h, reason: collision with root package name */
    public ab3.g f142550h;

    /* renamed from: i, reason: collision with root package name */
    public MusicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList f142551i;

    /* renamed from: m, reason: collision with root package name */
    public pb3.t0 f142552m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f142553n;

    /* renamed from: o, reason: collision with root package name */
    public final l f142554o;

    /* renamed from: p, reason: collision with root package name */
    public final k f142555p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142546d = oh5.h.a(new n(activity));
        this.f142547e = oh5.h.a(new c(activity));
        this.f142548f = oh5.h.a(new m(this));
        this.f142549g = oh5.h.a(new p(activity));
        this.f142553n = oh5.h.a(new o(activity));
        this.f142554o = new l(this, activity);
        this.f142555p = new k(this, activity);
    }

    public static final int B3(q qVar, j05 j05Var, String str, String str2) {
        LinkedList linkedList;
        qVar.getClass();
        LinkedList sourceList = j05Var.f402010d;
        kotlin.jvm.internal.o.f(sourceList, "sourceList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : sourceList) {
            if (kotlin.jvm.internal.o.b(((i05) obj).f401222e, str)) {
                arrayList.add(obj);
            }
        }
        i05 i05Var = (i05) ph5.n0.Y(arrayList, 0);
        if (i05Var == null || (linkedList = i05Var.f401221d) == null) {
            return 0;
        }
        int i16 = 0;
        for (Object obj2 : linkedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (kotlin.jvm.internal.o.b(((h05) obj2).f400444d, str2)) {
                return i16;
            }
            i16 = i17;
        }
        return 0;
    }

    public final CheckBox C3() {
        return (CheckBox) ((oh5.n) this.f142553n).getValue();
    }

    public final e74.b D3() {
        return (e74.b) ((oh5.n) this.f142549g).getValue();
    }

    public final WxRecyclerView getRecyclerView() {
        return (WxRecyclerView) ((oh5.n) this.f142546d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        b bVar = (b) c1VarA;
        bVar.B3().l3(getActivity(), d.f142277d);
        bVar.B3().o0(getActivity(), new h(this));
        x8.q(C3(), 100, 100, 100, 100);
        C3().setOnClickListener(new i(bVar, this));
        bVar.B3().o0(getActivity(), new j(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        e74.f fVar = (e74.f) D3();
        ConcurrentLinkedDeque concurrentLinkedDeque = fVar.f219571e;
        Iterator it = concurrentLinkedDeque.iterator();
        while (it.hasNext()) {
            y64.v player = ((MMRecyclerVideoLayout) it.next()).getPlayer();
            if (player != null) {
                player.recycle();
            }
        }
        ConcurrentHashMap concurrentHashMap = fVar.f219572f;
        Iterator it5 = concurrentHashMap.entrySet().iterator();
        while (it5.hasNext()) {
            y64.v player2 = ((MMRecyclerVideoLayout) ((Map.Entry) it5.next()).getKey()).getPlayer();
            if (player2 != null) {
                player2.recycle();
            }
        }
        concurrentLinkedDeque.clear();
        concurrentHashMap.clear();
    }
}

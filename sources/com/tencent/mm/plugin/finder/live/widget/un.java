package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.pk.factory.FinderLiveAnchorPkConvertFactory;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class un {

    /* renamed from: a */
    public final tb2.e f113324a;

    /* renamed from: b */
    public final ViewGroup f113325b;

    /* renamed from: c */
    public final kl f113326c;

    /* renamed from: d */
    public final RecyclerView f113327d;

    /* renamed from: e */
    public final TextView f113328e;

    /* renamed from: f */
    public final ArrayList f113329f;

    /* renamed from: g */
    public final ArrayList f113330g;

    /* renamed from: h */
    public com.tencent.mm.plugin.finder.live.view.a2 f113331h;

    /* renamed from: i */
    public String f113332i;

    /* renamed from: j */
    public final HashSet f113333j;

    public un(tb2.e liveData, ViewGroup root, kl inviteWidget) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(inviteWidget, "inviteWidget");
        this.f113324a = liveData;
        this.f113325b = root;
        this.f113326c = inviteWidget;
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.f53);
        this.f113327d = recyclerView;
        this.f113328e = (TextView) root.findViewById(R.id.qy6);
        ArrayList arrayList = new ArrayList();
        this.f113329f = arrayList;
        this.f113330g = new ArrayList();
        this.f113333j = new HashSet();
        recyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));
        recyclerView.setAdapter(new nn(new FinderLiveAnchorPkConvertFactory(liveData, new on(this)), arrayList));
        recyclerView.O(new pn(this));
    }
}

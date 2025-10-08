package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FinderAtFeedUpdateEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a */
    public final AppCompatActivity f126163a;

    /* renamed from: b */
    public final List f126164b;

    /* renamed from: c */
    public d f126165c;

    /* renamed from: d */
    public HashMap f126166d;

    /* renamed from: e */
    public HashMap f126167e;

    /* renamed from: f */
    public final List f126168f;

    /* renamed from: g */
    public final AtFeedSelectStateMachine$updateListener$1 f126169g;

    public e(AppCompatActivity activity, List data) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(data, "data");
        this.f126163a = activity;
        this.f126164b = data;
        this.f126165c = d.f126045d;
        this.f126166d = new HashMap();
        this.f126167e = new HashMap();
        this.f126168f = new ArrayList();
        this.f126169g = new IListener<FinderAtFeedUpdateEvent>(this, com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.AtFeedSelectStateMachine$updateListener$1
            public AtFeedSelectStateMachine$updateListener$1(e this, com.tencent.mm.app.b0 b0Var) {
                super(b0Var);
                this.__eventId = 1648420458;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderAtFeedUpdateEvent event = (FinderAtFeedUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (event.f51605g == null) {
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AtFeedSelectStateMachine", "onEvent type :0 feedId:null pos:0", null);
                return true;
            }
        };
    }

    public final void a(boolean z16) throws JSONException {
        this.f126166d.clear();
        HashMap map = this.f126166d;
        this.f126166d = this.f126167e;
        this.f126167e = map;
        c(d.f126048g);
    }

    public final oh5.l b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : this.f126167e.entrySet()) {
            Integer num = (Integer) this.f126166d.get(entry.getKey());
            if (num != null && ((Number) entry.getValue()).intValue() != num.intValue()) {
                if (((Number) entry.getValue()).intValue() == 3) {
                    arrayList2.add(entry.getKey());
                } else if (((Number) entry.getValue()).intValue() == 2) {
                    arrayList.add(entry.getKey());
                }
            }
        }
        return new oh5.l(arrayList, arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0233  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(com.tencent.mm.plugin.finder.viewmodel.component.d r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 757
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.e.c(com.tencent.mm.plugin.finder.viewmodel.component.d):void");
    }

    public final void d(boolean z16) {
        HashMap map = z16 ? this.f126166d : this.f126167e;
        map.clear();
        for (BaseFinderFeed baseFinderFeed : this.f126164b) {
            map.put(Long.valueOf(baseFinderFeed.getItemId()), Integer.valueOf(baseFinderFeed.getFeedObject().getMentionListSelected()));
        }
    }
}

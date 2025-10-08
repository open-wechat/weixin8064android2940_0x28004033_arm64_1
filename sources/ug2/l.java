package ug2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import org.json.JSONObject;
import sf2.j5;
import wq4.o22;
import wq4.p22;
import wq4.y22;

/* loaded from: classes9.dex */
public final class l implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final y22 f372859d;

    /* renamed from: e, reason: collision with root package name */
    public final p22 f372860e;

    /* renamed from: f, reason: collision with root package name */
    public final o22 f372861f;

    /* renamed from: g, reason: collision with root package name */
    public JSONObject f372862g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f372863h;

    public l(y22 noticeInfo, p22 container, o22 streamCard) {
        kotlin.jvm.internal.o.g(noticeInfo, "noticeInfo");
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(streamCard, "streamCard");
        this.f372859d = noticeInfo;
        this.f372860e = container;
        this.f372861f = streamCard;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 10;
    }
}

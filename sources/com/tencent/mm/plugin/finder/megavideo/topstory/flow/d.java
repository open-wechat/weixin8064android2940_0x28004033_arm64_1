package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class d extends IResponse {

    /* renamed from: a, reason: collision with root package name */
    public final List f113990a;

    /* renamed from: b, reason: collision with root package name */
    public List f113991b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(List respList) {
        super(0, 0, null, 7, null);
        kotlin.jvm.internal.o.g(respList, "respList");
        this.f113990a = respList;
    }

    public String toString() {
        List<c> list = this.f113990a;
        if (list.isEmpty()) {
            return "NULL";
        }
        StringBuilder sb6 = new StringBuilder();
        for (c cVar : list) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(cVar);
            sb7.append('\n');
            sb6.append(sb7.toString());
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.d(string);
        return string;
    }
}

package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class n1 extends IResponse {

    /* renamed from: a, reason: collision with root package name */
    public final String f102330a;

    /* renamed from: b, reason: collision with root package name */
    public List f102331b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f102332c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(String title, int i16, int i17, String str) {
        super(i16, i17, str);
        kotlin.jvm.internal.o.g(title, "title");
        this.f102330a = title;
        this.f102332c = new LinkedList();
    }
}

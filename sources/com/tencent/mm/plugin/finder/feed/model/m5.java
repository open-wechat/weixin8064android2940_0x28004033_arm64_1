package com.tencent.mm.plugin.finder.feed.model;

import wq4.uc2;
import wq4.wc2;

/* loaded from: classes.dex */
public final class m5 extends uc2 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final wc2 f102304d;

    public m5(wc2 question, uc2 answer) {
        kotlin.jvm.internal.o.g(question, "question");
        kotlin.jvm.internal.o.g(answer, "answer");
        this.f102304d = question;
        set(0, Long.valueOf(answer.getLong(0)));
        set(2, Integer.valueOf(answer.getInteger(2)));
        set(5, Integer.valueOf(answer.getInteger(5)));
        set(1, answer.getString(1));
        set(4, Boolean.valueOf(answer.getBoolean(4)));
        set(6, Long.valueOf(answer.getLong(6)));
        set(3, Integer.valueOf(answer.getInteger(3)));
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}

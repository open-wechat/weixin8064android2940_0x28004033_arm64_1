package com.tencent.mm.plugin.finder.viewmodel.component;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class mb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListUIC f127100d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb(FinderEmojiListUIC finderEmojiListUIC) {
        super(0);
        this.f127100d = finderEmojiListUIC;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f127100d.getActivity().getIntent().getStringExtra("key_biz_passthrough_info");
        if (stringExtra == null) {
            stringExtra = "{}";
        }
        return zs4.b.e(new JSONObject(stringExtra), lb.f127012d);
    }
}

package com.tencent.mm.plugin.emoji.ui;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class p3 extends qu1.j {

    /* renamed from: d */
    public final /* synthetic */ EmoticonNewPersonCenterManagerActivity f92673d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(EmoticonNewPersonCenterManagerActivity emoticonNewPersonCenterManagerActivity, Context context, int i16, int i17) {
        super(context, i16, i17);
        kotlin.jvm.internal.o.g(context, "context");
        this.f92673d = emoticonNewPersonCenterManagerActivity;
    }

    @Override // qu1.j, qu1.y
    public void a(qu1.i item, int i16) {
        kotlin.jvm.internal.o.g(item, "item");
        super.a(item, i16);
        if (item instanceof qu1.k) {
            HashMap map = new HashMap();
            map.put("emo_album_index", Integer.valueOf(i16));
            String str = ((qu1.k) item).f340209a.field_productID;
            kotlin.jvm.internal.o.f(str, "getProductID(...)");
            map.put("pid", str);
            int i17 = EmoticonNewPersonCenterManagerActivity.f92470v;
            EmoticonNewPersonCenterManagerActivity emoticonNewPersonCenterManagerActivity = this.f92673d;
            emoticonNewPersonCenterManagerActivity.K6("emo_album_manage_page_remove_button", "view_clk", map);
            emoticonNewPersonCenterManagerActivity.M6(true);
        }
    }
}

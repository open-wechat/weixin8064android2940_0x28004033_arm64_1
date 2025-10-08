package com.tencent.mm.plugin.emoji.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.r4;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class s3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmoticonNewPersonCenterManagerActivity f92694d;

    public s3(EmoticonNewPersonCenterManagerActivity emoticonNewPersonCenterManagerActivity) {
        this.f92694d = emoticonNewPersonCenterManagerActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(it, "it");
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        int size = r4.f().b().G1().size();
        EmoticonNewPersonCenterManagerActivity emoticonNewPersonCenterManagerActivity = this.f92694d;
        if (size <= 1) {
            tw4.e1.i(emoticonNewPersonCenterManagerActivity.getContext(), R.string.buu, R.string.yv);
            return true;
        }
        if (!w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            int i16 = EmoticonNewPersonCenterManagerActivity.f92470v;
            tw4.e1.x(emoticonNewPersonCenterManagerActivity, emoticonNewPersonCenterManagerActivity.getString(R.string.bya), "", emoticonNewPersonCenterManagerActivity.getString(R.string.by_), t3.f92703d);
            return true;
        }
        Intent intent = new Intent();
        intent.setClass(emoticonNewPersonCenterManagerActivity, EmojiSortUI.class);
        emoticonNewPersonCenterManagerActivity.startActivityForResult(intent, 100);
        HashMap map = new HashMap();
        int i17 = EmoticonNewPersonCenterManagerActivity.f92470v;
        emoticonNewPersonCenterManagerActivity.K6("emo_album_manage_page_sort_button", "view_clk", map);
        return true;
    }
}

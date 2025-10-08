package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonDesignerProfileIPExposeNewStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes4.dex */
public final class a extends UIComponent {

    /* renamed from: d */
    public final String f92836d;

    /* renamed from: e */
    public final EmoticonDesignerProfileIPExposeNewStruct f92837e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f92836d = "MicroMsg.EmojiStoreDesignerReportUIC";
        this.f92837e = new EmoticonDesignerProfileIPExposeNewStruct();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        super.onBeforeFinish(intent);
        StringBuilder sb6 = new StringBuilder("onBeforeFinish: ");
        EmoticonDesignerProfileIPExposeNewStruct emoticonDesignerProfileIPExposeNewStruct = this.f92837e;
        sb6.append(emoticonDesignerProfileIPExposeNewStruct.n());
        m2.j(this.f92836d, sb6.toString(), null);
        if (getIntent().getBooleanExtra("only_emoji_pack", false)) {
            return;
        }
        emoticonDesignerProfileIPExposeNewStruct.k();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f92836d = "MicroMsg.EmojiStoreDesignerReportUIC";
        this.f92837e = new EmoticonDesignerProfileIPExposeNewStruct();
    }
}

package com.tencent.mm.plugin.emoji.ui.v3.model;

import androidx.lifecycle.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.emoticon.i;
import di5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import mu1.c;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012 \u0010\t\u001a\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0004\u00a2\u0006\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/v3/model/EmojiDesignerPackForFinderPageSource;", "Landroidx/lifecycle/f;", "Lcom/tencent/wechat/aff/emoticon/i;", "emoticonFinderDesignerData", "Lkotlin/Function2;", "", "Lgf5/f7;", "", "Loh5/f0;", "dataCallback", "<init>", "(Lcom/tencent/wechat/aff/emoticon/i;Ldi5/p;)V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class EmojiDesignerPackForFinderPageSource implements f {

    /* renamed from: d, reason: collision with root package name */
    public final i f92983d;

    /* renamed from: e, reason: collision with root package name */
    public final p f92984e;

    /* renamed from: f, reason: collision with root package name */
    public final String f92985f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f92986g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f92987h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f92988i;

    public EmojiDesignerPackForFinderPageSource(i emoticonFinderDesignerData, p dataCallback) {
        o.g(emoticonFinderDesignerData, "emoticonFinderDesignerData");
        o.g(dataCallback, "dataCallback");
        this.f92983d = emoticonFinderDesignerData;
        this.f92984e = dataCallback;
        this.f92985f = "MicroMsg.EmojiDesignerPackForFinderPageSource";
    }

    public final void a() {
        m2.j(this.f92985f, "load: " + this.f92987h + ", " + this.f92986g, null);
        if (this.f92987h) {
            return;
        }
        if (this.f92986g) {
            this.f92988i = true;
        } else {
            this.f92986g = true;
            l.d(y0.a(p1.f293216c), null, null, new c(this, null), 3, null);
        }
    }
}

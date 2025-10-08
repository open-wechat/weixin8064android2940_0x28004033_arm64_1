package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.api.IEmojiInfo;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class o8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f164216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164217e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(IEmojiInfo iEmojiInfo, TextStatusEditActivity textStatusEditActivity) {
        super(0);
        this.f164216d = iEmojiInfo;
        this.f164217e = textStatusEditActivity;
    }

    @Override // di5.a
    public Object invoke() {
        IEmojiInfo iEmojiInfo = this.f164216d;
        Objects.toString(iEmojiInfo);
        TextStatusEditActivity textStatusEditActivity = this.f164217e;
        e64.h2 h2VarE7 = textStatusEditActivity.e7();
        if (h2VarE7 != null) {
            h2VarE7.f219136p1++;
        }
        textStatusEditActivity.j7(iEmojiInfo);
        return oh5.f0.f319900a;
    }
}

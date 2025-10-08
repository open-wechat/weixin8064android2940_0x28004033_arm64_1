package com.tencent.mm.pluginsdk.ui.chat;

import java.util.regex.Matcher;

/* loaded from: classes7.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f180097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f180098e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f180099f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180100g;

    public m1(ChatFooter chatFooter, String str, String str2, long j16) {
        this.f180100g = chatFooter;
        this.f180097d = str;
        this.f180098e = str2;
        this.f180099f = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Matcher matcher = com.tencent.mm.pluginsdk.ui.span.z.f180870u.matcher(this.f180097d);
        while (matcher.find()) {
            ChatFooter chatFooter = this.f180100g;
            zh4.b.a(chatFooter.f179719m.view(), com.tencent.mm.storage.d3.E4(chatFooter.f179676d) ? 2 : 1, chatFooter.f179676d, this.f180098e, 3, matcher.group(), chatFooter.f179715l2, 1, this.f180099f);
        }
    }
}

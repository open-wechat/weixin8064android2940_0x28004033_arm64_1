package com.tencent.mm.ui.chatting.presenter;

import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f189936d = new j0();

    public j0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Pattern.compile("[._a-zA-Z0-9]+");
    }
}

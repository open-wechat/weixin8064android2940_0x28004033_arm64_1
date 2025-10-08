package com.tencent.mm.ui.chatting.atsomeone;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f186841d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new q3(Looper.getMainLooper());
    }
}

package com.tencent.mm.storage;

import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class c3 extends com.tencent.mm.sdk.platformtools.u2 {

    /* renamed from: i, reason: collision with root package name */
    public final Pattern f183296i;

    public c3(int i16) {
        super(i16);
        this.f183296i = Pattern.compile("_");
    }

    @Override // com.tencent.mm.sdk.platformtools.u2
    public Object n(Object obj) {
        return this.f183296i.split((String) obj);
    }
}

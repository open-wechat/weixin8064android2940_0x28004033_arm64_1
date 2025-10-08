package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final s1 f87296d = new s1();

    public s1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strB = q7.b("roam_backup");
        if (!w6.k(strB)) {
            w6.v(strB);
        }
        return new r6(strB);
    }
}

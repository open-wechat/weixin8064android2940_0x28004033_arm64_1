package com.tencent.mm.plugin.wepkg.event;

import com.tencent.mm.ipcinvoker.r;
import java.util.HashSet;

/* loaded from: classes6.dex */
public class e implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f178115d;

    public e(f fVar) {
        this.f178115d = fVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        f fVar = this.f178115d;
        if (fVar != null) {
            ((b) fVar).getClass();
            ((HashSet) ForceUpdateNotify.f178112e).clear();
        }
    }
}

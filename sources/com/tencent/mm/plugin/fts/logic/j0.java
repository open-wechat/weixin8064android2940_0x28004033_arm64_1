package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.plugin.fts.jni.FTSJNIUtils;
import java.util.Comparator;

/* loaded from: classes9.dex */
public class j0 implements Comparator {

    /* renamed from: d */
    public final /* synthetic */ es2.z f129332d;

    public j0(l0 l0Var, es2.z zVar) {
        this.f129332d = zVar;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        ((com.tencent.mm.plugin.fts.d0) this.f129332d).getClass();
        return FTSJNIUtils.stringCompareUtfBinary((String) obj, (String) obj2);
    }
}

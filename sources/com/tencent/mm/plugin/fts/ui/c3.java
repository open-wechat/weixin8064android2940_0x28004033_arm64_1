package com.tencent.mm.plugin.fts.ui;

import com.tencent.mm.plugin.fts.jni.FTSJNIUtils;
import java.util.Comparator;

/* loaded from: classes9.dex */
public class c3 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ es2.z f129723d;

    public c3(es2.z zVar) {
        this.f129723d = zVar;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        ((com.tencent.mm.plugin.fts.d0) this.f129723d).getClass();
        return FTSJNIUtils.stringCompareUtfBinary((String) obj, (String) obj2);
    }
}

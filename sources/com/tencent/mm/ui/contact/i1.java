package com.tencent.mm.ui.contact;

import java.util.Comparator;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class i1 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f193874d;

    public i1(j1 j1Var) {
        this.f193874d = j1Var;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        j1 j1Var = this.f193874d;
        return (((HashMap) j1Var.f194034e).get(str) != null ? ((Integer) ((HashMap) j1Var.f194034e).get(str)).intValue() : Integer.MAX_VALUE) - (((HashMap) j1Var.f194034e).get(str2) != null ? ((Integer) ((HashMap) j1Var.f194034e).get(str2)).intValue() : Integer.MAX_VALUE);
    }
}

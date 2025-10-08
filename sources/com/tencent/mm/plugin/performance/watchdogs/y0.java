package com.tencent.mm.plugin.performance.watchdogs;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes11.dex */
public class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f144346a;

    /* renamed from: b, reason: collision with root package name */
    public final List f144347b = new LinkedList();

    public y0(String str) {
        this.f144346a = str;
    }

    public int a() {
        return ((LinkedList) this.f144347b).size();
    }

    public boolean b() {
        List list = this.f144347b;
        if (((LinkedList) list).size() > 0) {
            return ((z0) ((LinkedList) list).get(0)).f144365c;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof z0) {
            return this.f144346a.equals(((z0) obj).f144363a);
        }
        return false;
    }

    public int hashCode() {
        return this.f144346a.hashCode();
    }

    public String toString() {
        return this.f144346a + "=" + a();
    }
}

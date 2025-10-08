package com.tencent.mm.plugin.voip.model;

import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes10.dex */
public class h1 {

    /* renamed from: c, reason: collision with root package name */
    public static final h1 f166507c = new h1();

    /* renamed from: a, reason: collision with root package name */
    public g1 f166508a;

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f166509b = new ReentrantLock();

    public static g1 a() {
        h1 h1Var = f166507c;
        if (h1Var.f166508a == null) {
            h1Var.f166509b.lock();
            try {
                if (h1Var.f166508a == null) {
                    h1Var.f166508a = new g1();
                }
            } finally {
                h1Var.f166509b.unlock();
            }
        }
        return h1Var.f166508a;
    }
}

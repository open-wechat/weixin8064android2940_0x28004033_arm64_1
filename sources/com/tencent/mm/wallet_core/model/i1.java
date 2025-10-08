package com.tencent.mm.wallet_core.model;

import java.util.UUID;

/* loaded from: classes10.dex */
public abstract class i1 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f200557a = false;

    /* renamed from: b, reason: collision with root package name */
    public static int f200558b = -1;

    /* renamed from: c, reason: collision with root package name */
    public static String f200559c = "";

    public static void a() {
        f200557a = false;
        f200558b = -1;
        f200559c = "";
    }

    public static void b(int i16) {
        if (f200557a) {
            return;
        }
        f200557a = true;
        f200558b = i16;
        f200559c = UUID.randomUUID().toString();
    }
}

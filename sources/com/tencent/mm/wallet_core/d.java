package com.tencent.mm.wallet_core;

import com.tencent.kinda.gen.StatesType;
import com.tencent.kinda.gen.TraitsType;

/* loaded from: classes12.dex */
public abstract /* synthetic */ class d {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f200440a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f200441b;

    static {
        int[] iArr = new int[StatesType.values().length];
        f200441b = iArr;
        try {
            iArr[StatesType.CHECKED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f200441b[StatesType.UNCHECKED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[TraitsType.values().length];
        f200440a = iArr2;
        try {
            iArr2[TraitsType.BUTTON.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f200440a[TraitsType.CHECKBOX.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
    }
}

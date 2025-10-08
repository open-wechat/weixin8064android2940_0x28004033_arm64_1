package com.tencent.mm.normsg;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public class e {

    /* renamed from: ca, reason: collision with root package name */
    private long f68063ca;

    /* renamed from: cb, reason: collision with root package name */
    private String f68064cb;

    /* renamed from: cc, reason: collision with root package name */
    private long f68065cc;

    /* renamed from: ce, reason: collision with root package name */
    private String f68067ce;

    /* renamed from: cf, reason: collision with root package name */
    private long f68068cf;

    /* renamed from: cd, reason: collision with root package name */
    private ArrayList<d> f68066cd = new ArrayList<>();

    /* renamed from: cg, reason: collision with root package name */
    private ArrayList<d> f68069cg = new ArrayList<>();

    public e(long j16, String str, long j17, ArrayList arrayList, String str2, long j18, ArrayList arrayList2) {
        this.f68063ca = 0L;
        this.f68064cb = "";
        this.f68065cc = 0L;
        this.f68067ce = "";
        this.f68068cf = 0L;
        this.f68063ca = j16;
        this.f68064cb = str == null ? "" : str;
        this.f68065cc = j17;
        if (arrayList != null) {
            this.f68066cd.addAll(arrayList);
        }
        this.f68067ce = str2 == null ? "" : str2;
        this.f68068cf = j18;
        if (arrayList2 != null) {
            this.f68069cg.addAll(arrayList2);
        }
    }
}
